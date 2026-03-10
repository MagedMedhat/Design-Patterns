# Game Map System — Virtual Proxy Pattern

This documentation describes a Java codebase that models a game map loading system using the **Virtual Proxy** variant of the Proxy design pattern. The system defers the expensive creation of a `BigMap` object — which simulates a slow level load — until it is actually needed. The `MapProxy` stands in place of the real map, serving a lightweight placeholder response on first render while triggering the real map's construction on a background thread. This keeps the game responsive during startup without blocking the player.

---

## GameMap.java

This file defines the **GameMap** interface, the shared contract implemented by both the real map and the proxy.

```java
public interface GameMap {
    void render();
    int getWidth();
    int getHeight();
}
```

- **Purpose:** Specifies the uniform interface for any map object — real or proxy — ensuring the client code never needs to distinguish between them.
- **Methods:**
  - `+void render()`: Renders the map to the console.
  - `+int getWidth()`: Returns the map's width in tiles.
  - `+int getHeight()`: Returns the map's height in tiles.

---

## BigMap.java

This file defines the **BigMap** class, the real subject representing a fully loaded, expensive game map.

```java
public class BigMap implements GameMap {
    private final int width;
    private final int height;
    private final String[][] tiles;

    public BigMap(String levelName){
        System.out.println("[BigMap] Loading level '"+levelName+"'...");
        Thread.sleep(2000); // simulates slow load
        this.width=40;
        this.height=10;
        this.tiles=new String[height][width];
        Random r=new Random();
        for(int y=0;y<height;y++)
            for(int x=0;x<width;x++)
                tiles[y][x]=(r.nextInt(10)<2)?"#":".";
        System.out.println("[BigMap] Level loaded.");
    }

    @Override
    public void render(){
        for(int y=0;y<height;y++){
            StringBuilder sb=new StringBuilder();
            for(int x=0;x<width;x++) sb.append(tiles[y][x]);
            System.out.println(sb.toString());
        }
    }

    @Override public int getWidth(){ return width; }
    @Override public int getHeight(){ return height; }
}
```

- **Purpose:** Implements the fully loaded map — generates a randomized tile grid and renders it row by row. Its constructor deliberately sleeps for 2 seconds to simulate the cost of loading a real game level from disk.
- **Fields:**
  - `-final int width`: The map width, fixed at `40` tiles after loading.
  - `-final int height`: The map height, fixed at `10` tiles after loading.
  - `-final String[][] tiles`: The 2D grid of tile characters (`"."` for open terrain, `"#"` for obstacles).
- **Constructor:**
  - `+BigMap(String levelName)`: Prints a loading message, sleeps for 2 seconds to simulate disk I/O, then fills the tile grid with randomly generated terrain.
- **Methods:**
  - `+void render()`: Iterates over the tile grid row by row and prints each row as a single string.
  - `+int getWidth()`: Returns `40`.
  - `+int getHeight()`: Returns `10`.

---

## MapProxy.java

This file defines the **MapProxy** class, the virtual proxy that defers `BigMap` construction until needed and serves a placeholder in the meantime.

```java
public class MapProxy implements GameMap {
    private volatile BigMap realMap;
    private final String levelName;
    private volatile boolean loading=false;

    public MapProxy(String levelName){
        this.levelName=levelName;
    }

    @Override
    public void render(){
        if(realMap!=null){
            realMap.render();
            return;
        }
        System.out.println("[MapProxy] Map is loading... showing minimap placeholder:");
        System.out.println("[MapProxy] ~~~ MINIMAP (placeholder) ~~~");
        if(!loading){
            loading=true;
            new Thread(()->{
                realMap=new BigMap(levelName);
            }).start();
        }
    }

    @Override
    public int getWidth(){
        return (realMap!=null)?realMap.getWidth():10;
    }

    @Override
    public int getHeight(){
        return (realMap!=null)?realMap.getHeight():4;
    }
}
```

- **Purpose:** Acts as a stand-in for `BigMap` — it is created instantly with no loading cost, displays a placeholder on the first render call, and launches a background thread to construct the real map without blocking the main thread.
- **Fields:**
  - `-volatile BigMap realMap`: The lazily initialized real map. Declared `volatile` so the background thread's write is immediately visible to the main thread.
  - `-final String levelName`: The level name passed through to `BigMap` when construction is triggered.
  - `-volatile boolean loading`: A flag preventing duplicate background threads from being spawned on repeated early render calls. Also `volatile` for cross-thread visibility.
- **Constructor:**
  - `+MapProxy(String levelName)`: Stores the level name only — no expensive work is done at construction time.
- **Methods:**
  - `+void render()`: If `realMap` is initialized, delegates directly to `realMap.render()`. Otherwise prints a minimap placeholder and, if not already loading, starts a background thread to construct `BigMap`.
  - `+int getWidth()`: Returns `realMap.getWidth()` if loaded, or the placeholder value `10` if still loading.
  - `+int getHeight()`: Returns `realMap.getHeight()` if loaded, or the placeholder value `4` if still loading.

---

## MapProxyTest.java

This file contains the **MapProxyTest** entry point, which demonstrates the virtual proxy's lazy loading behavior by simulating a player navigating away and returning to the map screen.

```java
public class MapProxyTest {
    public static void main(String[] args) throws Exception {
        System.out.println("Player starting. Creating map proxy...");
        GameMap map=new MapProxy("DungeonOfDoom");

        map.render(); // first call — BigMap not loaded yet, shows placeholder

        System.out.println("Player explores other UI...");
        Thread.sleep(2500); // background thread loads BigMap during this time

        System.out.println("\nPlayer returns to map screen:");
        map.render(); // second call — BigMap now loaded, renders real map
    }
}
```

- **Purpose:** Demonstrates the before-and-after of lazy loading — the first `render()` call hits the proxy while the real map is absent, and the second call (after sufficient time) hits the fully loaded real map.
- **Workflow:**
  1. Creates a `MapProxy` for `"DungeonOfDoom"` — instantaneous, no loading occurs.
  2. Calls `render()` immediately — the proxy detects `realMap == null`, displays a placeholder, and starts the background loading thread.
  3. Sleeps for 2500ms to simulate the player doing other things — during this time the background thread completes `BigMap` construction.
  4. Calls `render()` again — `realMap` is now populated and the full tile grid is rendered.

---

## System Architecture

This system demonstrates the **Virtual Proxy Pattern**. `MapProxy` implements `GameMap` exactly like `BigMap`, making it a transparent substitute from the client's perspective. The key distinction is that `MapProxy` defers the construction of `BigMap` until the first `render()` call, and even then offloads the work to a background thread to avoid blocking. The `volatile` keyword on `realMap` and `loading` ensures correct cross-thread visibility without full synchronization overhead.

### Class Relationships

```mermaid
classDiagram
    class GameMap {
        <<Interface>>
        +void render()
        +int getWidth()
        +int getHeight()
    }

    class BigMap {
        -int width
        -int height
        -String[][] tiles
        +BigMap(String levelName)
        +void render()
        +int getWidth()
        +int getHeight()
    }

    class MapProxy {
        -volatile BigMap realMap
        -String levelName
        -volatile boolean loading
        +MapProxy(String levelName)
        +void render()
        +int getWidth()
        +int getHeight()
    }

    class MapProxyTest {
        +void main(String[] args)
    }

    GameMap <|.. BigMap
    GameMap <|.. MapProxy
    MapProxy --> BigMap
    MapProxyTest ..> GameMap
    MapProxyTest ..> MapProxy
```

- **GameMap** is the shared interface — the client only ever holds a `GameMap` reference, never a `BigMap` or `MapProxy` directly.
- **BigMap** is the real subject — expensive to create, contains the full tile data and render logic.
- **MapProxy** is the virtual proxy — cheap to create, defers `BigMap` construction, and serves placeholder data until the real map is ready.
- **MapProxyTest** creates a `MapProxy` but stores it as a `GameMap` — it has no compile-time knowledge of `BigMap` at all.

---

## Data Flow

When the test runs, the following process occurs across the main thread and the background loading thread as the proxy manages deferred construction.

```mermaid
flowchart TD
    Start[MapProxyTest creates MapProxy instantly]
    FirstRender[map.render called — realMap is null]
    Placeholder[MapProxy prints minimap placeholder]
    SpawnThread[MapProxy starts background thread to create BigMap]
    MainContinues[Main thread continues — player explores other UI]
    BGLoads[Background thread constructs BigMap with 2s sleep]
    BGDone[realMap reference set — BigMap is now live]
    SecondRender[map.render called again]
    CheckReal{realMap != null?}
    RealRender[MapProxy delegates to BigMap.render]
    PrintTiles[BigMap prints full tile grid]

    Start --> FirstRender
    FirstRender --> Placeholder
    Placeholder --> SpawnThread
    SpawnThread --> MainContinues
    SpawnThread --> BGLoads
    BGLoads --> BGDone
    MainContinues --> SecondRender
    BGDone --> SecondRender
    SecondRender --> CheckReal
    CheckReal -- Yes --> RealRender
    CheckReal -- No --> Placeholder
    RealRender --> PrintTiles
```

- The main thread is never blocked — it creates the proxy instantly and continues immediately after the first render.
- The background thread independently loads `BigMap` during the time the player is elsewhere in the UI.
- The `volatile` keyword on `realMap` ensures the main thread sees the background thread's write without needing explicit synchronization.
- On the second render call, the proxy checks `realMap != null` and transparently hands off to the real map — the client code is completely unchanged between the two calls.

---

## Key Classes Reference

| Class            | Location            | Responsibility                                                                                         |
|------------------|---------------------|--------------------------------------------------------------------------------------------------------|
| `GameMap`        | GameMap.java        | Shared interface ensuring `BigMap` and `MapProxy` are interchangeable to the client.                  |
| `BigMap`         | BigMap.java         | Real subject — expensive map loaded with a 2-second delay, stores and renders the full tile grid.     |
| `MapProxy`       | MapProxy.java       | Virtual proxy — created instantly, serves a placeholder, and lazily loads `BigMap` on a background thread. |
| `MapProxyTest`   | MapProxyTest.java   | Entry point demonstrating the before-and-after of lazy loading across two render calls.               |

---

## Summary

- This codebase applies the **Virtual Proxy** pattern, deferring the construction of the expensive `BigMap` object until it is actually needed, keeping startup and navigation fast.
- `MapProxy` is created instantly with zero cost — it only triggers `BigMap` construction on the first `render()` call, and even then does so on a **background thread** to avoid freezing the main thread.
- The `volatile` keyword on `realMap` and `loading` is a critical thread-safety detail — without it, the main thread might not observe the background thread's writes due to CPU caching.
- The `loading` flag prevents duplicate `BigMap` instances from being created if `render()` is called multiple times before the background thread finishes.
- From the client's perspective in `MapProxyTest`, the code never changes — it always calls `map.render()` on a `GameMap` reference, and the proxy silently upgrades its own behavior once the real map is ready.