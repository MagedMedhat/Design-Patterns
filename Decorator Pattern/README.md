# Enemy Buff Decorator Pattern

This documentation covers a Java codebase that models a game enemy system using the **Decorator** design pattern. The system allows various "buffs" to wrap enemies and change their attack, defense, and description dynamically. Multiple buffs can stack to create complex enemy variants at runtime.

---

## Enemy.java

This file defines the **Enemy** abstract base class for all enemies and decorators.

```java
public abstract class Enemy {
    public abstract int getAttack();
    public abstract int getDefense();
    public abstract String getDescription();
}
```

- **Purpose:** Provides a common interface for all enemy types and enemy buffs.
- **Methods:**
  - `+abstract int getAttack()`: Returns the enemy attack value.
  - `+abstract int getDefense()`: Returns the enemy defense value.
  - `+abstract String getDescription()`: Returns a textual description of the enemy.

---

## EnemyBuff.java

This file defines the **EnemyBuff** abstract decorator class.

```java
public abstract class EnemyBuff extends Enemy {
    protected Enemy enemy;
    public EnemyBuff(Enemy enemy){
        this.enemy=enemy;
    }
}
```

- **Purpose:** Serves as a base decorator that wraps an `Enemy` and still behaves like an `Enemy`.
- **Fields:**
  - `#Enemy enemy`: The wrapped enemy instance being decorated.
- **Constructor:**
  - `+EnemyBuff(Enemy enemy)`: Stores the enemy to be decorated.

---

## HugeGoblin.java

This file defines the **HugeGoblin** concrete enemy.

```java
public class HugeGoblin extends Enemy {
    @Override public int getAttack(){ return 10; }
    @Override public int getDefense(){ return 5; }
    @Override public String getDescription(){ return "HugeGoblin"; }
}
```

- **Purpose:** Represents a base goblin enemy with fixed stats.
- **Methods:**
  - `+int getAttack()`: Always returns `10`.
  - `+int getDefense()`: Always returns `5`.
  - `+String getDescription()`: Always returns `"HugeGoblin"`.

---

## SkeletonKing.java

This file defines the **SkeletonKing** concrete enemy.

```java
public class SkeletonKing extends Enemy {
    @Override public int getAttack(){ return 15; }
    @Override public int getDefense(){ return 10; }
    @Override public String getDescription(){ return "SkeletonKing"; }
}
```

- **Purpose:** Represents a base skeleton boss enemy with higher stats.
- **Methods:**
  - `+int getAttack()`: Always returns `15`.
  - `+int getDefense()`: Always returns `10`.
  - `+String getDescription()`: Always returns `"SkeletonKing"`.

---

## PowerUp.java

This file defines the **PowerUp** buff decorator.

```java
public class PowerUp extends EnemyBuff {
    public PowerUp(Enemy enemy){ super(enemy); }
    @Override public int getAttack(){ return enemy.getAttack()+5; }
    @Override public int getDefense(){ return enemy.getDefense(); }
    @Override public String getDescription(){ return enemy.getDescription()+", with PowerUp"; }
}
```

- **Purpose:** Increases the enemy attack while keeping defense unchanged.
- **Methods:**
  - `+int getAttack()`: Returns wrapped enemy attack plus `5`.
  - `+int getDefense()`: Returns wrapped enemy defense unchanged.
  - `+String getDescription()`: Appends `", with PowerUp"` to the wrapped enemy description.

---

## ArmorUp.java

This file defines the **ArmorUp** buff decorator.

```java
public class ArmorUp extends EnemyBuff {
    public ArmorUp(Enemy enemy){ super(enemy); }
    @Override public int getAttack(){ return enemy.getAttack(); }
    @Override public int getDefense(){ return enemy.getDefense()+5; }
    @Override public String getDescription(){ return enemy.getDescription()+", with ArmorUp"; }
}
```

- **Purpose:** Increases the enemy defense while keeping attack unchanged.
- **Methods:**
  - `+int getAttack()`: Returns wrapped enemy attack unchanged.
  - `+int getDefense()`: Returns wrapped enemy defense plus `5`.
  - `+String getDescription()`: Appends `", with ArmorUp"` to the wrapped enemy description.

---

## RageMode.java

This file defines the **RageMode** buff decorator.

```java
public class RageMode extends EnemyBuff {
    public RageMode(Enemy enemy){ super(enemy); }
    @Override public int getAttack(){ return enemy.getAttack()+7; }
    @Override public int getDefense(){ return enemy.getDefense()+3; }
    @Override public String getDescription(){ return enemy.getDescription()+", in RageMode"; }
}
```

- **Purpose:** Increases both attack and defense of the enemy.
- **Methods:**
  - `+int getAttack()`: Returns wrapped enemy attack plus `7`.
  - `+int getDefense()`: Returns wrapped enemy defense plus `3`.
  - `+String getDescription()`: Appends `", in RageMode"` to the wrapped enemy description.

---

## PoisonEffect.java

This file defines the **PoisonEffect** buff decorator.

```java
public class PoisonEffect extends EnemyBuff {
    public PoisonEffect(Enemy enemy){ super(enemy); }
    @Override public int getAttack(){ return enemy.getAttack()+3; }
    @Override public int getDefense(){ return enemy.getDefense(); }
    @Override public String getDescription(){ return enemy.getDescription()+", with PoisonEffect"; }
}
```

- **Purpose:** Adds a poison-themed buff while increasing attack.
- **Methods:**
  - `+int getAttack()`: Returns wrapped enemy attack plus `3`.
  - `+int getDefense()`: Returns wrapped enemy defense unchanged.
  - `+String getDescription()`: Appends `", with PoisonEffect"` to the wrapped enemy description.

---

## GameDemo.java

This file defines the **GameDemo** entry point, which demonstrates buff stacking.

```java
public class GameDemo {
    public static void main(String[] args) {
        Enemy goblin=new HugeGoblin();
        goblin=new PowerUp(goblin);
        goblin=new ArmorUp(goblin);
        goblin=new PoisonEffect(goblin);
        // ...
        Enemy skeleton=new SkeletonKing();
        skeleton=new RageMode(skeleton);
        skeleton=new PoisonEffect(skeleton);
        // ...
    }
}
```

- **Purpose:** Shows how to create base enemies and decorate them with multiple buffs.
- **Workflow:**
  1. Creates a `HugeGoblin` and wraps it with `PowerUp`, `ArmorUp`, and `PoisonEffect`.
  2. Prints the final description, attack, and defense of the decorated goblin.
  3. Creates a `SkeletonKing` and wraps it with `RageMode` and `PoisonEffect`, then prints its stats.

---

## System Architecture

This system implements the **Decorator Pattern**. There is a clear separation between base enemies (`HugeGoblin`, `SkeletonKing`) and decorators (`PowerUp`, `ArmorUp`, `RageMode`, `PoisonEffect`). Each buff modifies the wrapped enemy stats and description while preserving the `Enemy` interface.

### Class Relationships

```mermaid
classDiagram
    class Enemy {
        <<Abstract>>
        +abstract int getAttack()
        +abstract int getDefense()
        +abstract String getDescription()
    }

    class EnemyBuff {
        <<Abstract>>
        #Enemy enemy
        +EnemyBuff(Enemy enemy)
    }

    class HugeGoblin {
        +int getAttack()
        +int getDefense()
        +String getDescription()
    }

    class SkeletonKing {
        +int getAttack()
        +int getDefense()
        +String getDescription()
    }

    class PowerUp {
        +PowerUp(Enemy enemy)
        +int getAttack()
        +int getDefense()
        +String getDescription()
    }

    class ArmorUp {
        +ArmorUp(Enemy enemy)
        +int getAttack()
        +int getDefense()
        +String getDescription()
    }

    class RageMode {
        +RageMode(Enemy enemy)
        +int getAttack()
        +int getDefense()
        +String getDescription()
    }

    class PoisonEffect {
        +PoisonEffect(Enemy enemy)
        +int getAttack()
        +int getDefense()
        +String getDescription()
    }

    class GameDemo {
        +void main(String[] args)
    }

    Enemy <|-- HugeGoblin
    Enemy <|-- SkeletonKing
    Enemy <|-- EnemyBuff
    EnemyBuff <|-- PowerUp
    EnemyBuff <|-- ArmorUp
    EnemyBuff <|-- RageMode
    EnemyBuff <|-- PoisonEffect
    EnemyBuff o-- Enemy
    GameDemo ..> Enemy
```

- **Enemy** is the abstract root for both base enemies and decorators — marked `<<Abstract>>` since it cannot be instantiated directly.
- **EnemyBuff** extends `Enemy` and wraps an `Enemy` instance — also `<<Abstract>>` as it is never instantiated directly.
- The `o--` aggregation on `EnemyBuff` shows it holds a reference to the `Enemy` it wraps.
- Each concrete buff class extends `EnemyBuff` and uses the wrapped `Enemy` to compute new values.

---

## Data Flow

When the game composes a buffed enemy, the following process occurs at runtime when querying stats.

```mermaid
flowchart TD
    CreateBase[Create base enemy — HugeGoblin or SkeletonKing]
    ApplyBuff1[Wrap with first buff]
    ApplyBuff2[Wrap with second buff]
    ApplyBuff3[Wrap with optional additional buff]
    QueryStats[Call getAttack / getDefense / getDescription]
    Outer[Outermost decorator adds its modifier]
    Delegate[Delegates to next wrapped layer]
    Base[Base enemy returns its fixed value]
    Aggregate[Final value returned up through the chain]

    CreateBase --> ApplyBuff1
    ApplyBuff1 --> ApplyBuff2
    ApplyBuff2 --> ApplyBuff3
    ApplyBuff3 --> QueryStats
    QueryStats --> Outer
    Outer --> Delegate
    Delegate --> Base
    Base --> Aggregate
```

- The base enemy is created first, then each buff wraps the current enemy reference forming a chain.
- When stats or description are requested, each decorator adds its modification and delegates inward to the wrapped enemy.
- The final value is the sum of the base stats and every decorator layer stacked on top.

---

## Key Classes Reference

| Class          | Location          | Responsibility                                                                   |
|----------------|-------------------|----------------------------------------------------------------------------------|
| `Enemy`        | Enemy.java        | Abstract base class for all enemies and decorators.                              |
| `EnemyBuff`    | EnemyBuff.java    | Abstract decorator base — wraps an `Enemy` and extends it.                       |
| `HugeGoblin`   | HugeGoblin.java   | Concrete base enemy with fixed attack `10` and defense `5`.                      |
| `SkeletonKing` | SkeletonKing.java | Concrete base enemy with fixed attack `15` and defense `10`.                     |
| `PowerUp`      | PowerUp.java      | Decorator adding `+5` attack.                                                    |
| `ArmorUp`      | ArmorUp.java      | Decorator adding `+5` defense.                                                   |
| `RageMode`     | RageMode.java     | Decorator adding `+7` attack and `+3` defense.                                   |
| `PoisonEffect` | PoisonEffect.java | Decorator adding `+3` attack.                                                    |
| `GameDemo`     | GameDemo.java     | Entry point demonstrating buff stacking on two different base enemies.           |

---

## Summary

- This codebase is a direct implementation of the **Decorator** pattern applied to game enemies.
- **Base enemies** (`HugeGoblin`, `SkeletonKing`) provide fixed stats and descriptions.
- **Buff decorators** (`PowerUp`, `ArmorUp`, `RageMode`, `PoisonEffect`) wrap enemies and adjust their stats while preserving the same interface.
- Buffs stack by repeatedly wrapping the enemy, so final values depend on the combination and order of decorators.