# Weapon Store System — Factory Method & Abstract Factory Pattern

This documentation details a Java codebase that models a weapon loadout store system for a game. The architecture demonstrates the **Factory Method** and **Abstract Factory** design patterns to allow easy extension and customization of weapon creation and their associated skins, depending on the environment (Urban or Jungle).

---

## WeaponSkinFactory.java

This file defines the **WeaponSkinFactory** interface, the Abstract Factory contract for creating environment-specific weapon skins.

```java
public interface WeaponSkinFactory {
    String createBarrelSkin();
    String createGripSkin();
}
```

- **Purpose:** Abstracts the creation of barrel and grip skins so that weapon objects remain decoupled from any specific environment's visual style.
- **Methods:**
  - `+String createBarrelSkin()`: Returns a string describing the barrel skin for this environment.
  - `+String createGripSkin()`: Returns a string describing the grip skin for this environment.

---

## UrbanWeaponSkinFactory.java

This file implements **WeaponSkinFactory** for the urban environment.

```java
public class UrbanWeaponSkinFactory implements WeaponSkinFactory {
    @Override public String createBarrelSkin(){ return "Concrete Strike"; }
    @Override public String createGripSkin(){ return "Steel Pulse Grip"; }
}
```

- **Purpose:** Provides urban-themed skin names for any weapon that uses this factory.
- **Methods:**
  - `+String createBarrelSkin()`: Returns `"Concrete Strike"`.
  - `+String createGripSkin()`: Returns `"Steel Pulse Grip"`.

---

## JungleWeaponSkinFactory.java

This file implements **WeaponSkinFactory** for the jungle environment.

```java
public class JungleWeaponSkinFactory implements WeaponSkinFactory {
    @Override public String createBarrelSkin(){ return "Venom Vines"; }
    @Override public String createGripSkin(){ return "Leafshade Handle"; }
}
```

- **Purpose:** Provides jungle-themed skin names for any weapon that uses this factory.
- **Methods:**
  - `+String createBarrelSkin()`: Returns `"Venom Vines"`.
  - `+String createGripSkin()`: Returns `"Leafshade Handle"`.

---

## Weapon.java

This file defines the **Weapon** abstract class, the base for all concrete weapon types.

```java
public abstract class Weapon {
    String name;
    String barrelSkin;
    String gripSkin;

    abstract void prepare();

    public void display(){
        System.out.println("=== Weapon Loadout ===");
        System.out.println("Weapon: " + name);
        System.out.println("Barrel Skin: " + barrelSkin);
        System.out.println("Grip Skin: " + gripSkin);
        System.out.println("Ready for deployment.\n");
    }

    public void setName(String name){ this.name = name; }
    public String getName(){ return name; }
}
```

- **Purpose:** Provides the base structure for all concrete weapon types, defining shared fields and the display logic.
- **Fields:**
  - `#String name`: The weapon's display name.
  - `#String barrelSkin`: The barrel skin string set during preparation.
  - `#String gripSkin`: The grip skin string set during preparation.
- **Methods:**
  - `#abstract void prepare()`: Abstract — each subclass fetches skins from the factory and sets its name.
  - `+void display()`: Prints the weapon's full loadout details.
  - `+void setName(String name)`: Sets the weapon name.
  - `+String getName()`: Returns the weapon name.

---

## Pistol.java

This file defines the **Pistol** concrete weapon.

```java
public class Pistol extends Weapon {
    WeaponSkinFactory skinFactory;

    public Pistol(WeaponSkinFactory skinFactory){
        this.skinFactory = skinFactory;
    }

    void prepare(){
        System.out.println("Preparing pistol with specialized skins...");
        barrelSkin = skinFactory.createBarrelSkin();
        gripSkin = skinFactory.createGripSkin();
        setName("Phantom Viper - Pistol");
    }
}
```

- **Purpose:** Represents a pistol, using the injected skin factory to apply environment-specific appearance.
- **Fields:**
  - `-WeaponSkinFactory skinFactory`: The factory used to fetch skins during `prepare()`.
- **Constructor:**
  - `+Pistol(WeaponSkinFactory skinFactory)`: Stores the skin factory.
- **Methods:**
  - `#void prepare()`: Fetches barrel and grip skins from the factory and sets the weapon name to `"Phantom Viper - Pistol"`.

---

## Rifle.java

This file defines the **Rifle** concrete weapon.

```java
public class Rifle extends Weapon {
    WeaponSkinFactory skinFactory;

    public Rifle(WeaponSkinFactory skinFactory){
        this.skinFactory = skinFactory;
    }

    void prepare(){
        System.out.println("Equipping rifle with tactical skins...");
        barrelSkin = skinFactory.createBarrelSkin();
        gripSkin = skinFactory.createGripSkin();
        setName("Shadow Reaper - Rifle");
    }
}
```

- **Purpose:** Represents a rifle, using the injected skin factory to apply environment-specific appearance.
- **Fields:**
  - `-WeaponSkinFactory skinFactory`: The factory used to fetch skins during `prepare()`.
- **Constructor:**
  - `+Rifle(WeaponSkinFactory skinFactory)`: Stores the skin factory.
- **Methods:**
  - `#void prepare()`: Fetches barrel and grip skins from the factory and sets the weapon name to `"Shadow Reaper - Rifle"`.

---

## WeaponStore.java

This file defines the **WeaponStore** abstract class, the Factory Method template for ordering weapons.

```java
public abstract class WeaponStore {
    public Weapon orderWeapon(String type){
        Weapon weapon;
        weapon = createWeapon(type.toLowerCase());
        weapon.prepare();
        weapon.display();
        return weapon;
    }
    protected abstract Weapon createWeapon(String type);
}
```

- **Purpose:** Defines the fixed ordering process — create, prepare, display — while delegating the actual weapon instantiation to subclasses via the Factory Method.
- **Methods:**
  - `+Weapon orderWeapon(String type)`: Orchestrates the full weapon creation sequence.
  - `#abstract Weapon createWeapon(String type)`: Factory Method — subclasses implement this to return the correct weapon for their environment.

---

## UrbanWeponStore.java

This file defines the **UrbanWeponStore** concrete store for the urban environment.

```java
public class UrbanWeponStore extends WeaponStore {
    protected Weapon createWeapon(String type){
        WeaponSkinFactory skinFactory = new UrbanWeaponSkinFactory();
        if(type.equals("pistol")) return new Pistol(skinFactory);
        else if(type.equals("rifle")) return new Rifle(skinFactory);
        return null;
    }
}
```

- **Purpose:** Implements `createWeapon()` for the urban context by injecting an `UrbanWeaponSkinFactory` into the created weapon.
- **Methods:**
  - `#Weapon createWeapon(String type)`: Creates a `Pistol` or `Rifle` with `UrbanWeaponSkinFactory`.

---

## JungleWeaponStore.java

This file defines the **JungleWeaponStore** concrete store for the jungle environment.

```java
public class JungleWeaponStore extends WeaponStore {
    protected Weapon createWeapon(String type){
        WeaponSkinFactory skinFactory = new JungleWeaponSkinFactory();
        if(type.equals("pistol")) return new Pistol(skinFactory);
        else if(type.equals("rifle")) return new Rifle(skinFactory);
        return null;
    }
}
```

- **Purpose:** Implements `createWeapon()` for the jungle context by injecting a `JungleWeaponSkinFactory` into the created weapon.
- **Methods:**
  - `#Weapon createWeapon(String type)`: Creates a `Pistol` or `Rifle` with `JungleWeaponSkinFactory`.

---

## GameClient.java

This file contains the **GameClient** entry point, which demonstrates both stores ordering weapons.

```java
public class GameClient {
    public static void main(String[] args){
        WeaponStore urbanStore = new UrbanWeponStore();
        WeaponStore jungleStore = new JungleWeaponStore();

        System.out.println(">> Urban Loadout:");
        Weapon w1 = urbanStore.orderWeapon("rifle");

        System.out.println(">> Jungle Loadout:");
        Weapon w2 = jungleStore.orderWeapon("pistol");
    }
}
```

- **Purpose:** Simulates a client ordering a rifle from the urban store and a pistol from the jungle store, demonstrating how the factory layers combine to produce environment-specific weapons.
- **Workflow:**
  1. Creates an `UrbanWeponStore` and a `JungleWeaponStore`.
  2. Orders a `"rifle"` from the urban store — produces a `Rifle` with urban skins.
  3. Orders a `"pistol"` from the jungle store — produces a `Pistol` with jungle skins.

---

## System Architecture

This system combines the **Factory Method Pattern** and the **Abstract Factory Pattern**. `WeaponStore` uses the Factory Method to define the ordering algorithm while delegating weapon instantiation to subclasses. Each store injects a `WeaponSkinFactory` (Abstract Factory) into the created weapon, producing fully environment-specific loadouts without any store or weapon needing to know which specific skin factory is in use.

### Class Relationships

```mermaid
classDiagram
    class WeaponStore {
        <<Abstract>>
        +Weapon orderWeapon(String type)
        #abstract Weapon createWeapon(String type)
    }

    class UrbanWeponStore {
        #Weapon createWeapon(String type)
    }

    class JungleWeaponStore {
        #Weapon createWeapon(String type)
    }

    class Weapon {
        <<Abstract>>
        #String name
        #String barrelSkin
        #String gripSkin
        #abstract void prepare()
        +void display()
        +void setName(String name)
        +String getName()
    }

    class Pistol {
        -WeaponSkinFactory skinFactory
        +Pistol(WeaponSkinFactory skinFactory)
        #void prepare()
    }

    class Rifle {
        -WeaponSkinFactory skinFactory
        +Rifle(WeaponSkinFactory skinFactory)
        #void prepare()
    }

    class WeaponSkinFactory {
        <<Interface>>
        +String createBarrelSkin()
        +String createGripSkin()
    }

    class UrbanWeaponSkinFactory {
        +String createBarrelSkin()
        +String createGripSkin()
    }

    class JungleWeaponSkinFactory {
        +String createBarrelSkin()
        +String createGripSkin()
    }

    class GameClient {
        +void main(String[] args)
    }

    WeaponStore <|-- UrbanWeponStore
    WeaponStore <|-- JungleWeaponStore
    Weapon <|-- Pistol
    Weapon <|-- Rifle
    WeaponSkinFactory <|.. UrbanWeaponSkinFactory
    WeaponSkinFactory <|.. JungleWeaponSkinFactory
    UrbanWeponStore ..> UrbanWeaponSkinFactory
    JungleWeaponStore ..> JungleWeaponSkinFactory
    Pistol --> WeaponSkinFactory
    Rifle --> WeaponSkinFactory
    GameClient ..> WeaponStore
```

- **WeaponStore** and **Weapon** are abstract classes marked `<<Abstract>>`.
- **WeaponSkinFactory** is an interface marked `<<Interface>>` — skin factories use `<|..` realization arrows.
- Concrete stores use `..>` dependency arrows to show they create their respective skin factories.
- Weapons hold a `-->` association to `WeaponSkinFactory` since they call it during `prepare()`.

---

## Data Flow

When a client orders a weapon, the following process occurs as the factory layers collaborate to produce a fully skinned loadout.

```mermaid
flowchart TD
    Client[GameClient calls orderWeapon on WeaponStore]
    FactoryMethod[WeaponStore calls createWeapon - subclass implementation]
    CreateSkinFactory[Concrete store creates its WeaponSkinFactory]
    CreateWeapon[Concrete store instantiates Pistol or Rifle with skin factory]
    Prepare[WeaponStore calls prepare on the Weapon]
    FetchSkins[Weapon calls createBarrelSkin and createGripSkin on factory]
    SetName[Weapon sets its name]
    Display[WeaponStore calls display on the Weapon]
    Return[Weapon instance returned to GameClient]

    Client --> FactoryMethod
    FactoryMethod --> CreateSkinFactory
    CreateSkinFactory --> CreateWeapon
    CreateWeapon --> Prepare
    Prepare --> FetchSkins
    FetchSkins --> SetName
    SetName --> Display
    Display --> Return
```

- The client calls `orderWeapon()` — it never calls `createWeapon()` directly.
- The Factory Method (`createWeapon()`) determines which weapon type and which skin factory to use.
- The weapon's `prepare()` method uses the injected skin factory to populate its appearance fields.
- `display()` is always the final step before the weapon is returned to the client.

---

## Key Classes Reference

| Class                     | Location                       | Responsibility                                                                 |
|---------------------------|--------------------------------|--------------------------------------------------------------------------------|
| `WeaponStore`             | WeaponStore.java               | Abstract store defining the Factory Method ordering template.                  |
| `UrbanWeponStore`         | UrbanWeponStore.java           | Concrete store creating urban-skinned weapons.                                 |
| `JungleWeaponStore`       | JungleWeaponStore.java         | Concrete store creating jungle-skinned weapons.                                |
| `Weapon`                  | Weapon.java                    | Abstract weapon base with shared fields and display logic.                     |
| `Pistol`                  | Pistol.java                    | Concrete weapon — Phantom Viper pistol with environment-specific skins.        |
| `Rifle`                   | Rifle.java                     | Concrete weapon — Shadow Reaper rifle with environment-specific skins.         |
| `WeaponSkinFactory`       | WeaponSkinFactory.java         | Abstract Factory interface for creating barrel and grip skins.                 |
| `UrbanWeaponSkinFactory`  | UrbanWeaponSkinFactory.java    | Produces urban-themed skin strings.                                            |
| `JungleWeaponSkinFactory` | JungleWeaponSkinFactory.java   | Produces jungle-themed skin strings.                                           |
| `GameClient`              | GameClient.java                | Entry point demonstrating weapon orders from both environment stores.          |

---

## Summary

- This codebase combines the **Factory Method** pattern (store-specific weapon creation via `createWeapon()`) with the **Abstract Factory** pattern (environment-specific skin creation via `WeaponSkinFactory`).
- The client only interacts with `WeaponStore` — it never instantiates weapons or skin factories directly.
- Adding a new environment requires only a new `WeaponStore` subclass and a new `WeaponSkinFactory` implementation, with zero changes to existing weapon or store classes.
- Adding a new weapon type requires only a new `Weapon` subclass that accepts a `WeaponSkinFactory` in its constructor.