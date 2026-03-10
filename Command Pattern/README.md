# Game Controller Command Pattern

This documentation covers a Java codebase that models a simple game input system using the **Command** design pattern. The system allows various commands to wrap player actions and be assigned to controller buttons dynamically. Multiple commands can coexist and be bound to different buttons at runtime.

---

## Command.java

This file defines the **Command** interface that all concrete commands implement.

```java
public interface Command {
    void execute();
}
```

- **Purpose:** Provides a common interface for all input commands.
- **Methods:**
  - `+void execute()`: Executes the encapsulated action.

---

## AttackCommand.java

This file defines the **AttackCommand** concrete command.

```java
public class AttackCommand implements Command {
    Player player;

    public AttackCommand(Player player){
        this.player = player;
    }

    public void execute(){
        player.attack();
    }
}
```

- **Purpose:** Represents a command that triggers the player's attack action.
- **Fields:**
  - `-Player player`: The player instance that will perform the attack.
- **Constructor:**
  - `+AttackCommand(Player player)`: Stores the player that will receive the attack request.
- **Methods:**
  - `+void execute()`: Calls `player.attack()` on the stored player.

---

## DodgeCommand.java

This file defines the **DodgeCommand** concrete command.

```java
public class DodgeCommand implements Command {
    Player player;

    public DodgeCommand(Player player){
        this.player = player;
    }

    public void execute(){
        player.dodge();
    }
}
```

- **Purpose:** Represents a command that triggers the player's dodge action.
- **Fields:**
  - `-Player player`: The player instance that will perform the dodge.
- **Constructor:**
  - `+DodgeCommand(Player player)`: Stores the player that will receive the dodge request.
- **Methods:**
  - `+void execute()`: Calls `player.dodge()` on the stored player.

---

## JumpCommand.java

This file defines the **JumpCommand** concrete command.

```java
public class JumpCommand implements Command {
    Player player;

    public JumpCommand(Player player){
        this.player = player;
    }

    public void execute(){
        player.jump();
    }
}
```

- **Purpose:** Represents a command that triggers the player's jump action.
- **Fields:**
  - `-Player player`: The player instance that will perform the jump.
- **Constructor:**
  - `+JumpCommand(Player player)`: Stores the player that will receive the jump request.
- **Methods:**
  - `+void execute()`: Calls `player.jump()` on the stored player.

---

## NoCommand.java

This file defines the **NoCommand** concrete command.

```java
public class NoCommand implements Command {
    public void execute(){
        System.out.println("No action assigned to this button.");
    }
}
```

- **Purpose:** Acts as a null object when a button has no specific command assigned.
- **Methods:**
  - `+void execute()`: Prints `"No action assigned to this button."` to the console.

---

## Player.java

This file defines the **Player** domain class.

```java
public class Player {
    private String name;

    public Player(String name){
        this.name = name;
    }

    public void jump(){
        System.out.println(name + " jumps high!");
    }

    public void attack(){
        System.out.println(name + " attacks the enemy!");
    }

    public void dodge(){
        System.out.println(name + " dodges quickly!");
    }
}
```

- **Purpose:** Represents a game character that can perform actions.
- **Fields:**
  - `-String name`: The player's name used in console messages.
- **Constructor:**
  - `+Player(String name)`: Initializes the player with a specific name.
- **Methods:**
  - `+void jump()`: Prints a message indicating the named player jumps high.
  - `+void attack()`: Prints a message indicating the named player attacks the enemy.
  - `+void dodge()`: Prints a message indicating the named player dodges quickly.

---

## GameController.java

This file defines the **GameController** that holds and triggers commands.

```java
public class GameController {
    Command[] buttonCommands;

    public GameController(){
        buttonCommands = new Command[4];
        Command noCommand = new NoCommand();
        for(int i = 0; i < buttonCommands.length; i++){
            buttonCommands[i] = noCommand;
        }
    }

    public void setCommand(int button, Command command){
        buttonCommands[button] = command;
    }

    public void pressButton(int button){
        System.out.println("Button " + button + ": ");
        buttonCommands[button].execute();
    }
}
```

- **Purpose:** Represents an input controller that maps buttons to commands.
- **Fields:**
  - `-Command[] buttonCommands`: Array of four command slots, one per button.
- **Constructor:**
  - `+GameController()`: Initializes all button slots with a shared `NoCommand` instance.
- **Methods:**
  - `+void setCommand(int button, Command command)`: Assigns a specific command to a button index.
  - `+void pressButton(int button)`: Prints the button index and calls `execute()` on the configured command.

---

## Main.java

This file defines the **Main** entry point, which demonstrates command assignment and invocation.

```java
public class Main {
    public static void main(String[] args) {
        GameController controller = new GameController();
        Player hero = new Player("Knight");

        Command jump = new JumpCommand(hero);
        Command attack = new AttackCommand(hero);
        Command dodge = new DodgeCommand(hero);

        controller.setCommand(0, jump);
        controller.setCommand(1, attack);
        controller.setCommand(2, dodge);

        controller.pressButton(0);
        controller.pressButton(1);
        controller.pressButton(2);
        controller.pressButton(3);
    }
}
```

- **Purpose:** Shows how to create a player, bind commands to controller buttons, and trigger them.
- **Workflow:**
  1. Creates a `GameController` and a `Player` named `"Knight"`.
  2. Wraps the player's `jump`, `attack`, and `dodge` actions in `JumpCommand`, `AttackCommand`, and `DodgeCommand`.
  3. Binds these commands to buttons `0`, `1`, and `2`.
  4. Presses buttons `0` to `3`, demonstrating both assigned actions and the `NoCommand` default.

---

## System Architecture

This system implements the **Command Pattern**. There is a clear separation between the invoker (`GameController`), the commands (`JumpCommand`, `AttackCommand`, `DodgeCommand`, `NoCommand`), and the receiver (`Player`). Each command delegates to the player while preserving the common `Command` interface.

### Class Relationships

```mermaid
classDiagram
    class Command {
        <<Interface>>
        +void execute()
    }

    class AttackCommand {
        -Player player
        +AttackCommand(Player player)
        +void execute()
    }

    class DodgeCommand {
        -Player player
        +DodgeCommand(Player player)
        +void execute()
    }

    class JumpCommand {
        -Player player
        +JumpCommand(Player player)
        +void execute()
    }

    class NoCommand {
        +void execute()
    }

    class Player {
        -String name
        +Player(String name)
        +void jump()
        +void attack()
        +void dodge()
    }

    class GameController {
        -Command[] buttonCommands
        +GameController()
        +void setCommand(int button, Command command)
        +void pressButton(int button)
    }

    class Main {
        +void main(String[] args)
    }

    Command <|.. AttackCommand
    Command <|.. DodgeCommand
    Command <|.. JumpCommand
    Command <|.. NoCommand
    GameController --> Command
    AttackCommand --> Player
    DodgeCommand --> Player
    JumpCommand --> Player
    Main ..> GameController
    Main ..> Player
    Main ..> Command
```

- **Command** is the interface for all concrete command classes — `<|..` (realization) arrows are used since it is an interface, not a class.
- **GameController** holds an array of `Command` references and invokes them on button presses.
- Each concrete command holds a reference to `Player` and uses it to perform the real action.

---

## Data Flow

When the game binds and executes commands, the following process occurs at runtime when buttons are pressed.

```mermaid
flowchart TD
    CreateController[Create GameController - all slots default to NoCommand]
    CreatePlayer[Create Player Knight]
    CreateCommands[Create JumpCommand AttackCommand DodgeCommand]
    BindButtons[Bind commands to buttons 0 1 2]
    PressButton[Main calls pressButton on GameController]
    Lookup[GameController looks up Command at button index]
    Execute[GameController calls execute on Command]
    PerformAction[Command calls jump attack or dodge on Player]

    CreateController --> CreatePlayer
    CreatePlayer --> CreateCommands
    CreateCommands --> BindButtons
    BindButtons --> PressButton
    PressButton --> Lookup
    Lookup --> Execute
    Execute --> PerformAction
```

- The `Main` class creates the `GameController` and `Player`, then instantiates concrete commands.
- Each command is bound to a specific button index on the controller.
- When a button is pressed, the controller looks up and executes the mapped command, which then calls the corresponding method on the player.
- Button `3` has no binding, so `NoCommand.execute()` prints the default message.

---

## Key Classes Reference

| Class            | Location             | Responsibility                                                                  |
|------------------|----------------------|---------------------------------------------------------------------------------|
| `Command`        | Command.java         | Interface defining the contract for all input commands.                         |
| `AttackCommand`  | AttackCommand.java   | Concrete command that triggers `player.attack()`.                               |
| `DodgeCommand`   | DodgeCommand.java    | Concrete command that triggers `player.dodge()`.                                |
| `JumpCommand`    | JumpCommand.java     | Concrete command that triggers `player.jump()`.                                 |
| `NoCommand`      | NoCommand.java       | Null object command used as a safe default for unbound buttons.                 |
| `Player`         | Player.java          | Receiver — performs the actual jump, attack, and dodge actions.                 |
| `GameController` | GameController.java  | Invoker — stores button-to-command mappings and triggers execution.             |
| `Main`           | Main.java            | Entry point demonstrating command binding and invocation.                       |

---

## Summary

- This codebase is a direct implementation of the **Command** pattern applied to game input handling.
- **Concrete commands** (`JumpCommand`, `AttackCommand`, `DodgeCommand`, `NoCommand`) encapsulate actions and share the `Command` interface.
- **GameController** acts as the invoker, holding button-to-command mappings and triggering execution.
- **Player** is the receiver that performs `jump`, `attack`, and `dodge` actions when commands are executed.