# Weapon Firing Mode State Pattern

This documentation describes a Java codebase that models a weapon's firing behavior using the **State** design pattern. The system allows a weapon to switch between four distinct states — `SingleShotState`, `BurstState`, `AutoState`, and `ReloadingState` — each encapsulating its own response to trigger presses, trigger releases, and reload commands. This eliminates complex conditional logic inside the `Weapon` class and makes it trivial to add or modify firing modes independently.

---

## WeaponState.java

This file defines the **WeaponState** interface, which all firing mode states must implement.

```java
public interface WeaponState {
    void pressTrigger();
    void releaseTrigger();
    void reload();
}
```

- **Purpose:** Specifies the contract for all weapon states, ensuring every state handles the three core weapon inputs uniformly.
- **Methods:**
  - `pressTrigger()`: Defines what happens when the player presses the trigger in this state.
  - `releaseTrigger()`: Defines what happens when the player releases the trigger in this state.
  - `reload()`: Defines what happens when the player requests a reload in this state.

---

## SingleShotState.java

This file defines the **SingleShotState** class, representing the weapon's semi-automatic firing mode.

```java
public class SingleShotState implements WeaponState {
    private Weapon w;

    public SingleShotState(Weapon w){ this.w=w; }

    @Override
    public void pressTrigger(){
        System.out.println("[Single] Firing once...");
        if(!w.fireOneBullet()){
            w.setState(w.getReloading());
            w.reload();
        }
    }

    @Override public void releaseTrigger(){}

    @Override
    public void reload(){
        w.setState(w.getReloading());
        w.reload();
    }
}
```

- **Purpose:** Fires exactly one bullet per trigger press. Automatically transitions to `ReloadingState` if the magazine is empty.
- **Fields:**
  - `-Weapon w`: Reference to the weapon context this state controls.
- **Constructor:**
  - `+SingleShotState(Weapon w)`: Stores the weapon reference.
- **Methods:**
  - `+void pressTrigger()`: Calls `fireOneBullet()` once; if the magazine is empty, switches state to `ReloadingState` and triggers a reload.
  - `+void releaseTrigger()`: No action in single-shot mode.
  - `+void reload()`: Transitions the weapon to `ReloadingState` and initiates the reload sequence.

---

## BurstState.java

This file defines the **BurstState** class, representing the weapon's burst firing mode.

```java
public class BurstState implements WeaponState {
    private Weapon w;
    private final int Burst=3;

    public BurstState(Weapon w){ this.w=w; }

    @Override
    public void pressTrigger(){
        System.out.println("[Burst] Firing "+Burst+" shots...");
        for(int i=0;i<Burst;i++){
            if(!w.fireOneBullet()){
                w.setState(w.getReloading());
                w.reload();
                return;
            }
        }
    }

    @Override public void releaseTrigger(){}

    @Override
    public void reload(){
        w.setState(w.getReloading());
        w.reload();
    }
}
```

- **Purpose:** Fires a fixed burst of three bullets per trigger press. Transitions to `ReloadingState` mid-burst if the magazine runs dry.
- **Fields:**
  - `-Weapon w`: Reference to the weapon context.
  - `-final int Burst`: The fixed burst size, set to `3`.
- **Constructor:**
  - `+BurstState(Weapon w)`: Stores the weapon reference.
- **Methods:**
  - `+void pressTrigger()`: Fires up to three bullets in a loop; if any shot fails due to an empty magazine, immediately transitions to `ReloadingState` and returns.
  - `+void releaseTrigger()`: No action in burst mode.
  - `+void reload()`: Transitions the weapon to `ReloadingState` and initiates the reload sequence.

---

## AutoState.java

This file defines the **AutoState** class, representing the weapon's fully automatic firing mode.

```java
public class AutoState implements WeaponState {
    private Weapon w;
    private boolean holding=false;

    public AutoState(Weapon w){ this.w=w; }

    @Override
    public void pressTrigger(){
        holding=true;
        System.out.println("[Auto] Holding trigger...");
        while(holding && w.getAmmo()>0){
            w.fireOneBullet();
        }
        if(w.getAmmo()==0){
            w.setState(w.getReloading());
            w.reload();
        }
    }

    @Override
    public void releaseTrigger(){
        holding=false;
        System.out.println("[Auto] Trigger released");
    }

    @Override
    public void reload(){
        w.setState(w.getReloading());
        w.reload();
    }
}
```

- **Purpose:** Fires continuously while the trigger is held and ammo remains. Stops on trigger release or automatically transitions to `ReloadingState` when the magazine is empty.
- **Fields:**
  - `-Weapon w`: Reference to the weapon context.
  - `-boolean holding`: Tracks whether the trigger is currently being held.
- **Constructor:**
  - `+AutoState(Weapon w)`: Stores the weapon reference.
- **Methods:**
  - `+void pressTrigger()`: Sets `holding = true` and fires in a loop until the trigger is released or the magazine empties; transitions to `ReloadingState` if ammo reaches zero.
  - `+void releaseTrigger()`: Sets `holding = false`, stopping the firing loop.
  - `+void reload()`: Transitions the weapon to `ReloadingState` and initiates the reload sequence.

---

## ReloadingState.java

This file defines the **ReloadingState** class, representing the weapon while it is in the process of reloading.

```java
public class ReloadingState implements WeaponState {
    private Weapon w;

    public ReloadingState(Weapon w){ this.w=w; }

    @Override
    public void pressTrigger(){
        System.out.println("[Reloading] Can't fire while reloading!");
    }

    @Override public void releaseTrigger(){}

    @Override
    public void reload(){
        System.out.println("[Reloading] ... (2s)");
        new Timer().schedule(new TimerTask() {
            @Override
            public void run(){
                w.performReload();
                w.backToSelectedMode();
            }
        }, 2000);
    }
}
```

- **Purpose:** Blocks firing while the weapon reloads. Uses a `Timer` to simulate a 2-second reload delay, after which the weapon replenishes its magazine and returns to the previously selected firing mode.
- **Fields:**
  - `-Weapon w`: Reference to the weapon context.
- **Constructor:**
  - `+ReloadingState(Weapon w)`: Stores the weapon reference.
- **Methods:**
  - `+void pressTrigger()`: Prints a blocked-fire message — shooting is not allowed during reload.
  - `+void releaseTrigger()`: No action while reloading.
  - `+void reload()`: Schedules `performReload()` and `backToSelectedMode()` to run after a 2-second delay using a `TimerTask`.

---

## Weapon.java

This file defines the **Weapon** class, acting as the state context that holds the current state and delegates all input to it.

```java
public class Weapon {
    private WeaponState singleShot;
    private WeaponState burst;
    private WeaponState auto;
    private WeaponState reloading;
    private WeaponState state;
    private WeaponState selectedMode;
    private int magSize;
    private int ammoInMag;
    private int reserveAmmo;

    public Weapon(int magSize, int reserveAmmo){ ... }

    public void pressTrigger(){ state.pressTrigger(); }
    public void releaseTrigger(){ state.releaseTrigger(); }
    public void reload(){ state.reload(); }
    // ...
}
```

- **Purpose:** Acts as the central context object — owns all state instances, tracks current ammo, and delegates every input event to the active `WeaponState`.
- **Fields:**
  - `-WeaponState singleShot`: The single-shot state instance.
  - `-WeaponState burst`: The burst state instance.
  - `-WeaponState auto`: The auto state instance.
  - `-WeaponState reloading`: The reloading state instance.
  - `-WeaponState state`: The currently active state.
  - `-WeaponState selectedMode`: The last selected firing mode, used to restore state after reloading.
  - `-int magSize`: The maximum magazine capacity.
  - `-int ammoInMag`: The current number of rounds in the magazine.
  - `-int reserveAmmo`: The number of rounds available in reserve.
- **Constructor:**
  - `+Weapon(int magSize, int reserveAmmo)`: Instantiates all four states, sets the initial state and selected mode to `SingleShotState`.
- **Methods:**
  - `+void pressTrigger()`: Delegates to `state.pressTrigger()`.
  - `+void releaseTrigger()`: Delegates to `state.releaseTrigger()`.
  - `+void reload()`: Delegates to `state.reload()`.
  - `+boolean fireOneBullet()`: Decrements `ammoInMag` and prints ammo status; returns `false` if the magazine is empty.
  - `+void performReload()`: Refills the magazine from reserve ammo up to `magSize`.
  - `+void setState(WeaponState s)`: Sets the active state directly.
  - `+void selectSingle()`: Sets both `state` and `selectedMode` to `singleShot`.
  - `+void selectBurst()`: Sets both `state` and `selectedMode` to `burst`.
  - `+void selectAuto()`: Sets both `state` and `selectedMode` to `auto`.
  - `+void backToSelectedMode()`: Restores `state` to `selectedMode` after reloading completes.
  - `+int getAmmo()`: Returns the current `ammoInMag` value.
  - `+WeaponState getSingleShot()`: Returns the `singleShot` state instance.
  - `+WeaponState getBurst()`: Returns the `burst` state instance.
  - `+WeaponState getAuto()`: Returns the `auto` state instance.
  - `+WeaponState getReloading()`: Returns the `reloading` state instance.

---

## main.java

This file contains the **main** entry point, which demonstrates all four weapon states and simulates a full gameplay session.

```java
public class main {
    public static void main(String[] args) {
        Weapon weapon=new Weapon(5, 12);

        weapon.selectSingle();
        weapon.pressTrigger();
        weapon.pressTrigger();
        weapon.reload();
        sleep(2500);

        weapon.selectBurst();
        weapon.pressTrigger();
        weapon.pressTrigger();
        sleep(2500);

        weapon.selectAuto();
        weapon.pressTrigger();
        weapon.releaseTrigger();
        sleep(2500);

        System.out.println("\n[TEST] Shooting during reload:");
        weapon.reload();
        weapon.pressTrigger();
        sleep(2500);

        weapon.reload();
        sleep(2500);
    }
}
```

- **Purpose:** Exercises each firing mode and edge case — including attempting to fire during a reload — to demonstrate state-driven behavior.
- **Workflow:**
  1. Creates a `Weapon` with a magazine of 5 and 12 rounds in reserve.
  2. Switches to single-shot, fires twice, and manually reloads; waits for the reload timer.
  3. Switches to burst, fires two burst sequences; waits for any triggered reload.
  4. Switches to auto, holds the trigger until ammo is exhausted, then releases; waits for reload.
  5. Tests the blocked-fire behavior by calling `pressTrigger()` while already in `ReloadingState`.
  6. Performs a final manual reload to return to a ready state.

---

## System Architecture

This system demonstrates the **State Pattern**. `Weapon` is the context that holds a reference to the current `WeaponState` and delegates all trigger and reload calls to it. Each concrete state (`SingleShotState`, `BurstState`, `AutoState`, `ReloadingState`) encapsulates its own behavior and is responsible for transitioning the weapon to the next appropriate state when needed.

### Class Relationships

```mermaid
classDiagram
    class WeaponState {
        <<Interface>>
        +void pressTrigger()
        +void releaseTrigger()
        +void reload()
    }

    class SingleShotState {
        -Weapon w
        +SingleShotState(Weapon w)
        +void pressTrigger()
        +void releaseTrigger()
        +void reload()
    }

    class BurstState {
        -Weapon w
        -int Burst
        +BurstState(Weapon w)
        +void pressTrigger()
        +void releaseTrigger()
        +void reload()
    }

    class AutoState {
        -Weapon w
        -boolean holding
        +AutoState(Weapon w)
        +void pressTrigger()
        +void releaseTrigger()
        +void reload()
    }

    class ReloadingState {
        -Weapon w
        +ReloadingState(Weapon w)
        +void pressTrigger()
        +void releaseTrigger()
        +void reload()
    }

    class Weapon {
        -WeaponState singleShot
        -WeaponState burst
        -WeaponState auto
        -WeaponState reloading
        -WeaponState state
        -WeaponState selectedMode
        -int magSize
        -int ammoInMag
        -int reserveAmmo
        +Weapon(int magSize, int reserveAmmo)
        +void pressTrigger()
        +void releaseTrigger()
        +void reload()
        +boolean fireOneBullet()
        +void performReload()
        +void setState(WeaponState s)
        +void selectSingle()
        +void selectBurst()
        +void selectAuto()
        +void backToSelectedMode()
        +int getAmmo()
        +WeaponState getSingleShot()
        +WeaponState getBurst()
        +WeaponState getAuto()
        +WeaponState getReloading()
    }

    class main {
        +void main(String[] args)
        -void sleep(long ms)
    }

    WeaponState <|.. SingleShotState
    WeaponState <|.. BurstState
    WeaponState <|.. AutoState
    WeaponState <|.. ReloadingState
    Weapon --> WeaponState
    SingleShotState --> Weapon
    BurstState --> Weapon
    AutoState --> Weapon
    ReloadingState --> Weapon
    main ..> Weapon
```

- **WeaponState** is the interface all states implement, defining the three input methods.
- **SingleShotState**, **BurstState**, **AutoState**, and **ReloadingState** are the four concrete states, each encapsulating distinct behavior.
- **Weapon** is the context — it owns all state instances and holds the active `state` reference, delegating every call to it.
- Each concrete state holds a back-reference to `Weapon` so it can call `setState()`, `fireOneBullet()`, and other context methods to drive transitions.
- **main** creates the weapon and exercises all states and transitions.

---

## Data Flow

When the game runs, the following process occurs as player inputs are routed through the active state, which fires, transitions, or blocks accordingly.

```mermaid
flowchart TD
    Start[main creates Weapon with ammo and reserve]
    SelectMode[main calls selectSingle / selectBurst / selectAuto]
    SetState[Weapon sets state and selectedMode]
    PlayerInput[main calls pressTrigger / releaseTrigger / reload]
    Delegate[Weapon delegates call to current WeaponState]

    SingleFire[SingleShotState fires one bullet]
    BurstFire[BurstState fires up to 3 bullets]
    AutoFire[AutoState fires in loop while holding and ammo > 0]
    Blocked[ReloadingState blocks firing with message]

    CheckAmmo[State checks if magazine is empty]
    TransitionReload[State calls setState to ReloadingState]
    TimerReload[ReloadingState schedules 2s reload via Timer]
    PerformReload[Weapon.performReload refills magazine from reserve]
    RestoreMode[Weapon.backToSelectedMode restores prior firing mode]

    Start --> SelectMode
    SelectMode --> SetState
    SetState --> PlayerInput
    PlayerInput --> Delegate
    Delegate --> SingleFire
    Delegate --> BurstFire
    Delegate --> AutoFire
    Delegate --> Blocked
    SingleFire --> CheckAmmo
    BurstFire --> CheckAmmo
    AutoFire --> CheckAmmo
    CheckAmmo --> TransitionReload
    TransitionReload --> TimerReload
    TimerReload --> PerformReload
    PerformReload --> RestoreMode
    RestoreMode --> PlayerInput
```

- Every player input flows from `main` → `Weapon` → the active `WeaponState`.
- Each firing state checks ammo after its shot sequence and self-transitions to `ReloadingState` when needed.
- `ReloadingState` uses a `Timer` to simulate real reload time before refilling the magazine and restoring the previous mode.
- After reloading completes, the weapon returns to whichever firing mode was last selected.

---

## Key Classes Reference

| Class               | Location               | Responsibility                                                                                   |
|---------------------|------------------------|---------------------------------------------------------------------------------------------------|
| `WeaponState`       | WeaponState.java       | Interface defining the contract for all weapon states.                                           |
| `SingleShotState`   | SingleShotState.java   | Fires one bullet per trigger press; transitions to reload when empty.                            |
| `BurstState`        | BurstState.java        | Fires a fixed burst of 3 bullets per trigger press; transitions to reload when empty.            |
| `AutoState`         | AutoState.java         | Fires continuously while the trigger is held; stops on release or transitions to reload.         |
| `ReloadingState`    | ReloadingState.java    | Blocks firing and simulates a 2-second reload timer before restoring the prior firing mode.      |
| `Weapon`            | Weapon.java            | Context class owning all states, tracking ammo, and delegating inputs to the active state.       |
| `main`              | main.java              | Entry point demonstrating all firing modes, state transitions, and edge cases.                   |

---

## Summary

- This codebase applies the **State** design pattern, replacing complex conditional firing logic with four self-contained state classes that each handle `pressTrigger()`, `releaseTrigger()`, and `reload()` in their own way.
- `Weapon` acts as the context — it never checks what mode it is in directly; it simply delegates to whichever `WeaponState` is currently active.
- Each concrete state is responsible for its own transitions: firing states switch to `ReloadingState` when empty, and `ReloadingState` restores the weapon to `selectedMode` after the reload timer completes.
- The `selectedMode` field on `Weapon` is a key design detail — it remembers which firing mode was active before reloading so the weapon can seamlessly return to it.
- Adding a new firing mode (e.g., a sniper charge-up state) requires only a new class implementing `WeaponState`, with no changes needed to `Weapon`'s core logic.