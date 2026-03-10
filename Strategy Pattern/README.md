# Game Character — Strategy Pattern

This documentation covers a Java codebase that models a flexible game character system using the **Strategy** design pattern for movement and attack behaviors. The system allows both behaviors to be swapped at runtime without changing the character class, promoting extensibility and separation of concerns.

---

## AttackBehavior.java

This file defines the **AttackBehavior** interface, the strategy contract for all attack types.

```java
public interface AttackBehavior {
    void attack();
}
```

- **Purpose:** Allows various attack implementations to be created and swapped at runtime without the character knowing which one is active.
- **Methods:**
  - `+void attack()`: Executes the encapsulated attack action.

---

## MoveBehavior.java

This file defines the **MoveBehavior** interface, the strategy contract for all movement types.

```java
public interface MoveBehavior {
    void move();
}
```

- **Purpose:** Enables polymorphic movement actions for game characters.
- **Methods:**
  - `+void move()`: Executes the encapsulated movement action.

---

## WalkBehavior.java

This file defines the **WalkBehavior** concrete movement strategy.

```java
public class WalkBehavior implements MoveBehavior {
    public void move(){ System.out.println("Walking on the ground"); }
}
```

- **Purpose:** Provides ground-based walking movement.
- **Methods:**
  - `+void move()`: Prints `"Walking on the ground"`.

---

## FlyBehavior.java

This file defines the **FlyBehavior** concrete movement strategy.

```java
public class FlyBehavior implements MoveBehavior {
    public void move(){ System.out.println("Flying through the air!"); }
}
```

- **Purpose:** Provides aerial flying movement.
- **Methods:**
  - `+void move()`: Prints `"Flying through the air!"`.

---

## TeleportBehavior.java

This file defines the **TeleportBehavior** concrete movement strategy.

```java
public class TeleportBehavior implements MoveBehavior {
    public void move(){ System.out.println("Teleporting instantly!"); }
}
```

- **Purpose:** Provides instant teleportation movement.
- **Methods:**
  - `+void move()`: Prints `"Teleporting instantly!"`.

---

## PunchBehavior.java

This file defines the **PunchBehavior** concrete attack strategy.

```java
public class PunchBehavior implements AttackBehavior {
    public void attack(){ System.out.println("Punching with fists!"); }
}
```

- **Purpose:** Provides a melee punch attack.
- **Methods:**
  - `+void attack()`: Prints `"Punching with fists!"`.

---

## ShootBehavior.java

This file defines the **ShootBehavior** concrete attack strategy.

```java
public class ShootBehavior implements AttackBehavior {
    public void attack(){ System.out.println("Shooting with a blaster!"); }
}
```

- **Purpose:** Provides a ranged blaster attack.
- **Methods:**
  - `+void attack()`: Prints `"Shooting with a blaster!"`.

---

## MagicSpellBehavior.java

This file defines the **MagicSpellBehavior** concrete attack strategy.

```java
public class MagicSpellBehavior implements AttackBehavior {
    public void attack(){ System.out.println("Casting a powerful spell!"); }
}
```

- **Purpose:** Provides a magical spell attack.
- **Methods:**
  - `+void attack()`: Prints `"Casting a powerful spell!"`.

---

## gameCharacter.java

This file defines the **gameCharacter** base class, which holds the two strategy references and delegates all behavior to them.

```java
public class gameCharacter {
    private MoveBehavior moveBehavior;
    private AttackBehavior attackBehavior;

    public gameCharacter(MoveBehavior mb, AttackBehavior ab){
        this.moveBehavior = mb;
        this.attackBehavior = ab;
    }

    public void performMove(){ moveBehavior.move(); }
    public void performAttack(){ attackBehavior.attack(); }
    public void setMoveBehavior(MoveBehavior mb){ this.moveBehavior = mb; }
    public void setAttackBehavior(AttackBehavior ab){ this.attackBehavior = ab; }
    public void display(){ System.out.println("I am a powerful game character!"); }
}
```

- **Purpose:** Encapsulates both strategy references and delegates `performMove()` and `performAttack()` to whichever strategies are currently set — enabling full runtime behavior swapping.
- **Fields:**
  - `-MoveBehavior moveBehavior`: The currently active movement strategy.
  - `-AttackBehavior attackBehavior`: The currently active attack strategy.
- **Constructor:**
  - `+gameCharacter(MoveBehavior mb, AttackBehavior ab)`: Initializes the character with starting movement and attack strategies.
- **Methods:**
  - `+void performMove()`: Delegates to `moveBehavior.move()`.
  - `+void performAttack()`: Delegates to `attackBehavior.attack()`.
  - `+void setMoveBehavior(MoveBehavior mb)`: Replaces the active movement strategy at runtime.
  - `+void setAttackBehavior(AttackBehavior ab)`: Replaces the active attack strategy at runtime.
  - `+void display()`: Prints a character identification message.

---

## GameTest.java

This file contains the **GameTest** entry point, which demonstrates runtime behavior swapping across three upgrade stages.

```java
public class GameTest {
    public static void main(String[] args) {
        Player player = new Player(new WalkBehavior(), new PunchBehavior());
        player.display();

        System.out.println("\n-- Initial Behavior --");
        player.performMove();
        player.performAttack();

        System.out.println("\n-- Power-up Collected! --");
        player.setMoveBehavior(new FlyBehavior());
        player.setAttackBehavior(new ShootBehavior());
        player.performMove();
        player.performAttack();

        System.out.println("\n-- Final Upgrade --");
        player.setMoveBehavior(new TeleportBehavior());
        player.setAttackBehavior(new MagicSpellBehavior());
        player.performMove();
        player.performAttack();
    }
}
```

- **Purpose:** Shows how strategies can be swapped at runtime as the player progresses through the game.
- **Workflow:**
  1. Player starts with `WalkBehavior` and `PunchBehavior`.
  2. After collecting a power-up, behaviors are swapped to `FlyBehavior` and `ShootBehavior`.
  3. After a final upgrade, behaviors are swapped to `TeleportBehavior` and `MagicSpellBehavior`.

---

## System Architecture

This system demonstrates the **Strategy Pattern**. `gameCharacter` holds references to `MoveBehavior` and `AttackBehavior` strategy interfaces rather than hardcoding any specific behavior. Concrete strategies are injected at construction time and can be swapped at any point via the setter methods, without any changes to the character class itself.

### Class Relationships

```mermaid
classDiagram
    class MoveBehavior {
        <<Interface>>
        +void move()
    }

    class AttackBehavior {
        <<Interface>>
        +void attack()
    }

    class WalkBehavior {
        +void move()
    }

    class FlyBehavior {
        +void move()
    }

    class TeleportBehavior {
        +void move()
    }

    class PunchBehavior {
        +void attack()
    }

    class ShootBehavior {
        +void attack()
    }

    class MagicSpellBehavior {
        +void attack()
    }

    class gameCharacter {
        -MoveBehavior moveBehavior
        -AttackBehavior attackBehavior
        +gameCharacter(MoveBehavior mb, AttackBehavior ab)
        +void performMove()
        +void performAttack()
        +void setMoveBehavior(MoveBehavior mb)
        +void setAttackBehavior(AttackBehavior ab)
        +void display()
    }

    class GameTest {
        +void main(String[] args)
    }

    MoveBehavior <|.. WalkBehavior
    MoveBehavior <|.. FlyBehavior
    MoveBehavior <|.. TeleportBehavior
    AttackBehavior <|.. PunchBehavior
    AttackBehavior <|.. ShootBehavior
    AttackBehavior <|.. MagicSpellBehavior
    gameCharacter o-- MoveBehavior
    gameCharacter o-- AttackBehavior
    GameTest ..> gameCharacter
```

- **MoveBehavior** and **AttackBehavior** are interfaces — `<|..` realization arrows connect them to their concrete implementations.
- The `o--` aggregation on `gameCharacter` shows it holds references to both strategy interfaces, not concrete classes.
- **GameTest** depends on `gameCharacter` to drive the demonstration.

---

## Data Flow

When the game runs, the following process occurs as strategies are swapped and executed at each stage of progression.

```mermaid
flowchart TD
    Start[GameTest creates Player with WalkBehavior and PunchBehavior]
    InitialMove[Player.performMove delegates to WalkBehavior.move]
    InitialAttack[Player.performAttack delegates to PunchBehavior.attack]

    PowerUp[GameTest calls setMoveBehavior and setAttackBehavior - power-up]
    FlyMove[Player.performMove delegates to FlyBehavior.move]
    ShootAttack[Player.performAttack delegates to ShootBehavior.attack]

    FinalUpgrade[GameTest calls setMoveBehavior and setAttackBehavior - upgrade]
    TeleportMove[Player.performMove delegates to TeleportBehavior.move]
    SpellAttack[Player.performAttack delegates to MagicSpellBehavior.attack]

    Start --> InitialMove
    InitialMove --> InitialAttack
    InitialAttack --> PowerUp
    PowerUp --> FlyMove
    FlyMove --> ShootAttack
    ShootAttack --> FinalUpgrade
    FinalUpgrade --> TeleportMove
    TeleportMove --> SpellAttack
```

- `gameCharacter` never changes — only the strategy objects it holds are replaced.
- Each `performMove()` and `performAttack()` call is a pure delegation to whichever strategy is currently active.
- Swapping a behavior is a single setter call — instantaneous and with no side effects on other parts of the character.

---

## Key Classes Reference

| Class                | Location                   | Responsibility                                                               |
|----------------------|----------------------------|------------------------------------------------------------------------------|
| `MoveBehavior`       | MoveBehavior.java          | Strategy interface for all movement types.                                   |
| `AttackBehavior`     | AttackBehavior.java        | Strategy interface for all attack types.                                     |
| `WalkBehavior`       | WalkBehavior.java          | Concrete movement strategy — walking.                                        |
| `FlyBehavior`        | FlyBehavior.java           | Concrete movement strategy — flying.                                         |
| `TeleportBehavior`   | TeleportBehavior.java      | Concrete movement strategy — teleportation.                                  |
| `PunchBehavior`      | PunchBehavior.java         | Concrete attack strategy — melee punch.                                      |
| `ShootBehavior`      | ShootBehavior.java         | Concrete attack strategy — ranged blaster.                                   |
| `MagicSpellBehavior` | MagicSpellBehavior.java    | Concrete attack strategy — magic spell.                                      |
| `gameCharacter`      | gameCharacter.java         | Context class holding and delegating to both strategy references.            |
| `GameTest`           | GameTest.java              | Entry point demonstrating runtime strategy swapping across three upgrades.   |

---

## Summary

- This codebase applies the **Strategy** design pattern, fully decoupling movement and attack logic from the character class by encapsulating each behavior in its own interchangeable class.
- `gameCharacter` holds references to `MoveBehavior` and `AttackBehavior` interfaces — it never depends on any specific concrete strategy.
- Both behaviors can be replaced at any point during runtime via `setMoveBehavior()` and `setAttackBehavior()`, with zero modifications to the character class.
- Adding a new attack or movement type requires only a new class implementing the relevant interface — the open/closed principle is fully satisfied.