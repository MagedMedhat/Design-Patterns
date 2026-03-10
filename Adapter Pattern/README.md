# Modern Monster Adapter Pattern

This documentation describes a Java codebase that models the integration of a legacy dragon enemy into a modern game engine using the **Adapter** design pattern. The system allows the classic "RetroDragon," which uses old method names and behavior, to be controlled using the standardized `ModernMonster` interface expected by the new engine. This enables seamless coexistence and interaction between legacy and new code.

---

## ModernMonster.java

This file defines the **ModernMonster** interface, which all modern enemy types should implement.

```java
public interface ModernMonster {
    void attack();
    void move();
}
```

- **Purpose:** Specifies the contract for all monsters in the modern game engine.
- **Methods:**
  - `attack()`: Triggers the monster's attack action.
  - `move()`: Triggers the monster's movement action.

---

## RetroDragon.java

This file defines the **RetroDragon** class, representing an old-style enemy with a legacy interface.

```java
public class RetroDragon {
    public void breath_fire(){
        System.out.println("The Dragon Breathes flame!");
    }
    public void fly(){
        System.out.println("The Dragon Flaps his wings!");
    }
}
```

- **Purpose:** Models a dragon enemy using a non-standard interface, incompatible with the new engine's expectations.
- **Methods:**
  - `breath_fire()`: Prints a message about the dragon breathing fire.
  - `fly()`: Prints a message about the dragon flying.

---

## RetorDragonAdapter.java

This file implements the **RetorDragonAdapter** class, adapting `RetroDragon` to the `ModernMonster` interface.

```java
public class RetorDragonAdapter implements ModernMonster {
    private RetroDragon retroDragon;
    public RetorDragonAdapter(RetroDragon retroDragon){
        this.retroDragon=retroDragon;
    }
    @Override
    public void attack(){
        System.out.println("The Adapter Translating attack to modern game system...");
        retroDragon.breath_fire();
    }
    @Override
    public void move(){
        System.out.println("The Adapter Translating movement to modern game system...");
        retroDragon.fly();
    }
}
```

- **Purpose:** Bridges the legacy `RetroDragon` and the modern game engine by translating calls from the `ModernMonster` interface to the legacy methods.
- **Fields:**
  - `-RetroDragon retroDragon`: The legacy dragon instance being adapted.
- **Constructor:**
  - `+RetorDragonAdapter(RetroDragon retroDragon)`: Stores the legacy dragon to be adapted.
- **Methods:**
  - `+void attack()`: Prints an adapter message, then calls `breath_fire()` on the wrapped `RetroDragon`.
  - `+void move()`: Prints an adapter message, then calls `fly()` on the wrapped `RetroDragon`.

---

## Game.java

This file contains the **Game** entry point, which demonstrates the adapter in action.

```java
public class Game {
    public static void main(String[] args) {
        System.out.println("=== New Game Engine Starting ===");
        ModernMonster dragon=new RetorDragonAdapter(new RetroDragon());
        dragon.attack();
        dragon.move();
    }
}
```

- **Purpose:** Shows how a legacy dragon can be used in the new engine via the adapter.
- **Workflow:**
  1. Prints a start message for the game engine.
  2. Creates a `RetroDragon` and wraps it with `RetorDragonAdapter`.
  3. Triggers the `attack()` and `move()` methods on the adapted dragon, demonstrating the translated calls.

---

## System Architecture

This system demonstrates the **Adapter Pattern**. The `RetorDragonAdapter` enables the `RetroDragon` class, which does not implement the `ModernMonster` interface, to be used where a `ModernMonster` is required. This preserves compatibility and reuse of legacy code within a modernized environment.

### Class Relationships

```mermaid
classDiagram
    class ModernMonster {
        <<Interface>>
        +void attack()
        +void move()
    }

    class RetroDragon {
        +void breath_fire()
        +void fly()
    }

    class RetorDragonAdapter {
        -RetroDragon retroDragon
        +RetorDragonAdapter(RetroDragon retroDragon)
        +void attack()
        +void move()
    }

    class Game {
        +void main(String[] args)
    }

    ModernMonster <|.. RetorDragonAdapter
    RetorDragonAdapter --> RetroDragon
    Game ..> ModernMonster
```

- **ModernMonster** is the interface for all modern monsters.
- **RetroDragon** is a legacy implementation with a different interface.
- **RetorDragonAdapter** implements `ModernMonster`, adapting the interface to `RetroDragon`.
- **Game** uses the adapter to treat a legacy dragon as a modern monster.

---

## Data Flow

When the game runs, the following process occurs as the adapter translates new interface calls to legacy behavior.

```mermaid
flowchart TD
    Start[Game Engine Starts]
    CreateAdapter[Create RetorDragonAdapter wrapping RetroDragon]
    CallAttack[Call attack on ModernMonster reference]
    AdapterAttack[Adapter prints translation message]
    LegacyAttack[Adapter calls breath_fire on RetroDragon]
    CallMove[Call move on ModernMonster reference]
    AdapterMove[Adapter prints translation message]
    LegacyMove[Adapter calls fly on RetroDragon]

    Start --> CreateAdapter
    CreateAdapter --> CallAttack
    CallAttack --> AdapterAttack
    AdapterAttack --> LegacyAttack
    LegacyAttack --> CallMove
    CallMove --> AdapterMove
    AdapterMove --> LegacyMove
```

- The game creates an adapter with the legacy dragon.
- Calls to `attack` and `move` on the adapter are translated to calls to the appropriate legacy methods, with a message indicating the translation.

---

## Key Classes Reference

| Class                | Location                  | Responsibility                                                                     |
|----------------------|--------------------------|------------------------------------------------------------------------------------|
| `ModernMonster`      | ModernMonster.java        | Defines the interface for all monsters in the modern engine.                       |
| `RetroDragon`        | RetroDragon.java          | Represents an old-style dragon with a legacy interface.                            |
| `RetorDragonAdapter` | RetorDragonAdapter.java   | Adapts `RetroDragon` to the `ModernMonster` interface.                             |
| `Game`               | Game.java                 | Entry point demonstrating use of the adapter with a legacy dragon.                 |

---

## Summary

- This codebase applies the **Adapter** design pattern, letting a legacy class (`RetroDragon`) work within a modern interface (`ModernMonster`).
- The `RetorDragonAdapter` translates modern method calls (`attack()`, `move()`) to legacy actions (`breath_fire()`, `fly()`).
- This approach enables seamless integration of legacy code with new systems, preserving both backward compatibility and modern code structure.
- The adapter pattern here provides a clear, maintainable way to bridge old and new code without changing legacy implementations.