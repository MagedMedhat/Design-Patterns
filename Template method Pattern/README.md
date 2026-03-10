# Respawn Routine Template Method Pattern

This documentation describes a Java codebase that models a character respawn system using the **Template Method** design pattern. The system defines a fixed respawn sequence in an abstract base class (`RespawnRoutine`), while allowing each character class — Warrior, Mage, and Rogue — to provide their own specific implementations of each step. This ensures all characters follow the same respawn structure while retaining unique behavior.

---

## RespawnRoutine.java

This file defines the **RespawnRoutine** abstract class, which serves as the template for all character respawn sequences.

```java
public abstract class RespawnRoutine {
    public final void respawn(){
        resetHealth();
        placeAtCheckpoint();
        restoreInventory();
        respawnEffect();
        System.out.println("Respawn complete!\n");
    }

    protected abstract void resetHealth();
    protected abstract void placeAtCheckpoint();
    protected abstract void restoreInventory();

    protected void respawnEffect(){}
}
```

- **Purpose:** Defines the skeleton of the respawn algorithm and enforces the order of steps across all subclasses.
- **Methods:**
  - `respawn()`: The **template method** — declared `final` so subclasses cannot alter the sequence. Calls each step in order and prints a completion message.
  - `resetHealth()`: Abstract hook — each subclass must define how health is restored.
  - `placeAtCheckpoint()`: Abstract hook — each subclass must define where the character respawns.
  - `restoreInventory()`: Abstract hook — each subclass must define which items are restored.
  - `respawnEffect()`: Optional hook with a default empty implementation — subclasses may override to add a visual effect.

---

## WarriorRespawn.java

This file defines the **WarriorRespawn** class, implementing the respawn steps for the Warrior character.

```java
public class WarriorRespawn extends RespawnRoutine {
    @Override
    protected void resetHealth(){
        System.out.println("Warrior's health restored to FULL!");
    }

    @Override
    protected void placeAtCheckpoint(){
        System.out.println("Warrior respawns at the frontline camp.");
    }

    @Override
    protected void restoreInventory(){
        System.out.println("Restoring heavy armor and broadsword.");
    }

    @Override
    protected void respawnEffect(){
        System.out.println("The warrior lets out a battle cry,sword glows brightly!");
    }
}
```

- **Purpose:** Provides the Warrior-specific behavior for each step of the respawn sequence.
- **Methods:**
  - `resetHealth()`: Restores the Warrior's health to full.
  - `placeAtCheckpoint()`: Respawns the Warrior at the frontline camp.
  - `restoreInventory()`: Restores heavy armor and a broadsword.
  - `respawnEffect()`: Plays a battle cry effect with a glowing sword.

---

## MageRespawn.java

This file defines the **MageRespawn** class, implementing the respawn steps for the Mage character.

```java
public class MageRespawn extends RespawnRoutine {
    @Override
    protected void resetHealth(){
        System.out.println("Mage's health restored to 70%.");
    }

    @Override
    protected void placeAtCheckpoint(){
        System.out.println("Mage respawn at the enchanted tower.");
    }

    @Override
    protected void restoreInventory(){
        System.out.println("Restoring staff and mana potions.");
    }

    @Override
    protected void respawnEffect(){
        System.out.println("Magical sparkles surround the mage as arcane runes glow.");
    }
}
```

- **Purpose:** Provides the Mage-specific behavior for each step of the respawn sequence.
- **Methods:**
  - `resetHealth()`: Restores the Mage's health to 70%.
  - `placeAtCheckpoint()`: Respawns the Mage at the enchanted tower.
  - `restoreInventory()`: Restores a staff and mana potions.
  - `respawnEffect()`: Plays a magical sparkle effect with glowing arcane runes.

---

## RogueRespawn.java

This file defines the **RogueRespawn** class, implementing the respawn steps for the Rogue character.

```java
public class RogueRespawn extends RespawnRoutine {
    @Override
    protected void resetHealth() {
        System.out.println("Rogue's health restored to 50% (high risk, high reward).");
    }

    @Override
    protected void placeAtCheckpoint() {
        System.out.println("Rogue respawns at the shadow outpost.");
    }

    @Override
    protected void restoreInventory() {
        System.out.println("Restoring daggers and smoke bombs.");
    }

    @Override
    protected void respawnEffect() {
        System.out.println("A puff of smoke — the rogue reappears in stealth.");
    }
}
```

- **Purpose:** Provides the Rogue-specific behavior for each step of the respawn sequence.
- **Methods:**
  - `resetHealth()`: Restores the Rogue's health to only 50%, reflecting a high-risk playstyle.
  - `placeAtCheckpoint()`: Respawns the Rogue at the shadow outpost.
  - `restoreInventory()`: Restores daggers and smoke bombs.
  - `respawnEffect()`: Plays a smoke puff effect with the rogue reappearing in stealth.

---

## Game.java

This file contains the **Game** entry point, which demonstrates the template method pattern across all three character types.

```java
public class Game {
    public static void main(String[] args) {
        RespawnRoutine warrior=new WarriorRespawn();
        RespawnRoutine mage=new MageRespawn();
        RespawnRoutine rogue=new RogueRespawn();
        
        System.out.println("== Warrior Respawn ==");
        warrior.respawn();
        
        System.out.println("== Mage Respawn ==");
        mage.respawn();

        System.out.println("== Rogue Respawn ==");
        rogue.respawn();
    }
}
```

- **Purpose:** Demonstrates how each character subclass runs the same respawn sequence with its own unique behavior.
- **Workflow:**
  1. Creates a `WarriorRespawn`, `MageRespawn`, and `RogueRespawn`, each referenced through the `RespawnRoutine` type.
  2. Calls `respawn()` on each — the template method handles the sequence automatically, delegating each step to the appropriate subclass.

---

## System Architecture

This system demonstrates the **Template Method Pattern**. The `RespawnRoutine` abstract class defines the fixed algorithm skeleton in the `respawn()` method. Each subclass (`WarriorRespawn`, `MageRespawn`, `RogueRespawn`) fills in the steps without changing the overall structure. The `respawnEffect()` method is an optional hook that subclasses may override.

### Class Relationships

```mermaid
classDiagram
    class RespawnRoutine {
        <<Abstract>>
        +final void respawn()
        #abstract void resetHealth()*
        #abstract void placeAtCheckpoint()*
        #abstract void restoreInventory()*
        #void respawnEffect()
    }

    class WarriorRespawn {
        #void resetHealth()
        #void placeAtCheckpoint()
        #void restoreInventory()
        #void respawnEffect()
    }

    class MageRespawn {
        #void resetHealth()
        #void placeAtCheckpoint()
        #void restoreInventory()
        #void respawnEffect()
    }

    class RogueRespawn {
        #void resetHealth()
        #void placeAtCheckpoint()
        #void restoreInventory()
        #void respawnEffect()
    }

    class Game {
        +void main(String[] args)
    }

    RespawnRoutine <|-- WarriorRespawn
    RespawnRoutine <|-- MageRespawn
    RespawnRoutine <|-- RogueRespawn
    Game ..> RespawnRoutine
```

- **RespawnRoutine** is the abstract base class that defines and locks the respawn algorithm.
- **WarriorRespawn**, **MageRespawn**, and **RogueRespawn** each extend it with character-specific step implementations.
- **Game** uses the base type `RespawnRoutine` to call `respawn()`, remaining decoupled from the concrete subclasses.

---

## Data Flow

When the game runs, the following process occurs as the template method delegates each step to the appropriate subclass implementation.

```mermaid
flowchart TD
    Start[Game creates WarriorRespawn / MageRespawn / RogueRespawn]
    CallRespawn[Call respawn on RespawnRoutine reference]
    ResetHealth[Template calls resetHealth - subclass implementation]
    PlaceCheckpoint[Template calls placeAtCheckpoint - subclass implementation]
    RestoreInventory[Template calls restoreInventory - subclass implementation]
    RespawnEffect[Template calls respawnEffect - subclass override or empty default]
    Complete[Print Respawn complete]

    Start --> CallRespawn
    CallRespawn --> ResetHealth
    ResetHealth --> PlaceCheckpoint
    PlaceCheckpoint --> RestoreInventory
    RestoreInventory --> RespawnEffect
    RespawnEffect --> Complete
```

- The `Game` creates each character's respawn object and calls `respawn()` through the base class reference.
- The template method enforces the fixed sequence, delegating each step to whichever subclass is currently executing.
- The optional `respawnEffect()` hook is called every time — subclasses that override it produce a unique effect, while those that don't fall back to the empty default.

---

## Key Classes Reference

| Class              | Location               | Responsibility                                                                      |
|--------------------|------------------------|--------------------------------------------------------------------------------------|
| `RespawnRoutine`   | RespawnRoutine.java    | Abstract base class defining the fixed respawn algorithm template.                  |
| `WarriorRespawn`   | WarriorRespawn.java    | Implements respawn steps for the Warrior with full health and frontline placement.  |
| `MageRespawn`      | MageRespawn.java       | Implements respawn steps for the Mage with partial health and tower placement.      |
| `RogueRespawn`     | RogueRespawn.java      | Implements respawn steps for the Rogue with low health and stealth reappearance.    |
| `Game`             | Game.java              | Entry point demonstrating the template method across all three character types.     |

---

## Summary

- This codebase applies the **Template Method** design pattern, defining a fixed respawn sequence in `RespawnRoutine` while allowing each character class to customize individual steps.
- The `respawn()` method is declared `final`, ensuring the order — `resetHealth()`, `placeAtCheckpoint()`, `restoreInventory()`, `respawnEffect()` — cannot be changed by subclasses.
- `respawnEffect()` acts as an optional hook: all three subclasses override it, but its empty default means it is safe to skip.
- This approach eliminates code duplication in the shared algorithm, enforces a consistent respawn flow, and makes it easy to add new character types by simply extending `RespawnRoutine`.