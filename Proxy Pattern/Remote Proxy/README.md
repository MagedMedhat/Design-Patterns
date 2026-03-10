# Player Inventory System — Remote Proxy Pattern

This documentation describes a Java codebase that models a player inventory system using the **Remote Proxy** variant of the Proxy design pattern. The system uses Java **RMI (Remote Method Invocation)** to allow a client running in one JVM to invoke methods on an `InventoryImpl` object living in a completely separate server JVM. The RMI stub generated for `InventoryRemote` acts as the remote proxy — it looks like a local object to the client but transparently marshals every call across the network to the real implementation on the server.

---

## InventoryRemote.java

This file defines the **InventoryRemote** interface, the shared contract between the client and server that makes remote invocation possible.

```java
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface InventoryRemote extends Remote {
    List<String> listItems(String playerId) throws RemoteException;
    void addItem(String playerId, String item) throws RemoteException;
    void removeItem(String playerId, String item) throws RemoteException;
}
```

- **Purpose:** Declares all remotely accessible inventory operations. Extending `java.rmi.Remote` marks this interface as eligible for RMI, and every method must declare `throws RemoteException` to account for network-level failures.
- **Methods:**
  - `+List<String> listItems(String playerId)`: Returns the full item list for the given player. Throws `RemoteException`.
  - `+void addItem(String playerId, String item)`: Adds an item to the player's inventory. Throws `RemoteException`.
  - `+void removeItem(String playerId, String item)`: Removes an item from the player's inventory. Throws `RemoteException`.

---

## InventoryImpl.java

This file defines the **InventoryImpl** class, the real server-side subject that stores and manages all player inventory data.

```java
public class InventoryImpl extends UnicastRemoteObject implements InventoryRemote {
    private final Map<String, List<String>> store=new HashMap<>();

    protected InventoryImpl() throws RemoteException {
        super();
        System.out.println("[InventoryServer] InventoryImpl created");
    }

    @Override
    public synchronized List<String> listItems(String playerId) throws RemoteException {
        return new ArrayList<>(store.getOrDefault(playerId, Collections.emptyList()));
    }

    @Override
    public synchronized void addItem(String playerId, String item) throws RemoteException {
        store.computeIfAbsent(playerId, k->new ArrayList<>()).add(item);
        System.out.println("[Inventory] Added "+item+" to "+playerId);
    }

    @Override
    public synchronized void removeItem(String playerId, String item) throws RemoteException {
        List<String> items=store.get(playerId);
        if(items!=null){
            items.remove(item);
            System.out.println("[Inventory] Removed "+item+" from "+playerId);
        }
    }
}
```

- **Purpose:** Implements all inventory operations on the server side. Extends `UnicastRemoteObject` to export itself as an RMI-accessible remote object and handles all state in a thread-safe, synchronized manner.
- **Fields:**
  - `-final Map<String, List<String>> store`: The in-memory inventory store mapping each player ID to their list of items.
- **Constructor:**
  - `#InventoryImpl()`: Calls `super()` to export the object via RMI and prints a creation message. Declares `throws RemoteException` as required by `UnicastRemoteObject`.
- **Methods:**
  - `+synchronized List<String> listItems(String playerId)`: Returns a defensive copy of the player's item list, or an empty list if no entry exists.
  - `+synchronized void addItem(String playerId, String item)`: Uses `computeIfAbsent` to lazily initialize the player's list, then appends the item.
  - `+synchronized void removeItem(String playerId, String item)`: Removes the specified item from the player's list if the player exists in the store.

---

## InventoryServer.java

This file defines the **InventoryServer** class, which starts the server-side process and registers the `InventoryImpl` in the RMI registry.

```java
public class InventoryServer {
    public static void main(String[] args) {
        try {
            InventoryImpl impl=new InventoryImpl();
            Naming.rebind("rmi://localhost/InventoryService", impl);
            System.out.println("[InventoryServer] InventoryService bound in RMI registry.");
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
```

- **Purpose:** Bootstraps the server — instantiates the real `InventoryImpl` object and binds it in the RMI registry under the name `"InventoryService"` so clients can look it up by name.
- **Workflow:**
  1. Creates an `InventoryImpl` instance, which automatically exports itself as a remote object via `UnicastRemoteObject`.
  2. Calls `Naming.rebind()` to register the object in the local RMI registry under the URL `rmi://localhost/InventoryService`.
  3. The server then remains alive, waiting to service incoming remote calls from any client.

---

## InventoryClient.java

This file defines the **InventoryClient** class, the client-side process that looks up the remote service and invokes operations on it as if it were a local object.

```java
public class InventoryClient {
    public static void main(String[] args) {
        try {
            System.out.println("[Client] Looking up remote InventoryService...");
            InventoryRemote inv=(InventoryRemote) Naming.lookup("rmi://localhost/InventoryService");

            String pid="player1";
            inv.addItem(pid, "Sword of Dawn");
            inv.addItem(pid, "Potion x3");

            List<String> items=inv.listItems(pid);
            System.out.println("Items for "+pid+": "+items);

            inv.removeItem(pid, "Potion x3");
            System.out.println("After removal: "+inv.listItems(pid));
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
```

- **Purpose:** Demonstrates transparent remote access — the client calls methods on the RMI stub exactly as if `InventoryImpl` were running locally, with no awareness of the network layer.
- **Workflow:**
  1. Uses `Naming.lookup()` to retrieve the remote stub from the RMI registry. The returned object implements `InventoryRemote` but is actually the RMI-generated remote proxy (stub).
  2. Adds two items to `"player1"`'s inventory via `addItem()`.
  3. Retrieves and prints the full item list via `listItems()`.
  4. Removes one item via `removeItem()` and prints the updated list.
  5. All calls transparently cross the JVM boundary — the client never references `InventoryImpl` directly.

---

## System Architecture

This system demonstrates the **Remote Proxy Pattern** using **Java RMI**. The RMI framework automatically generates a **stub** for `InventoryRemote` at runtime — this stub is the remote proxy. It lives in the client JVM, implements `InventoryRemote`, and transparently serializes every method call over the network to the real `InventoryImpl` running in the server JVM. The client code only ever sees the `InventoryRemote` interface and is entirely unaware that the implementation lives on a different machine.

### Class Relationships

```mermaid
classDiagram
    class InventoryRemote {
        <<Interface>>
        +List~String~ listItems(String playerId)
        +void addItem(String playerId, String item)
        +void removeItem(String playerId, String item)
    }

    class InventoryImpl {
        -Map~String, List~String~~ store
        #InventoryImpl()
        +synchronized List~String~ listItems(String playerId)
        +synchronized void addItem(String playerId, String item)
        +synchronized void removeItem(String playerId, String item)
    }

    class InventoryServer {
        +void main(String[] args)
    }

    class InventoryClient {
        +void main(String[] args)
    }

    class RMIStub {
        <<Remote Proxy>>
        +List~String~ listItems(String playerId)
        +void addItem(String playerId, String item)
        +void removeItem(String playerId, String item)
    }

    InventoryRemote <|.. InventoryImpl
    InventoryRemote <|.. RMIStub
    InventoryServer --> InventoryImpl
    InventoryClient --> RMIStub
    RMIStub ..> InventoryImpl
```

- **InventoryRemote** is the shared remote interface — both the real object and the stub implement it.
- **InventoryImpl** is the real subject — it runs in the server JVM and never interacts with the client directly.
- **RMIStub** represents the runtime-generated remote proxy — it lives in the client JVM, forwards calls over the network, and is what `Naming.lookup()` actually returns.
- **InventoryServer** registers `InventoryImpl` in the RMI registry so clients can find it by name.
- **InventoryClient** only holds an `InventoryRemote` reference — it has no compile-time knowledge of `InventoryImpl` at all.

---

## Data Flow

When the system runs, two separate JVM processes are involved. The following shows how a client call travels from the client JVM to the server JVM and back.

```mermaid
flowchart TD
    ServerStart[InventoryServer creates InventoryImpl]
    Register[Naming.rebind registers InventoryImpl in RMI registry]
    ClientStart[InventoryClient calls Naming.lookup]
    StubReturn[RMI registry returns RMI stub to client]
    ClientCall[Client calls method on InventoryRemote stub reference]
    Marshal[Stub serializes method name and arguments]
    Network[Call travels over the network to server JVM]
    Unmarshal[Server RMI runtime deserializes the call]
    Execute[InventoryImpl executes the real method]
    ReturnMarshal[Return value serialized and sent back]
    ReturnClient[Stub deserializes return value and returns it to client]

    ServerStart --> Register
    ClientStart --> StubReturn
    StubReturn --> ClientCall
    ClientCall --> Marshal
    Marshal --> Network
    Network --> Unmarshal
    Unmarshal --> Execute
    Execute --> ReturnMarshal
    ReturnMarshal --> Network
    Network --> ReturnClient
```

- The server must be started and the RMI registry must be running before the client can connect.
- `Naming.lookup()` returns an RMI stub — the remote proxy — which is the only object the client ever touches.
- Every method call on the stub is automatically serialized, sent over the network, executed on `InventoryImpl`, and the result is serialized back.
- The client code is identical to what it would look like calling a local object — the entire network layer is hidden by the proxy.

---

## Key Classes Reference

| Class                | Location                  | Responsibility                                                                                     |
|----------------------|---------------------------|----------------------------------------------------------------------------------------------------|
| `InventoryRemote`    | InventoryRemote.java      | Shared remote interface — the only type the client and server agree on across the network.        |
| `InventoryImpl`      | InventoryImpl.java        | Real server-side subject — stores all inventory data and services remote calls via RMI.           |
| `InventoryServer`    | InventoryServer.java      | Server entry point — creates `InventoryImpl` and binds it in the RMI registry.                   |
| `InventoryClient`    | InventoryClient.java      | Client entry point — looks up the remote stub and invokes inventory operations transparently.     |
| `RMIStub` *(runtime)*| Generated by RMI          | Remote proxy — lives in the client JVM and forwards every call to `InventoryImpl` over the network.|

---

## Summary

- This codebase applies the **Remote Proxy** pattern, using Java RMI to allow a client to invoke methods on a server-side object as if it were local, with all network communication handled transparently.
- The **RMI stub** is the remote proxy — it is generated at runtime, implements `InventoryRemote`, and lives in the client JVM while the real `InventoryImpl` lives on the server.
- `InventoryClient` never imports or references `InventoryImpl` — it only depends on the `InventoryRemote` interface, which is the defining characteristic of the Remote Proxy pattern.
- All methods on `InventoryImpl` are `synchronized` to safely handle concurrent calls from multiple clients over the network.
- The `RemoteException` declared on every interface method is the key signal that a call may fail for network reasons — something a local proxy or protection proxy would never need to declare.