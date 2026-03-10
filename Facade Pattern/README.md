# Game Startup Facade Pattern

This documentation describes a Java codebase that models the startup and shutdown of a game engine using the **Facade** design pattern. The system simplifies the complex initialization and teardown of multiple subsystems — graphics, sound, physics, and AI — behind a single unified interface (`GameStartupFacade`). This enables the client code to start or stop the entire game with a single method call, without needing to know about the individual subsystems.

---

## AIEngine.java

This file defines the **AIEngine** class, which manages AI opponent initialization and shutdown.

```java
public class AIEngine {
    public void initAI(){
        System.out.println("Initializing AI opponents...");
    }

    public void disableAI(){
        System.out.println("Disabling AI and saving AI state...");
    }
}
```

- **Purpose:** Handles the lifecycle of the AI subsystem within the game engine.
- **Methods:**
  - `initAI()`: Initializes AI opponents at game startup.
  - `disableAI()`: Disables the AI system and saves its state at shutdown.

---

## GraphicsEngin.java

This file defines the **GraphicsEngin** class, which manages loading and releasing graphical resources.

```java
public class GraphicsEngin {
    public void loadGraphics(){
        System.out.println("Loading high-resolution graphics...");
    }

    public void releaseGraphics(){
        System.out.println("Releasing graphics resources...");
    }
}
```

- **Purpose:** Handles the lifecycle of the graphics subsystem within the game engine.
- **Methods:**
  - `loadGraphics()`: Loads high-resolution graphics at game startup.
  - `releaseGraphics()`: Frees graphics resources at game shutdown.

---

## SoundEngine.java

This file defines the **SoundEngine** class, which manages sound effects and background music.

```java
public class SoundEngine {
    public void loadSounds(){
        System.out.println("Loading sound effects and background music...");
    }

    public void muteSounds(){
        System.out.println("Muting sounds and stopping music...");
    }
}
```

- **Purpose:** Handles the lifecycle of the sound subsystem within the game engine.
- **Methods:**
  - `loadSounds()`: Loads sound effects and background music at game startup.
  - `muteSounds()`: Mutes all audio and stops music at game shutdown.

---

## PhysicsEngine.java

This file defines the **PhysicsEngine** class, which manages the physics simulation.

```java
public class PhysicsEngine {
    public void initPhysics(){
        System.out.println("Initializing physics simulation...");
    }

    public void stopPhysics(){
        System.out.println("Stopping physics simulation...");
    }
}
```

- **Purpose:** Handles the lifecycle of the physics subsystem within the game engine.
- **Methods:**
  - `initPhysics()`: Starts the physics simulation at game startup.
  - `stopPhysics()`: Halts the physics simulation at game shutdown.

---

## GameStartupFacade.java

This file implements the **GameStartupFacade** class, which unifies all subsystem interactions behind a simple interface.

```java
public class GameStartupFacade {
    private GraphicsEngin graphics;
    private SoundEngine sound;
    private PhysicsEngine physics;
    private AIEngine ai;

    public GameStartupFacade(){
        graphics=new GraphicsEngin();
        sound=new SoundEngine();
        physics=new PhysicsEngine();
        ai=new AIEngine();
    }

    public void startGame(){
        System.out.println("=== Starting Game ===");
        graphics.loadGraphics();
        sound.loadSounds();
        physics.initPhysics();
        ai.initAI();
        System.out.println("Game started successfully");
    }

    public void shutdownGame(){
        System.out.println("=== Shutting Down Game ===");
        graphics.releaseGraphics();
        sound.muteSounds();
        physics.stopPhysics();
        ai.disableAI();
        System.out.println("Game shutdown complete!");
    }
}
```

- **Purpose:** Acts as the single point of contact for the client to manage the entire game engine lifecycle.
- **Fields:**
  - `private GraphicsEngin graphics`: The graphics subsystem instance.
  - `private SoundEngine sound`: The sound subsystem instance.
  - `private PhysicsEngine physics`: The physics subsystem instance.
  - `private AIEngine ai`: The AI subsystem instance.
- **Constructor:**
  - `GameStartupFacade()`: Instantiates all four subsystems internally.
- **Methods:**
  - `startGame()`: Sequentially initializes all subsystems in the correct order.
  - `shutdownGame()`: Sequentially tears down all subsystems in the correct order.

---

## Main.java

This file contains the **Main** entry point, which demonstrates the facade in action.

```java
public class Main {
    public static void main(String[] args) {
        GameStartupFacade gameFacade=new GameStartupFacade();
        gameFacade.startGame();
        System.out.println();
        gameFacade.shutdownGame();
    }
}
```

- **Purpose:** Shows how the entire game engine can be started and stopped through a single facade object.
- **Workflow:**
  1. Creates a `GameStartupFacade`, which internally instantiates all subsystems.
  2. Calls `startGame()` to initialize the full engine.
  3. Calls `shutdownGame()` to cleanly tear down the full engine.

---

## System Architecture

This system demonstrates the **Facade Pattern**. The `GameStartupFacade` hides the complexity of coordinating four independent subsystems (`GraphicsEngin`, `SoundEngine`, `PhysicsEngine`, `AIEngine`) behind two simple methods. The client (`Main`) only interacts with the facade and has no direct knowledge of the subsystems.

### Class Relationships

```mermaid
classDiagram
    class GameStartupFacade {
        -GraphicsEngin graphics
        -SoundEngine sound
        -PhysicsEngine physics
        -AIEngine ai
        +startGame()
        +shutdownGame()
    }

    class GraphicsEngin {
        +loadGraphics()
        +releaseGraphics()
    }

    class SoundEngine {
        +loadSounds()
        +muteSounds()
    }

    class PhysicsEngine {
        +initPhysics()
        +stopPhysics()
    }

    class AIEngine {
        +initAI()
        +disableAI()
    }

    class Main {
        +main(String[] args)
    }

    GameStartupFacade --> GraphicsEngin
    GameStartupFacade --> SoundEngine
    GameStartupFacade --> PhysicsEngine
    GameStartupFacade --> AIEngine
    Main ..> GameStartupFacade
```

- **GameStartupFacade** is the central facade that coordinates all subsystems.
- **GraphicsEngin**, **SoundEngine**, **PhysicsEngine**, and **AIEngine** are the individual subsystems with their own lifecycle methods.
- **Main** interacts only with the facade, remaining completely decoupled from the subsystems.

---

## Data Flow

When the game runs, the following process occurs as the facade delegates calls to each subsystem in sequence.

```mermaid
flowchart TD
    Start[Main creates GameStartupFacade]
    CallStart[Call startGame on Facade]
    LoadGraphics[Facade calls loadGraphics on GraphicsEngin]
    LoadSounds[Facade calls loadSounds on SoundEngine]
    InitPhysics[Facade calls initPhysics on PhysicsEngine]
    InitAI[Facade calls initAI on AIEngine]
    GameRunning[Game started successfully]

    CallShutdown[Call shutdownGame on Facade]
    ReleaseGraphics[Facade calls releaseGraphics on GraphicsEngin]
    MuteSounds[Facade calls muteSounds on SoundEngine]
    StopPhysics[Facade calls stopPhysics on PhysicsEngine]
    DisableAI[Facade calls disableAI on AIEngine]
    GameStopped[Game shutdown complete]

    Start --> CallStart
    CallStart --> LoadGraphics
    LoadGraphics --> LoadSounds
    LoadSounds --> InitPhysics
    InitPhysics --> InitAI
    InitAI --> GameRunning

    GameRunning --> CallShutdown
    CallShutdown --> ReleaseGraphics
    ReleaseGraphics --> MuteSounds
    MuteSounds --> StopPhysics
    StopPhysics --> DisableAI
    DisableAI --> GameStopped
```

- The client creates the facade, which internally builds all subsystems.
- `startGame()` triggers a sequential chain of initialization calls across all four subsystems.
- `shutdownGame()` triggers a sequential chain of teardown calls in the same order.

---

## Key Classes Reference

| Class                  | Location                   | Responsibility                                                                 |
|------------------------|---------------------------|--------------------------------------------------------------------------------|
| `GameStartupFacade`    | GameStartupFacade.java     | Facade that unifies startup and shutdown of all game subsystems.               |
| `GraphicsEngin`        | GraphicsEngin.java         | Manages loading and releasing of graphical resources.                          |
| `SoundEngine`          | SoundEngine.java           | Manages loading and muting of sounds and music.                                |
| `PhysicsEngine`        | PhysicsEngine.java         | Manages initialization and stopping of the physics simulation.                 |
| `AIEngine`             | AIEngine.java              | Manages initialization and disabling of AI opponents.                          |
| `Main`                 | Main.java                  | Entry point demonstrating use of the facade to start and stop the game.        |

---

## Summary

- This codebase applies the **Facade** design pattern, hiding the complexity of four subsystems behind a single unified interface (`GameStartupFacade`).
- The `GameStartupFacade` coordinates `GraphicsEngin`, `SoundEngine`, `PhysicsEngine`, and `AIEngine` through two simple methods: `startGame()` and `shutdownGame()`.
- The client (`Main`) remains completely decoupled from all subsystems, interacting only with the facade.
- This approach simplifies client code, reduces coupling, and makes it easy to change or extend individual subsystems without affecting the rest of the system.