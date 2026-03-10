# Game Inventory Iterator Pattern

This documentation describes a Java codebase that models a game inventory system using the **Iterator** design pattern. The system provides a unified way to traverse two different inventory types — a `BackpackInventory` (array-based) and a `ChestInventory` (list-based) — through a common `Inventory` interface. This allows the `InventoryManager` to display the contents of any inventory without knowing anything about its internal data structure.

---

## Item.java

This file defines the **Item** class, representing a single item that can be stored in any inventory.

```java
public class Item {
    private final String name;
    private final int weight;

    public Item(String name, int weight){
        this.name=name;
        this.weight=weight;
    }

    public String getName(){
        return name;
    }

    public int getWeight(){
        return weight;
    }

    public String toString(){
        return name+" (Weight: " +weight +")";
    }
}
```

- **Purpose:** Represents a game item with a name and a weight value.
- **Fields:**
  - `private final String name`: The display name of the item.
  - `private final int weight`: The weight of the item as an integer.
- **Methods:**
  - `+String getName()`: Returns the item's name.
  - `+int getWeight()`: Returns the item's weight.
  - `+String toString()`: Returns a formatted string representation of the item, e.g. `Sword of Embers (Weight: 5)`.

---

## Inventory.java

This file defines the **Inventory** interface, which all inventory types must implement.

```java
import java.util.Iterator;

public interface Inventory {
    Iterator<Item> createIterator();
}
```

- **Purpose:** Specifies the contract for all inventory types, ensuring each one can produce an iterator over its items.
- **Methods:**
  - `createIterator()`: Returns a `java.util.Iterator<Item>` for traversing the inventory's contents.

---

## BackpackIterator.java

This file defines the **BackpackIterator** class, a custom iterator that traverses an array-based inventory while skipping `null` slots.

```java
import java.util.Iterator;
import java.util.NoSuchElementException;

public class BackpackIterator implements Iterator<Item> {
    private final Item[] items;
    private int position=0;

    public BackpackIterator(Item[] items){
        this.items=items;
    }

    @Override
    public boolean hasNext(){
        while (position<items.length&&items[position]==null) {
            position++;
        }
        return position<items.length;
    }

    @Override
    public Item next(){
        if(!hasNext()){
            throw new NoSuchElementException("No more items in backpack.");
        }
        return items[position++];
    }

    @Override
    public void remove(){
        throw new UnsupportedOperationException("Remove not supported");
    }
}
```

- **Purpose:** Provides sequential, null-safe iteration over a fixed-size array of `Item` objects.
- **Fields:**
  - `private final Item[] items`: The array of items being iterated over.
  - `private int position`: Tracks the current position in the array.
- **Constructor:**
  - `+BackpackIterator(Item[] items)`: Stores the item array to be iterated.
- **Methods:**
  - `+boolean hasNext()`: Advances past any `null` slots and returns `true` if a non-null item remains.
  - `+Item next()`: Returns the current non-null item and advances the position, or throws `NoSuchElementException` if exhausted.
  - `+void remove()`: Always throws `UnsupportedOperationException` — removal is not supported.

---

## ChestInventory.java

This file defines the **ChestInventory** class, a list-based inventory that delegates iteration to Java's built-in `ArrayList` iterator.

```java
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ChestInventory implements Inventory {
    private final List<Item> items=new ArrayList<>();

    public void addItem(Item item){
        items.add(item);
    }

    @Override
    public Iterator<Item> createIterator(){
        return items.iterator();
    }
}
```

- **Purpose:** Implements `Inventory` using a dynamically sized `ArrayList`, leveraging Java's built-in list iterator.
- **Fields:**
  - `private final List<Item> items`: The internal list storing chest items.
- **Methods:**
  - `+void addItem(Item item)`: Appends an item to the chest.
  - `+Iterator<Item> createIterator()`: Returns the `ArrayList`'s built-in iterator.

---

## InventoryManager.java

This file defines the **InventoryManager** class, which displays the contents of any inventory through the common `Inventory` interface.

```java
import java.util.Iterator;

public class InventoryManager {
    public void showInventory(String title, Inventory inventory){
        System.out.println("== "+title+" ==");
        Iterator<Item> it=inventory.createIterator();
        while (it.hasNext()) {
            Item item=it.next();
            System.out.println("• " +item);
        }
        System.out.println();
    }
}
```

- **Purpose:** Consumes any `Inventory` implementation and prints its items without knowing the underlying data structure.
- **Methods:**
  - `+void showInventory(String title, Inventory inventory)`: Prints a titled list of all items returned by the inventory's iterator.

---

## Game.java

This file contains the **Game** entry point, which demonstrates the iterator pattern across both inventory types.

```java
public class Game {
    public static void main(String[] args) {
        BackpackInventory backpack=new BackpackInventory(3,10);
        backpack.addItem(new Item("Sword of Embers", 5));
        backpack.addItem(new Item("Health Potion", 1));
        backpack.addItem(new Item("Lockpick Set", 1));
        backpack.addItem(new Item("Heavy Armor",8));

        ChestInventory chest=new ChestInventory();
        chest.addItem(new Item("Ancient Relic",12));
        chest.addItem(new Item("Gemstone",1));
        
        InventoryManager manager=new InventoryManager();
        manager.showInventory("Backpack",backpack);
        manager.showInventory("Chest",chest);
    }
}
```

- **Purpose:** Shows how the `InventoryManager` can display both a `BackpackInventory` and a `ChestInventory` using the same `showInventory()` call.
- **Workflow:**
  1. Creates a `BackpackInventory` with a max weight of 10 and adds four items — note that `Heavy Armor` (weight 8) may be rejected depending on capacity logic.
  2. Creates a `ChestInventory` and adds two items.
  3. Passes both inventories to `InventoryManager.showInventory()`, which iterates and prints each one uniformly.

---

## System Architecture

This system demonstrates the **Iterator Pattern**. The `Inventory` interface acts as the aggregate, requiring each implementor to expose a `createIterator()` method. `BackpackIterator` is a custom iterator for the array-based backpack, while `ChestInventory` reuses Java's built-in list iterator. `InventoryManager` only depends on the `Inventory` interface and `java.util.Iterator`, keeping it completely decoupled from both concrete inventory types.

### Class Relationships

```mermaid
classDiagram
    class Inventory {
        <<Interface>>
        +Iterator~Item~ createIterator()
    }

    class BackpackInventory {
        -Item[] items
        -int maxWeight
        +void addItem(Item item)
        +Iterator~Item~ createIterator()
    }

    class ChestInventory {
        -List~Item~ items
        +void addItem(Item item)
        +Iterator~Item~ createIterator()
    }

    class BackpackIterator {
        -Item[] items
        -int position
        +boolean hasNext()
        +Item next()
        +void remove()
    }

    class InventoryManager {
        +void showInventory(String title, Inventory inventory)
    }

    class Item {
        -String name
        -int weight
        +String getName()
        +int getWeight()
        +String toString()
    }

    class Game {
        +void main(String[] args)
    }

    Inventory <|.. BackpackInventory
    Inventory <|.. ChestInventory
    BackpackInventory --> BackpackIterator
    BackpackIterator --> Item
    ChestInventory --> Item
    InventoryManager ..> Inventory
    Game ..> InventoryManager
    Game ..> BackpackInventory
    Game ..> ChestInventory
    Game ..> Item
```

- **Inventory** is the aggregate interface requiring each inventory to expose an iterator.
- **BackpackInventory** uses a fixed-size array and supplies a custom `BackpackIterator`.
- **ChestInventory** uses an `ArrayList` and delegates to Java's built-in list iterator.
- **BackpackIterator** implements `java.util.Iterator<Item>` with null-slot skipping logic.
- **InventoryManager** depends only on `Inventory` and `Iterator`, never on concrete types.
- **Game** wires everything together and triggers the display.

---

## Data Flow

When the game runs, the following process occurs as the iterator pattern abstracts traversal away from the client.

```mermaid
flowchart TD
    Start[Game creates BackpackInventory and ChestInventory]
    AddItems[Items are added to each inventory]
    CallShow[InventoryManager calls showInventory on Inventory reference]
    CreateIterator[Inventory calls createIterator]
    BackpackPath[BackpackInventory returns BackpackIterator]
    ChestPath[ChestInventory returns ArrayList iterator]
    Loop[InventoryManager loops with hasNext and next]
    PrintItem[Print each Item via toString]
    Done[Inventory fully displayed]

    Start --> AddItems
    AddItems --> CallShow
    CallShow --> CreateIterator
    CreateIterator --> BackpackPath
    CreateIterator --> ChestPath
    BackpackPath --> Loop
    ChestPath --> Loop
    Loop --> PrintItem
    PrintItem --> Loop
    Loop --> Done
```

- The game populates both inventories and passes them to `InventoryManager`.
- `showInventory()` calls `createIterator()` on whichever inventory it receives.
- The returned iterator — custom or built-in — is consumed uniformly via `hasNext()` and `next()`.
- Each item's `toString()` is called to produce the printed output.

---

## Key Classes Reference

| Class                | Location                  | Responsibility                                                                          |
|----------------------|--------------------------|------------------------------------------------------------------------------------------|
| `Inventory`          | Inventory.java            | Aggregate interface requiring all inventories to expose a typed iterator.               |
| `Item`               | Item.java                 | Represents a single game item with a name and weight.                                   |
| `BackpackInventory`  | BackpackInventory.java    | Array-based inventory with weight capacity; supplies a custom `BackpackIterator`.       |
| `BackpackIterator`   | BackpackIterator.java     | Custom iterator that traverses an array of items while skipping null slots.             |
| `ChestInventory`     | ChestInventory.java       | List-based inventory that delegates iteration to Java's built-in `ArrayList` iterator.  |
| `InventoryManager`   | InventoryManager.java     | Displays any inventory's contents through the common `Inventory` interface.             |
| `Game`               | Game.java                 | Entry point demonstrating the iterator pattern across both inventory types.             |

---

## Summary

- This codebase applies the **Iterator** design pattern, providing a uniform traversal mechanism over two structurally different inventory types.
- The `Inventory` interface decouples the `InventoryManager` from any concrete inventory implementation — it only ever talks to an `Iterator<Item>`.
- `BackpackIterator` showcases a custom iterator that handles real-world edge cases like null slots in a fixed array.
- `ChestInventory` demonstrates how existing Java iterators can be reused directly, avoiding unnecessary custom implementations.
- This approach makes it trivial to add new inventory types in the future — simply implement `Inventory` and provide an iterator, with no changes needed to `InventoryManager` or `Game`.