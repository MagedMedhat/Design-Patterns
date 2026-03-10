# Twitch Stream — Observer Pattern

This documentation covers a Java codebase that models a Twitch streaming scenario using the **Observer** design pattern. The system allows multiple viewer types to observe and independently react to changes in a `TwitchStreamer`'s state — current game, stream title, and viewer count — without the streamer knowing anything about the specific views that are watching it.

---

## Subject.java

This file defines the **Subject** interface, the contract for any observable entity in the system.

```java
public interface Subject {
    void registerObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers();
}
```

- **Purpose:** Allows observers to subscribe and unsubscribe from state change notifications.
- **Methods:**
  - `+void registerObserver(Observer o)`: Adds an observer to the notification list.
  - `+void removeObserver(Observer o)`: Removes an observer from the notification list.
  - `+void notifyObservers()`: Pushes an update notification to all registered observers.

---

## Observer.java

This file defines the **Observer** interface, the contract for any class that wants to receive updates from a subject.

```java
public interface Observer {
    void update();
}
```

- **Purpose:** Marks any class that wishes to be notified when the subject's state changes.
- **Methods:**
  - `+void update()`: Called by the subject whenever its state changes.

---

## DisplayElement.java

This file defines the **DisplayElement** interface, separating display logic from update logic.

```java
public interface DisplayElement {
    void display();
}
```

- **Purpose:** Ensures any observer that displays information exposes a consistent display method.
- **Methods:**
  - `+void display()`: Renders the observer's current state to the console.

---

## TwitchStreamer.java

This file defines the **TwitchStreamer** class, the concrete subject that maintains stream state and notifies all registered observers when it changes.

```java
public class TwitchStreamer implements Subject {
    private List<Observer> observers;
    private String game;
    private String title;
    private int viewerCount;

    public TwitchStreamer(){
        observers = new ArrayList<>();
    }

    public void registerObserver(Observer o){ observers.add(o); }
    public void removeObserver(Observer o){ observers.remove(o); }

    public void notifyObservers(){
        for(Observer o : observers){ o.update(); }
    }

    public void setStreamData(String game, String title, int viewerCount){
        this.game = game;
        this.title = title;
        this.viewerCount = viewerCount;
        notifyObservers();
    }

    public String getGame(){ return game; }
    public String getTitle(){ return title; }
    public int getViewerCount(){ return viewerCount; }
}
```

- **Purpose:** Maintains the current stream state and notifies all registered observers every time `setStreamData()` is called.
- **Fields:**
  - `-List<Observer> observers`: The list of all registered observers.
  - `-String game`: The game currently being streamed.
  - `-String title`: The current stream title.
  - `-int viewerCount`: The current number of viewers.
- **Constructor:**
  - `+TwitchStreamer()`: Initializes the empty observer list.
- **Methods:**
  - `+void registerObserver(Observer o)`: Appends an observer to the list.
  - `+void removeObserver(Observer o)`: Removes an observer from the list.
  - `+void notifyObservers()`: Iterates over all observers and calls `update()` on each.
  - `+void setStreamData(String game, String title, int viewerCount)`: Updates all three state fields and immediately calls `notifyObservers()`.
  - `+String getGame()`: Returns the current game name.
  - `+String getTitle()`: Returns the current stream title.
  - `+int getViewerCount()`: Returns the current viewer count.

---

## GameViewer.java

This file defines the **GameViewer** class, an observer that tracks and displays the currently streamed game.

```java
public class GameViewer implements Observer, DisplayElement {
    private TwitchStreamer streamer;
    private String gameName;

    public GameViewer(TwitchStreamer streamer){
        this.streamer = streamer;
        streamer.registerObserver(this);
    }

    @Override
    public void update(){
        this.gameName = streamer.getGame();
        display();
    }

    public void display(){
        System.out.println("[GameViewer] Streamer is now playing: " + gameName);
    }
}
```

- **Purpose:** Pulls the current game name from the streamer on every update and displays it.
- **Fields:**
  - `-TwitchStreamer streamer`: The streamer this observer pulls data from.
  - `-String gameName`: The last received game name.
- **Constructor:**
  - `+GameViewer(TwitchStreamer streamer)`: Stores the streamer reference and self-registers as an observer.
- **Methods:**
  - `+void update()`: Fetches `streamer.getGame()` and calls `display()`.
  - `+void display()`: Prints the current game name.

---

## TitleViewer.java

This file defines the **TitleViewer** class, an observer that tracks and displays the current stream title.

```java
public class TitleViewer implements Observer, DisplayElement {
    private TwitchStreamer streamer;
    private String latestTitle;

    public TitleViewer(TwitchStreamer streamer){
        this.streamer = streamer;
        streamer.registerObserver(this);
    }

    @Override
    public void update(){
        this.latestTitle = streamer.getTitle();
        display();
    }

    public void display(){
        System.out.println("[TitleViewer] Stream title: \"" + latestTitle + "\"");
    }
}
```

- **Purpose:** Pulls the current stream title from the streamer on every update and displays it.
- **Fields:**
  - `-TwitchStreamer streamer`: The streamer this observer pulls data from.
  - `-String latestTitle`: The last received stream title.
- **Constructor:**
  - `+TitleViewer(TwitchStreamer streamer)`: Stores the streamer reference and self-registers as an observer.
- **Methods:**
  - `+void update()`: Fetches `streamer.getTitle()` and calls `display()`.
  - `+void display()`: Prints the current stream title in quotes.

---

## ViewerCountViewer.java

This file defines the **ViewerCountViewer** class, an observer that tracks and displays the current viewer count.

```java
public class ViewerCountViewer implements Observer, DisplayElement {
    private TwitchStreamer streamer;
    private int latestCount;

    public ViewerCountViewer(TwitchStreamer streamer){
        this.streamer = streamer;
        streamer.registerObserver(this);
    }

    @Override
    public void update(){
        this.latestCount = streamer.getViewerCount();
        display();
    }

    public void display(){
        System.out.println("[ViewerCountViewer] Current viewers: " + latestCount);
    }
}
```

- **Purpose:** Pulls the current viewer count from the streamer on every update and displays it.
- **Fields:**
  - `-TwitchStreamer streamer`: The streamer this observer pulls data from.
  - `-int latestCount`: The last received viewer count.
- **Constructor:**
  - `+ViewerCountViewer(TwitchStreamer streamer)`: Stores the streamer reference and self-registers as an observer.
- **Methods:**
  - `+void update()`: Fetches `streamer.getViewerCount()` and calls `display()`.
  - `+void display()`: Prints the current viewer count.

---

## TwitchApp.java

This file contains the **TwitchApp** entry point, which demonstrates the observer pattern by simulating a live stream going through three state changes.

```java
public class TwitchApp {
    public static void main(String[] args) {
        TwitchStreamer streamer = new TwitchStreamer();
        GameViewer gameFan = new GameViewer(streamer);
        ViewerCountViewer viewerTracker = new ViewerCountViewer(streamer);
        TitleViewer titleFan = new TitleViewer(streamer);

        System.out.println("=== Stream goes live ===");
        streamer.setStreamData("Elden Ring", "Let's beat this boss!", 1200);

        System.out.println("\n=== Stream updated ===");
        streamer.setStreamData("Hades", "Speedrun practice!", 1800);

        System.out.println("\n=== Stream updated ===");
        streamer.setStreamData("Doom", "Surviving Ultra Nightmare difficulty", 2000);
    }
}
```

- **Purpose:** Shows how all three observers automatically update and display their information whenever the streamer changes state — with zero direct coupling between the streamer and the viewers.
- **Workflow:**
  1. Creates a `TwitchStreamer` and three viewer observers — each self-registers on construction.
  2. Calls `setStreamData()` three times, simulating game changes, title updates, and viewer count growth.
  3. Each `setStreamData()` call triggers `notifyObservers()`, causing all three viewers to pull the new state and display it.

---

## System Architecture

This system demonstrates the **Observer Pattern**. `TwitchStreamer` is the subject — it maintains state and manages the observer list. `GameViewer`, `TitleViewer`, and `ViewerCountViewer` are concrete observers — each reacts to `update()` by pulling only the data it cares about from the streamer. All three also implement `DisplayElement` to separate display logic from update logic.

### Class Relationships

```mermaid
classDiagram
    class Subject {
        <<Interface>>
        +void registerObserver(Observer o)
        +void removeObserver(Observer o)
        +void notifyObservers()
    }

    class Observer {
        <<Interface>>
        +void update()
    }

    class DisplayElement {
        <<Interface>>
        +void display()
    }

    class TwitchStreamer {
        -List~Observer~ observers
        -String game
        -String title
        -int viewerCount
        +TwitchStreamer()
        +void registerObserver(Observer o)
        +void removeObserver(Observer o)
        +void notifyObservers()
        +void setStreamData(String game, String title, int viewerCount)
        +String getGame()
        +String getTitle()
        +int getViewerCount()
    }

    class GameViewer {
        -TwitchStreamer streamer
        -String gameName
        +GameViewer(TwitchStreamer streamer)
        +void update()
        +void display()
    }

    class TitleViewer {
        -TwitchStreamer streamer
        -String latestTitle
        +TitleViewer(TwitchStreamer streamer)
        +void update()
        +void display()
    }

    class ViewerCountViewer {
        -TwitchStreamer streamer
        -int latestCount
        +ViewerCountViewer(TwitchStreamer streamer)
        +void update()
        +void display()
    }

    class TwitchApp {
        +void main(String[] args)
    }

    Subject <|.. TwitchStreamer
    Observer <|.. GameViewer
    Observer <|.. TitleViewer
    Observer <|.. ViewerCountViewer
    DisplayElement <|.. GameViewer
    DisplayElement <|.. TitleViewer
    DisplayElement <|.. ViewerCountViewer
    TwitchStreamer o-- Observer
    GameViewer --> TwitchStreamer
    TitleViewer --> TwitchStreamer
    ViewerCountViewer --> TwitchStreamer
    TwitchApp ..> TwitchStreamer
```

- **Subject**, **Observer**, and **DisplayElement** are all interfaces — `<|..` realization arrows connect them to their implementations.
- The `o--` aggregation on `TwitchStreamer` shows it owns a collection of `Observer` instances.
- Each viewer holds a back-reference to `TwitchStreamer` to pull data on `update()`.

---

## Data Flow

When the stream state changes, the following process occurs as the update propagates from the streamer through to all registered viewers.

```mermaid
flowchart TD
    Start[TwitchApp creates TwitchStreamer and three viewers]
    Register[Each viewer self-registers in its constructor]
    SetData[TwitchApp calls setStreamData on TwitchStreamer]
    UpdateState[TwitchStreamer updates game title and viewerCount fields]
    Notify[TwitchStreamer calls notifyObservers]
    GameUpdate[GameViewer.update pulls getGame and calls display]
    TitleUpdate[TitleViewer.update pulls getTitle and calls display]
    CountUpdate[ViewerCountViewer.update pulls getViewerCount and calls display]
    PrintAll[All three viewers print their respective updated values]

    Start --> Register
    Register --> SetData
    SetData --> UpdateState
    UpdateState --> Notify
    Notify --> GameUpdate
    Notify --> TitleUpdate
    Notify --> CountUpdate
    GameUpdate --> PrintAll
    TitleUpdate --> PrintAll
    CountUpdate --> PrintAll
```

- Each viewer self-registers during construction — the app never manually calls `registerObserver()`.
- A single `setStreamData()` call triggers all three observers simultaneously via `notifyObservers()`.
- Each observer independently pulls only the field it cares about from the streamer, keeping concerns cleanly separated.

---

## Key Classes Reference

| Class                | Location                   | Responsibility                                                                        |
|----------------------|----------------------------|---------------------------------------------------------------------------------------|
| `Subject`            | Subject.java               | Interface defining the observer registration and notification contract.              |
| `Observer`           | Observer.java              | Interface defining the update callback for all observers.                            |
| `DisplayElement`     | DisplayElement.java        | Interface separating display logic from update logic.                                |
| `TwitchStreamer`      | TwitchStreamer.java         | Concrete subject — holds stream state and notifies all observers on every change.    |
| `GameViewer`         | GameViewer.java            | Observer displaying the current game being streamed.                                 |
| `TitleViewer`        | TitleViewer.java           | Observer displaying the current stream title.                                        |
| `ViewerCountViewer`  | ViewerCountViewer.java     | Observer displaying the current viewer count.                                        |
| `TwitchApp`          | TwitchApp.java             | Entry point simulating three stream state changes across game, title, and viewers.   |

---

## Summary

- This codebase applies the **Observer** design pattern, allowing `TwitchStreamer` to broadcast state changes to any number of registered viewers without knowing anything about them.
- Each viewer implements both `Observer` and `DisplayElement` — `update()` pulls the new data, and `display()` renders it — keeping the two responsibilities cleanly separated.
- Observers self-register in their constructors, so the entry point only needs to create the objects — no manual `registerObserver()` calls are needed.
- Adding a new viewer type (e.g., a latency monitor or a chat activity tracker) requires only a new class implementing `Observer` and `DisplayElement`, with zero changes to `TwitchStreamer`.