# Guild System — Protection Proxy Pattern

This documentation describes a Java codebase that models a guild management system using the **Protection Proxy** variant of the Proxy design pattern. The system uses Java's **dynamic proxy** mechanism (`java.lang.reflect.Proxy`) to enforce role-based access control on guild operations. A single `GuildInvocationHandler` intercepts every method call and decides whether the acting user has the required role — owner, member, or guest — before forwarding the call to the real `GuildImpl`. This keeps all authorization logic in one place, completely separate from the business logic.

---

## Guild.java

This file defines the **Guild** interface, which represents the full contract for guild operations and is the type exposed to all callers.

```java
public interface Guild {
    String getName();
    String getDescription();
    void setDescription(String desc, String userId);
    List<String> getMembers();
    void addMember(String userId, String targetId);
    void kickMember(String userId, String targetId);
    void disband(String userId);
}
```

- **Purpose:** Defines all operations available on a guild. Both the real implementation and the dynamic proxy implement this interface, making them interchangeable to the caller.
- **Methods:**
  - `+String getName()`: Returns the guild's name.
  - `+String getDescription()`: Returns the guild's description.
  - `+void setDescription(String desc, String userId)`: Updates the guild description; requires the caller to be the owner.
  - `+List<String> getMembers()`: Returns the list of current guild members.
  - `+void addMember(String userId, String targetId)`: Adds a new member; requires the caller to already be a member.
  - `+void kickMember(String userId, String targetId)`: Removes a member from the guild; requires the caller to be the owner.
  - `+void disband(String userId)`: Clears all members and dissolves the guild; requires the caller to be the owner.

---

## GuildImpl.java

This file defines the **GuildImpl** class, the real subject that contains all actual guild business logic.

```java
public class GuildImpl implements Guild {
    private final String name;
    private String description;
    private final String ownerId;
    private final List<String> members=new ArrayList<>();

    public GuildImpl(String name, String ownerId){
        this.name=name;
        this.ownerId=ownerId;
        members.add(ownerId);
    }

    @Override public String getName(){ return name; }
    @Override public String getDescription(){ return description; }
    @Override public void setDescription(String desc, String userId){ this.description=desc; ... }
    @Override public List<String> getMembers(){ return Collections.unmodifiableList(members); }
    @Override public void addMember(String userId, String newMemberId){ members.add(newMemberId); ... }
    @Override public void kickMember(String userId, String targetId){ members.remove(targetId); ... }
    @Override public void disband(String userId){ members.clear(); ... }
    public String getOwnerId(){ return ownerId; }
}
```

- **Purpose:** Implements all guild operations directly with no access control — it trusts that whoever calls it has already been authorized by the proxy layer.
- **Fields:**
  - `-final String name`: The guild's immutable name.
  - `-String description`: The guild's mutable description text.
  - `-final String ownerId`: The user ID of the guild owner, set at creation.
  - `-final List<String> members`: The internal list of member user IDs; the owner is added automatically on construction.
- **Constructor:**
  - `+GuildImpl(String name, String ownerId)`: Creates the guild and registers the owner as its first member.
- **Methods:**
  - `+String getName()`: Returns the guild name.
  - `+String getDescription()`: Returns the current description.
  - `+void setDescription(String desc, String userId)`: Sets the description and logs the acting user.
  - `+List<String> getMembers()`: Returns an unmodifiable view of the member list.
  - `+void addMember(String userId, String newMemberId)`: Adds `newMemberId` to the member list and logs the action.
  - `+void kickMember(String userId, String targetId)`: Removes `targetId` from the member list and logs the action.
  - `+void disband(String userId)`: Clears all members and logs the disbanding user.
  - `+String getOwnerId()`: Returns the owner's user ID — used by the invocation handler for authorization checks.

---

## GuildInvocationHandler.java

This file defines the **GuildInvocationHandler** class, the core of the protection proxy — a dynamic invocation handler that intercepts all method calls and enforces role-based access rules.

```java
public class GuildInvocationHandler implements InvocationHandler {
    private final GuildImpl guild;
    private final String actorId;

    public GuildInvocationHandler(GuildImpl guild, String actorId){
        this.guild=guild;
        this.actorId=actorId;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        String m=method.getName();
        if(m.startsWith("get")) return method.invoke(guild, args);

        if(m.equals("setDescription")){
            if(!actorId.equals(guild.getOwnerId()))
                throw new IllegalAccessException("Only owner can change description.");
            return method.invoke(guild, args);
        }
        if(m.equals("addMember")){
            if(!guild.getMembers().contains(actorId))
                throw new IllegalAccessException("Only members may add.");
            return method.invoke(guild, args);
        }
        if(m.equals("kickMember")){
            if(!actorId.equals(guild.getOwnerId()))
                throw new IllegalAccessException("Only owner can kick members.");
            return method.invoke(guild, args);
        }
        if(m.equals("disband")){
            if(!actorId.equals(guild.getOwnerId()))
                throw new IllegalAccessException("Only owner can disband the guild.");
            return method.invoke(guild, args);
        }
        return null;
    }
}
```

- **Purpose:** Implements `java.lang.reflect.InvocationHandler` to intercept every method call made on the dynamic proxy. Applies per-method access rules based on the `actorId` before forwarding allowed calls to `GuildImpl`.
- **Fields:**
  - `-final GuildImpl guild`: The real guild instance to forward authorized calls to.
  - `-final String actorId`: The user ID of the actor this proxy is scoped to — one handler instance per user.
- **Constructor:**
  - `+GuildInvocationHandler(GuildImpl guild, String actorId)`: Stores the real guild and the acting user's ID.
- **Method — `invoke()`:** The single interception point for all proxy calls. Access rules applied per method:

  | Method            | Rule                                              |
  |-------------------|---------------------------------------------------|
  | Any `get*`        | Always allowed — no role check required.          |
  | `setDescription`  | Only allowed if `actorId` equals `ownerId`.       |
  | `addMember`       | Only allowed if `actorId` is in the members list. |
  | `kickMember`      | Only allowed if `actorId` equals `ownerId`.       |
  | `disband`         | Only allowed if `actorId` equals `ownerId`.       |

  Unauthorized calls throw `IllegalAccessException` with a descriptive message. Authorized calls are forwarded via `method.invoke(guild, args)`.

---

## GuildProxyTest.java

This file contains the **GuildProxyTest** entry point, which demonstrates the protection proxy by creating three different proxies for the same guild — one per role — and testing each permission boundary.

```java
public class GuildProxyTest {
    public static void main(String[] args) {
        GuildImpl realGuild=new GuildImpl("KnightOfByte", "owner123");

        Guild ownerProxy=(Guild) Proxy.newProxyInstance(
            realGuild.getClass().getClassLoader(),
            new Class[]{Guild.class},
            new GuildInvocationHandler(realGuild, "owner123"));

        Guild memberProxy=(Guild) Proxy.newProxyInstance(..., new GuildInvocationHandler(realGuild, "memberA"));
        Guild guestProxy=(Guild)  Proxy.newProxyInstance(..., new GuildInvocationHandler(realGuild, "guestX"));

        ownerProxy.addMember("owner123","memberA");      // allowed
        memberProxy.addMember("memberA","memberB");      // allowed
        guestProxy.addMember("guestX","memberC");        // blocked — caught and printed
        ownerProxy.setDescription("We code and fight dragons","owner123"); // allowed
        memberProxy.setDescription("I hacked description","memberA");      // blocked — caught and printed
        ownerProxy.kickMember("owner123","memberB");     // allowed
        List<String> members=ownerProxy.getMembers();   // always allowed
    }
}
```

- **Purpose:** Validates all access control rules by exercising permitted and denied operations across owner, member, and guest roles.
- **Workflow:**
  1. Creates a `GuildImpl` named `"KnightOfByte"` owned by `"owner123"`.
  2. Creates three dynamic proxies via `Proxy.newProxyInstance()`, each backed by a `GuildInvocationHandler` with a different `actorId`.
  3. Exercises each proxy against guarded operations, catching and printing `IllegalAccessException` causes for blocked calls.
  4. Confirms the final member list reflects only the authorized operations that succeeded.

---

## System Architecture

This system demonstrates the **Protection Proxy Pattern** using Java's **dynamic proxy** mechanism. Rather than writing a hand-coded proxy class, `Proxy.newProxyInstance()` generates the proxy at runtime. The `GuildInvocationHandler` acts as the single authorization gateway — all method calls on any proxy object pass through its `invoke()` method before reaching `GuildImpl`.

### Class Relationships

```mermaid
classDiagram
    class Guild {
        <<Interface>>
        +String getName()
        +String getDescription()
        +void setDescription(String desc, String userId)
        +List~String~ getMembers()
        +void addMember(String userId, String targetId)
        +void kickMember(String userId, String targetId)
        +void disband(String userId)
    }

    class GuildImpl {
        -String name
        -String description
        -String ownerId
        -List~String~ members
        +GuildImpl(String name, String ownerId)
        +String getName()
        +String getDescription()
        +void setDescription(String desc, String userId)
        +List~String~ getMembers()
        +void addMember(String userId, String targetId)
        +void kickMember(String userId, String targetId)
        +void disband(String userId)
        +String getOwnerId()
    }

    class GuildInvocationHandler {
        -GuildImpl guild
        -String actorId
        +GuildInvocationHandler(GuildImpl guild, String actorId)
        +Object invoke(Object proxy, Method method, Object[] args)
    }

    class GuildProxyTest {
        +void main(String[] args)
    }

    Guild <|.. GuildImpl
    GuildInvocationHandler --> GuildImpl
    GuildProxyTest ..> GuildImpl
    GuildProxyTest ..> GuildInvocationHandler
    GuildProxyTest ..> Guild
```

- **Guild** is the shared interface implemented by both `GuildImpl` and the runtime-generated proxy.
- **GuildImpl** is the real subject — it contains all business logic and is never accessed directly by the test.
- **GuildInvocationHandler** is the protection proxy handler — one instance is created per actor, each holding its own `actorId` for authorization.
- **GuildProxyTest** creates the real guild, constructs three proxies via `Proxy.newProxyInstance()`, and exercises all permission boundaries.

---

## Data Flow

When the test runs, the following process occurs as each proxy call is intercepted, evaluated, and either forwarded or rejected.

```mermaid
flowchart TD
    Start[GuildProxyTest creates GuildImpl and three dynamic proxies]
    Call[Caller invokes a method on a Guild proxy reference]
    Intercept[JVM routes call to GuildInvocationHandler.invoke]
    ReadMethod[Handler reads method name and actorId]

    GetterCheck{Is method a getter?}
    AllowGetter[Forward directly to GuildImpl]

    AuthCheck{Does actorId meet the method's role requirement?}
    Authorized[Forward method.invoke to GuildImpl]
    Denied[Throw IllegalAccessException]

    GuildExec[GuildImpl executes operation and prints log]
    Catch[Caller catches exception and prints cause message]

    Start --> Call
    Call --> Intercept
    Intercept --> ReadMethod
    ReadMethod --> GetterCheck
    GetterCheck -- Yes --> AllowGetter
    GetterCheck -- No --> AuthCheck
    AllowGetter --> GuildExec
    AuthCheck -- Pass --> Authorized
    AuthCheck -- Fail --> Denied
    Authorized --> GuildExec
    Denied --> Catch
```

- Every method call on a proxy flows through `GuildInvocationHandler.invoke()` — there is no way to bypass it.
- Getter methods are unconditionally forwarded, as they expose no mutable state.
- All write operations are checked against the `actorId` stored in the handler before being forwarded.
- Unauthorized calls throw `IllegalAccessException` which is wrapped by the JVM in an `InvocationTargetException` — the test catches this and prints `e.getCause().getMessage()`.

---

## Key Classes Reference

| Class                      | Location                       | Responsibility                                                                                  |
|----------------------------|--------------------------------|-------------------------------------------------------------------------------------------------|
| `Guild`                    | Guild.java                     | Shared interface for the real guild and all proxies — the only type the caller sees.           |
| `GuildImpl`                | GuildImpl.java                 | Real subject containing all guild business logic; never accessed directly by the caller.       |
| `GuildInvocationHandler`   | GuildInvocationHandler.java    | Dynamic proxy handler enforcing per-method, per-actor role-based access control.               |
| `GuildProxyTest`           | GuildProxyTest.java            | Entry point creating proxies for three roles and validating all permission boundaries.         |

---

## Summary

- This codebase applies the **Protection Proxy** pattern, controlling access to a shared `GuildImpl` instance by intercepting calls through a `GuildInvocationHandler` before they reach the real object.
- Java's **dynamic proxy** (`Proxy.newProxyInstance`) is used instead of a hand-coded proxy class — the proxy is generated at runtime and routes all calls through the single `invoke()` method.
- A separate proxy instance is created for each actor (`owner`, `member`, `guest`), each carrying its own `actorId` — making the access policy identity-aware per proxy.
- All read operations (`get*`) are freely permitted; all write operations are guarded by role checks that throw `IllegalAccessException` on violation.
- This design keeps authorization logic fully centralized in `GuildInvocationHandler`, leaving `GuildImpl` clean and free of any security concerns.