# Player Health System — Observer Pattern with MVC

This documentation describes a Java codebase that models a player health system using the **Observer** design pattern combined with an **MVC (Model-View-Controller)** structure. The `PlayerHealth` model maintains the player's health state and notifies all registered `HealthObserver` instances whenever it changes. This decouples the health logic entirely from its visual representations — a HUD health bar and a game-over screen — allowing any number of observers to react to health changes without the model knowing anything about them.

---

## HealthObserver.java

This file defines the **HealthObserver** interface, which all observer types must implement.

```java
public interface HealthObserver {
    void updateHealth(int health, int maxHealth);
}
```

- **Purpose:** Specifies the contract for all observers that wish to be notified of health changes.
- **Methods:**
  - `updateHealth(int health, int maxHealth)`: Called by the model whenever the player's health changes, providing the current health and maximum health values.

---

## HealthModel.java

This file defines the **HealthModel** interface, specifying the full contract for any observable health model.

```java
public interface HealthModel {
    int getHealth();
    void takeDamage(int amount);
    void heal(int amount);
    void registerObserver(HealthObserver o);
    void removeObserver(HealthObserver o);
    void notifyObservers();
}
```

- **Purpose:** Defines the unified interface for the model layer — covering both health mutation and the observer registration lifecycle.
- **Methods:**
  - `+int getHealth()`: Returns the current health value.
  - `+void takeDamage(int amount)`: Reduces health by the given amount.
  - `+void heal(int amount)`: Increases health by the given amount.
  - `+void registerObserver(HealthObserver o)`: Adds an observer to the notification list.
  - `+void removeObserver(HealthObserver o)`: Removes an observer from the notification list.
  - `+void notifyObservers()`: Pushes the current health state to all registered observers.

---

## PlayerHealth.java

This file defines the **PlayerHealth** class, the concrete implementation of `HealthModel` and the core subject in the Observer pattern.

```java
public class PlayerHealth implements HealthModel {
    private int health;
    private int maxHealth;
    private List<HealthObserver> observers=new ArrayList<>();

    public PlayerHealth(int maxHealth){
        this.maxHealth=maxHealth;
        this.health=maxHealth;
    }

    @Override
    public void takeDamage(int amount){
        health=Math.max(0, health-amount);
        notifyObservers();
    }

    @Override
    public void heal(int amount){
        health=Math.min(maxHealth, health+amount);
        notifyObservers();
    }

    @Override
    public void notifyObservers(){
        for(HealthObserver o:observers){
            o.updateHealth(health,maxHealth);
        }
    }
    // ...
}
```

- **Purpose:** Implements the observable health model — manages current and maximum health, enforces health bounds, and notifies all registered observers after every change.
- **Fields:**
  - `-int health`: The player's current health value.
  - `-int maxHealth`: The player's maximum health value.
  - `-List<HealthObserver> observers`: The list of registered observers to notify on change.
- **Constructor:**
  - `+PlayerHealth(int maxHealth)`: Initializes health to `maxHealth` and sets up the observer list.
- **Methods:**
  - `+int getHealth()`: Returns the current health.
  - `+void takeDamage(int amount)`: Reduces health, clamping it to a minimum of `0`, then calls `notifyObservers()`.
  - `+void heal(int amount)`: Increases health, clamping it to a maximum of `maxHealth`, then calls `notifyObservers()`.
  - `+void registerObserver(HealthObserver o)`: Appends an observer to the list.
  - `+void removeObserver(HealthObserver o)`: Removes an observer from the list.
  - `+void notifyObservers()`: Iterates over all observers and calls `updateHealth(health, maxHealth)` on each.

---

## HealthBarView.java

This file defines the **HealthBarView** class, an observer that renders a text-based HUD health bar whenever health changes.

```java
public class HealthBarView implements HealthObserver {
    @Override
    public void updateHealth(int health, int maxHealth){
        int barLength=20;
        int filled=(int)((health/(double)maxHealth)*barLength);
        StringBuilder bar=new StringBuilder("[");
        for(int i=0;i<barLength;i++){
            bar.append(i<filled ? "|" : " ");
        }
        bar.append("] ").append(health).append("/").append(maxHealth);
        System.out.println("[HEALTH BAR] "+bar);
    }
}
```

- **Purpose:** Implements the visual health bar view — renders a 20-character proportional bar in the console every time health is updated.
- **Methods:**
  - `+void updateHealth(int health, int maxHealth)`: Calculates the number of filled segments proportional to the current health ratio, builds a visual bar string, and prints it.

---

## GameOverView.java

This file defines the **GameOverView** class, an observer that watches for a zero-health condition and triggers the game-over sequence.

```java
public class GameOverView implements HealthObserver {
    @Override
    public void updateHealth(int health, int maxHealth){
        if(health<=0){
            System.out.println("[GAME OVER] Player has died. Respawn?");
            System.exit(0);
        }
    }
}
```

- **Purpose:** Implements the game-over view — monitors each health update and terminates the program when health reaches zero.
- **Methods:**
  - `+void updateHealth(int health, int maxHealth)`: Checks if `health <= 0`; if so, prints a game-over message and calls `System.exit(0)`.

---

## HealthController.java

This file defines the **HealthController** class, which acts as the controller layer between the demo entry point and the health model.

```java
public class HealthController {
    private HealthModel model;

    public HealthController(HealthModel model){
        this.model=model;
    }

    public void playerTakesDamage(int dmg){
        model.takeDamage(dmg);
    }

    public void playerHeals(int hp){
        model.heal(hp);
    }
}
```

- **Purpose:** Translates player input actions into model mutations, keeping the entry point decoupled from the `HealthModel` interface directly.
- **Fields:**
  - `-HealthModel model`: The health model this controller operates on.
- **Constructor:**
  - `+HealthController(HealthModel model)`: Stores the model reference.
- **Methods:**
  - `+void playerTakesDamage(int dmg)`: Forwards a damage call to `model.takeDamage()`.
  - `+void playerHeals(int hp)`: Forwards a heal call to `model.heal()`.

---

## HealthSystemDemo.java

This file contains the **HealthSystemDemo** entry point, which wires the full MVC structure together and simulates a sequence of damage and healing events.

```java
public class HealthSystemDemo {
    public static void main(String[] args) {
        PlayerHealth model=new PlayerHealth(100);
        HealthController controller=new HealthController(model);

        HealthBarView bar=new HealthBarView();
        GameOverView gameOver=new GameOverView();

        model.registerObserver(bar);
        model.registerObserver(gameOver);

        controller.playerTakesDamage(30);
        controller.playerHeals(15);
        controller.playerTakesDamage(70);
        controller.playerTakesDamage(20);
    }
}
```

- **Purpose:** Demonstrates the full Observer + MVC system by registering two observers and running a sequence of health changes that ultimately results in death.
- **Workflow:**
  1. Creates a `PlayerHealth` model with `maxHealth = 100`.
  2. Creates a `HealthController` wrapping the model.
  3. Registers `HealthBarView` and `GameOverView` as observers on the model.
  4. Applies damage and healing through the controller — each call triggers `notifyObservers()`, updating both views.
  5. After the final damage brings health to zero, `GameOverView` calls `System.exit(0)`.

---

## System Architecture

This system combines the **Observer Pattern** with an **MVC structure**. `PlayerHealth` is the subject (Model) — it maintains state and manages the observer list. `HealthBarView` and `GameOverView` are the observers (Views) — they react to state changes without holding any health logic. `HealthController` is the controller — it mediates between the entry point and the model. The `HealthModel` and `HealthObserver` interfaces keep every layer fully decoupled.

### Class Relationships

```mermaid
classDiagram
    class HealthObserver {
        <<Interface>>
        +void updateHealth(int health, int maxHealth)
    }

    class HealthModel {
        <<Interface>>
        +int getHealth()
        +void takeDamage(int amount)
        +void heal(int amount)
        +void registerObserver(HealthObserver o)
        +void removeObserver(HealthObserver o)
        +void notifyObservers()
    }

    class PlayerHealth {
        -int health
        -int maxHealth
        -List~HealthObserver~ observers
        +PlayerHealth(int maxHealth)
        +int getHealth()
        +void takeDamage(int amount)
        +void heal(int amount)
        +void registerObserver(HealthObserver o)
        +void removeObserver(HealthObserver o)
        +void notifyObservers()
    }

    class HealthBarView {
        +void updateHealth(int health, int maxHealth)
    }

    class GameOverView {
        +void updateHealth(int health, int maxHealth)
    }

    class HealthController {
        -HealthModel model
        +HealthController(HealthModel model)
        +void playerTakesDamage(int dmg)
        +void playerHeals(int hp)
    }

    class HealthSystemDemo {
        +void main(String[] args)
    }

    HealthModel <|.. PlayerHealth
    HealthObserver <|.. HealthBarView
    HealthObserver <|.. GameOverView
    PlayerHealth o-- HealthObserver
    HealthController --> HealthModel
    HealthSystemDemo ..> HealthController
    HealthSystemDemo ..> PlayerHealth
    HealthSystemDemo ..> HealthBarView
    HealthSystemDemo ..> GameOverView
```

- **HealthModel** is the subject interface — any observable health implementation must implement it.
- **PlayerHealth** is the concrete subject — it holds health state and the observer list.
- **HealthObserver** is the observer interface — any view reacting to health changes must implement it.
- **HealthBarView** and **GameOverView** are the concrete observers, each reacting differently to the same `updateHealth()` call.
- The `o--` aggregation on `PlayerHealth` shows it owns a collection of `HealthObserver` instances.
- **HealthController** sits between the entry point and the model, acting as the MVC controller layer.
- **HealthSystemDemo** wires everything together and drives the simulation.

---

## Data Flow

When the demo runs, the following process occurs as health changes propagate from the controller through the model to all registered observers.

```mermaid
flowchart TD
    Start[HealthSystemDemo creates PlayerHealth and HealthController]
    Register[HealthBarView and GameOverView registered as observers]
    Input[HealthSystemDemo calls playerTakesDamage or playerHeals on Controller]
    Controller[HealthController forwards call to HealthModel]
    ModelUpdate[PlayerHealth updates health value with clamping]
    Notify[PlayerHealth calls notifyObservers]
    BarUpdate[HealthBarView renders updated health bar to console]
    GameOverCheck[GameOverView checks if health is zero]
    Alive[Health above zero — continue]
    Dead[Health at zero — print Game Over and exit]

    Start --> Register
    Register --> Input
    Input --> Controller
    Controller --> ModelUpdate
    ModelUpdate --> Notify
    Notify --> BarUpdate
    Notify --> GameOverCheck
    GameOverCheck --> Alive
    GameOverCheck --> Dead
    Alive --> Input
```

- Every action flows through the controller, which calls the model directly.
- The model mutates its state with clamping, then immediately calls `notifyObservers()`.
- All registered observers receive `updateHealth()` in registration order — `HealthBarView` renders first, then `GameOverView` checks for death.
- If health hits zero, `GameOverView` terminates the program; otherwise the loop continues with the next input.

---

## Key Classes Reference

| Class                | Location                  | Responsibility                                                                              |
|----------------------|---------------------------|---------------------------------------------------------------------------------------------|
| `HealthObserver`     | HealthObserver.java       | Observer interface — contract for all views reacting to health changes.                    |
| `HealthModel`        | HealthModel.java          | Subject interface — contract for any observable health model implementation.               |
| `PlayerHealth`       | PlayerHealth.java         | Concrete subject — manages health state, enforces bounds, and notifies observers.          |
| `HealthBarView`      | HealthBarView.java        | Concrete observer — renders a proportional text health bar on every health update.         |
| `GameOverView`       | GameOverView.java         | Concrete observer — monitors for zero health and triggers the game-over sequence.          |
| `HealthController`   | HealthController.java     | MVC controller — translates player actions into model mutations.                           |
| `HealthSystemDemo`   | HealthSystemDemo.java     | Entry point — wires the full system and simulates a sequence of damage and healing events. |

---

## Summary

- This codebase applies the **Observer** design pattern, allowing `PlayerHealth` to broadcast health changes to any number of registered views without knowing anything about them.
- `HealthBarView` and `GameOverView` implement `HealthObserver` independently — each reacts to the same `updateHealth()` notification in a completely different way.
- The system is also structured as **MVC**: `PlayerHealth` is the Model, `HealthBarView` and `GameOverView` are the Views, and `HealthController` is the Controller.
- Health clamping (`Math.max(0, ...)` and `Math.min(maxHealth, ...)`) is enforced inside the model, ensuring no observer ever receives an out-of-bounds value.
- Adding a new reaction to health changes — such as a low-health warning UI or a sound effect trigger — requires only a new class implementing `HealthObserver` and a single `registerObserver()` call, with zero changes to the model or controller.