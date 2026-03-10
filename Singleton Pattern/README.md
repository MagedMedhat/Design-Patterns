# Game Settings — Singleton Pattern

This documentation describes a Java codebase that models a centralized game configuration system using the **Singleton** design pattern. The `GameSetting` class ensures that only one instance of the game configuration exists throughout the application. Any part of the code that calls `getInstance()` receives the same shared object, guaranteeing that settings like difficulty, resolution, and language are always consistent and never duplicated.

---

## GameSetting.java

This file defines the **GameSetting** class, the singleton that holds all game configuration state.

```java
public class GameSetting {
    private static GameSetting instance;
    private String difficulty;
    private String resolution;
    private String language;

    private GameSetting(){
        this.difficulty = "Easy";
        this.resolution = "1920x1080";
        this.language = "English";
    }

    public static GameSetting getInstance(){
        if(instance == null){
            instance = new GameSetting();
        }
        return instance;
    }

    public String getDifficulty(){ return difficulty; }
    public void setDifficulty(String difficulty){ this.difficulty = difficulty; }
    public String getResolution(){ return resolution; }
    public void setResolution(String resolution){ this.resolution = resolution; }
    public String getLanguage(){ return language; }
    public void setLanguage(String language){ this.language = language; }

    public void printSettings(){
        System.out.println("Game Settings:");
        System.out.println("Difficulty: " + difficulty);
        System.out.println("Resolution: " + resolution);
        System.out.println("Language: " + language);
    }
}
```

- **Purpose:** Stores and manages all game configuration in a single shared instance, enforcing the Singleton constraint through a private constructor and a static access point.
- **Fields:**
  - `-static GameSetting instance`: The single static instance — `null` until first requested.
  - `-String difficulty`: The current difficulty setting, defaults to `"Easy"`.
  - `-String resolution`: The current resolution setting, defaults to `"1920x1080"`.
  - `-String language`: The current language setting, defaults to `"English"`.
- **Constructor:**
  - `-GameSetting()`: Private — prevents external instantiation. Sets all fields to their default values.
- **Methods:**
  - `+static GameSetting getInstance()`: Returns the single instance, creating it on the first call (lazy initialization).
  - `+String getDifficulty()` / `+void setDifficulty(String difficulty)`: Getter and setter for difficulty.
  - `+String getResolution()` / `+void setResolution(String resolution)`: Getter and setter for resolution.
  - `+String getLanguage()` / `+void setLanguage(String language)`: Getter and setter for language.
  - `+void printSettings()`: Prints all current configuration values to the console.

---

## Main.java

This file contains the **Main** entry point, which demonstrates the singleton in action by updating settings and confirming they persist across multiple references.

```java
public class Main {
    public static void main(String[] args) {
        GameSetting setting = GameSetting.getInstance();
        setting.printSettings();

        setting.setDifficulty("Hard");
        setting.setResolution("1280x720");
        setting.setLanguage("Arabic");

        System.out.println("\nUpdated Settings:");
        setting.printSettings();

        GameSetting anotherRef = GameSetting.getInstance();
        System.out.println("\nChecking from another reference:");
        anotherRef.printSettings();
    }
}
```

- **Purpose:** Demonstrates that any number of `getInstance()` calls all return the same object — changes made through one reference are immediately visible through any other.
- **Workflow:**
  1. Calls `getInstance()` and prints the default settings.
  2. Updates difficulty, resolution, and language via setters.
  3. Prints the updated settings to confirm the changes.
  4. Calls `getInstance()` again into a second variable and prints — shows identical state, confirming it is the same object.

---

## System Architecture

This system demonstrates the **Singleton Pattern**. The `GameSetting` class controls its own instantiation by making the constructor private and exposing a single static `getInstance()` method. The instance is created lazily on the first call and reused for every subsequent call, guaranteeing exactly one object across the entire application lifetime.

### Class Relationships

```mermaid
classDiagram
    class GameSetting {
        -static GameSetting instance
        -String difficulty
        -String resolution
        -String language
        -GameSetting()
        +static GameSetting getInstance()
        +String getDifficulty()
        +void setDifficulty(String difficulty)
        +String getResolution()
        +void setResolution(String resolution)
        +String getLanguage()
        +void setLanguage(String language)
        +void printSettings()
    }

    class Main {
        +void main(String[] args)
    }

    Main ..> GameSetting
```

- **GameSetting** is the singleton — its private constructor and static `instance` field are the key structural elements.
- The `-` on the constructor signals it is private and cannot be called from outside the class.
- **Main** depends on `GameSetting` only through `getInstance()`, never through `new`.

---

## Data Flow

When the application runs, the following process occurs as the singleton is accessed and mutated through multiple references.

```mermaid
flowchart TD
    Start[Main calls GameSetting.getInstance]
    CheckNull{instance == null?}
    CreateInstance[Create new GameSetting with default values]
    ReturnInstance[Return existing instance]
    PrintDefaults[Main prints default settings]
    UpdateSettings[Main calls setDifficulty setResolution setLanguage]
    PrintUpdated[Main prints updated settings]
    SecondCall[Main calls getInstance again into anotherRef]
    CheckNull2{instance == null?}
    ReturnSame[Return same existing instance]
    PrintConfirm[anotherRef prints — shows same updated state]

    Start --> CheckNull
    CheckNull -- Yes --> CreateInstance
    CheckNull -- No --> ReturnInstance
    CreateInstance --> PrintDefaults
    ReturnInstance --> PrintDefaults
    PrintDefaults --> UpdateSettings
    UpdateSettings --> PrintUpdated
    PrintUpdated --> SecondCall
    SecondCall --> CheckNull2
    CheckNull2 -- No --> ReturnSame
    ReturnSame --> PrintConfirm
```

- The first `getInstance()` call finds `instance == null` and creates the object.
- All subsequent `getInstance()` calls find the instance already populated and return it directly.
- Changes made through any reference are reflected in all other references because they all point to the same object.

---

## Key Classes Reference

| Class          | Location          | Responsibility                                                                  |
|----------------|-------------------|---------------------------------------------------------------------------------|
| `GameSetting`  | GameSetting.java  | Singleton holding all game configuration — difficulty, resolution, and language.|
| `Main`         | Main.java         | Entry point demonstrating singleton access, mutation, and multi-reference confirmation. |

---

## Summary

- This codebase applies the **Singleton** design pattern, ensuring `GameSetting` is instantiated exactly once no matter how many times `getInstance()` is called.
- The constructor is `private`, making it impossible to create additional instances from outside the class.
- Lazy initialization means the instance is only created when first requested, not at class load time.
- Any reference obtained via `getInstance()` always points to the same object — changes through one reference are immediately visible through all others.