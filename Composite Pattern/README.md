# Quest System Composite Pattern

This documentation describes a Java codebase that models a game quest system using the **Composite** design pattern. The system allows individual quests (`SimpleQuest`) and groups of quests (`QuestGroup`) to be treated uniformly through a shared abstract base (`QuestComponent`). This enables nested quest hierarchies — a group can contain both simple quests and other groups — while the `QuestLog` and `Main` interact with everything through the same interface.

---

## QuestComponent.java

This file defines the **QuestComponent** abstract class, which serves as the common base for both leaf and composite nodes in the quest tree.

```java
public abstract class QuestComponent {
    protected String name;

    public QuestComponent(String name){
        this.name=name;
    }

    public void add(QuestComponent qc){ throw new UnsupportedOperationException(); }
    public void remove(QuestComponent qc){ throw new UnsupportedOperationException(); }
    public QuestComponent getChild(int i){ throw new UnsupportedOperationException(); }
    public String getName(){ return name; }
    public void markComplete(){ throw new UnsupportedOperationException(); }
    public boolean isCompleted(){ throw new UnsupportedOperationException(); }
    public void showProgress(String indent){ throw new UnsupportedOperationException(); }
    public void giveReward(){ throw new UnsupportedOperationException(); }
}
```

- **Purpose:** Defines the unified interface for all quest nodes — both individual quests and quest groups — so clients can treat them interchangeably.
- **Fields:**
  - `#String name`: The display name of the quest or quest group.
- **Constructor:**
  - `+QuestComponent(String name)`: Stores the quest name, shared by all subclasses.
- **Methods:**
  - `+void add(QuestComponent qc)`: Adds a child component — meaningful only for composites, throws `UnsupportedOperationException` by default.
  - `+void remove(QuestComponent qc)`: Removes a child component — meaningful only for composites, throws by default.
  - `+QuestComponent getChild(int i)`: Returns a child by index — meaningful only for composites, throws by default.
  - `+String getName()`: Returns the name of this quest component.
  - `+void markComplete()`: Marks the quest as complete — meaningful only for leaves, throws by default.
  - `+boolean isCompleted()`: Returns whether this component is fully completed, throws by default.
  - `+void showProgress(String indent)`: Prints the current completion status with indentation, throws by default.
  - `+void giveReward()`: Grants the XP reward for this component, throws by default.

---

## SimpleQuest.java

This file defines the **SimpleQuest** class, representing a single leaf-level quest with its own XP reward.

```java
public class SimpleQuest extends QuestComponent {
    private boolean completed=false;
    private final int xpReward;

    public SimpleQuest(String name, int xpReward){
        super(name);
        this.xpReward=xpReward;
    }

    @Override
    public void markComplete(){
        if(!completed){
            completed=true;
            System.out.println("Quest completed: "+name+" (+"+xpReward+"XP)");
            giveReward();
        }
    }

    @Override
    public boolean isCompleted(){ return completed; }

    @Override
    public void showProgress(String indent){
        String status=isCompleted()?"[✓]" : "[ ]";
        System.out.println(indent+status+" "+name);
    }

    @Override
    public void giveReward(){
        System.out.println("  Reward: Granted "+xpReward+" XP for '"+name+"'.");
    }
}
```

- **Purpose:** Implements the leaf node of the quest tree — a single, completable quest that cannot contain children.
- **Fields:**
  - `-boolean completed`: Tracks whether this quest has been completed.
  - `-final int xpReward`: The XP awarded when the quest is completed.
- **Constructor:**
  - `+SimpleQuest(String name, int xpReward)`: Initializes the quest with a name and XP reward value.
- **Methods:**
  - `+void markComplete()`: Sets the quest as complete (once only), prints a completion message, and immediately calls `giveReward()`.
  - `+boolean isCompleted()`: Returns the value of the `completed` flag.
  - `+void showProgress(String indent)`: Prints a `[✓]` or `[ ]` status line with the quest name, indented as specified.
  - `+void giveReward()`: Prints a message granting the stored XP amount for this quest.

---

## QuestGroup.java

This file defines the **QuestGroup** class, representing a composite node that holds a collection of `QuestComponent` children and grants a bonus XP reward when all children are complete.

```java
public class QuestGroup extends QuestComponent {
    private final List<QuestComponent> children=new ArrayList<>();
    private final int xpBonus;

    public QuestGroup(String name, int xpBonus){
        super(name);
        this.xpBonus=xpBonus;
    }

    @Override
    public void add(QuestComponent qc){ children.add(qc); }

    @Override
    public void remove(QuestComponent qc){ children.remove(qc); }

    @Override
    public QuestComponent getChild(int i){ return children.get(i); }

    @Override
    public boolean isCompleted(){
        for(QuestComponent qc:children){
            if(!qc.isCompleted()) return false;
        }
        return true;
    }

    @Override
    public void showProgress(String indent){
        String status=isCompleted()?"[✓]":"[ ]";
        System.out.println(indent+status+" "+name);
        for(QuestComponent qc:children){
            qc.showProgress(indent+"  ");
        }
        if(isCompleted()){
            System.out.println(indent+" Group reward: "+xpBonus+" XP available.");
        }
    }

    @Override
    public void giveReward(){
        if(isCompleted()){
            System.out.println("Group completed: "+name+" (+"+xpBonus+" XP bonus)");
        } else {
            throw new IllegalStateException("Cannot give reward: group not completed.");
        }
    }
}
```

- **Purpose:** Implements the composite node of the quest tree — a named group that contains child quests or sub-groups and is considered complete only when all children are complete.
- **Fields:**
  - `-final List<QuestComponent> children`: The list of child components in this group.
  - `-final int xpBonus`: The bonus XP granted when the entire group is completed.
- **Constructor:**
  - `+QuestGroup(String name, int xpBonus)`: Initializes the group with a name and an XP bonus value.
- **Methods:**
  - `+void add(QuestComponent qc)`: Appends a child component to this group.
  - `+void remove(QuestComponent qc)`: Removes a child component from this group.
  - `+QuestComponent getChild(int i)`: Returns the child at the given index.
  - `+boolean isCompleted()`: Returns `true` only if every child reports `isCompleted() == true`.
  - `+void showProgress(String indent)`: Prints the group's status, recursively prints all children with increased indentation, and if complete, shows the available group reward.
  - `+void giveReward()`: Prints the bonus XP message if the group is fully complete, or throws `IllegalStateException` otherwise.

---

## QuestLog.java

This file defines the **QuestLog** class, which acts as the top-level container for all active quests displayed to the player.

```java
public class QuestLog {
    private final List<QuestComponent> quests=new ArrayList<>();

    public void addQuest(QuestComponent qc){ quests.add(qc); }
    public void removeQuest(QuestComponent qc){ quests.remove(qc); }

    public void showAll(){
        System.out.println("=== Quest Log ===");
        for(QuestComponent qc:quests){
            qc.showProgress("");
        }
    }
}
```

- **Purpose:** Maintains the player's active quest list and displays the full progress tree for all registered quests.
- **Fields:**
  - `-final List<QuestComponent> quests`: The list of top-level quest components tracked in the log.
- **Methods:**
  - `+void addQuest(QuestComponent qc)`: Registers a quest or quest group in the log.
  - `+void removeQuest(QuestComponent qc)`: Removes a quest or quest group from the log.
  - `+void showAll()`: Prints the full quest log header and calls `showProgress("")` on each registered component, triggering recursive display for any groups.

---

## Main.java

This file contains the **Main** entry point, which demonstrates the composite pattern by building a nested quest hierarchy and simulating player progress.

```java
public class Main {
    public static void main(String[] args) {
        SimpleQuest findKey=new SimpleQuest("Find the Key",10);
        SimpleQuest unlockCell=new SimpleQuest("Unlock the Cell",15);
        SimpleQuest defeatGuard=new SimpleQuest("Defeat the Guard",20);
        SimpleQuest escortMayor=new SimpleQuest("Escort the Mayor to Safety",25);

        QuestGroup freeMayor=new QuestGroup("Free the Mayor",50);
        freeMayor.add(findKey);
        freeMayor.add(unlockCell);
        freeMayor.add(defeatGuard);

        QuestGroup mainQuestline=new QuestGroup("Main Questline",100);
        mainQuestline.add(freeMayor);
        mainQuestline.add(escortMayor);

        QuestLog log=new QuestLog();
        log.addQuest(mainQuestline);

        log.showAll();
        // ... player progresses, quests marked complete, rewards given
    }
}
```

- **Purpose:** Builds the full quest tree, registers it in the `QuestLog`, and simulates the player completing quests step by step.
- **Workflow:**
  1. Creates four `SimpleQuest` leaf nodes with individual XP rewards.
  2. Groups three of them into the `freeMayor` `QuestGroup`, then nests that group along with `escortMayor` into the `mainQuestline` `QuestGroup`.
  3. Registers `mainQuestline` in the `QuestLog` and calls `showAll()` to display the full tree.
  4. Marks individual quests complete via `markComplete()`, displaying progress at each stage.
  5. Calls `giveReward()` on each group once `isCompleted()` returns `true`.

---

## System Architecture

This system demonstrates the **Composite Pattern**. `QuestComponent` is the abstract component shared by both the leaf (`SimpleQuest`) and the composite (`QuestGroup`). `QuestGroup` can hold any number of `QuestComponent` children — including other `QuestGroup` instances — forming an arbitrarily deep tree. `QuestLog` and `Main` interact with the entire hierarchy through the single `QuestComponent` type.

### Class Relationships

```mermaid
classDiagram
    class QuestComponent {
        <<Abstract>>
        #String name
        +QuestComponent(String name)
        +void add(QuestComponent qc)
        +void remove(QuestComponent qc)
        +QuestComponent getChild(int i)
        +String getName()
        +void markComplete()
        +boolean isCompleted()
        +void showProgress(String indent)
        +void giveReward()
    }

    class SimpleQuest {
        -boolean completed
        -int xpReward
        +SimpleQuest(String name, int xpReward)
        +void markComplete()
        +boolean isCompleted()
        +void showProgress(String indent)
        +void giveReward()
    }

    class QuestGroup {
        -List~QuestComponent~ children
        -int xpBonus
        +QuestGroup(String name, int xpBonus)
        +void add(QuestComponent qc)
        +void remove(QuestComponent qc)
        +QuestComponent getChild(int i)
        +boolean isCompleted()
        +void showProgress(String indent)
        +void giveReward()
    }

    class QuestLog {
        -List~QuestComponent~ quests
        +void addQuest(QuestComponent qc)
        +void removeQuest(QuestComponent qc)
        +void showAll()
    }

    class Main {
        +void main(String[] args)
    }

    QuestComponent <|-- SimpleQuest
    QuestComponent <|-- QuestGroup
    QuestGroup o-- QuestComponent
    QuestLog --> QuestComponent
    Main ..> QuestLog
    Main ..> SimpleQuest
    Main ..> QuestGroup
```

- **QuestComponent** is the abstract base for all quest nodes, defining the full interface for both leaves and composites.
- **SimpleQuest** is the leaf — it cannot have children and directly implements completion and reward logic.
- **QuestGroup** is the composite — it holds a list of `QuestComponent` children and delegates `isCompleted()` and `showProgress()` recursively.
- The `o--` relationship on `QuestGroup` shows aggregation: a group owns its children, which are themselves `QuestComponent` instances.
- **QuestLog** acts as the player-facing registry, holding top-level components and triggering display.
- **Main** wires the entire hierarchy together and simulates gameplay progression.

---

## Data Flow

When the game runs, the following process occurs as the composite pattern enables recursive traversal of the quest tree.

```mermaid
flowchart TD
    Start[Main builds SimpleQuest leaf nodes]
    BuildGroups[Main nests quests into QuestGroup composites]
    Register[QuestLog registers the top-level QuestGroup]
    ShowAll[QuestLog calls showAll]
    ShowProgress[QuestComponent calls showProgress recursively]
    LeafDisplay[SimpleQuest prints its own status]
    GroupDisplay[QuestGroup prints status then recurses into children]
    PlayerProgress[Main calls markComplete on SimpleQuest nodes]
    CheckGroup[QuestGroup checks isCompleted across all children]
    GiveReward[Main calls giveReward on completed QuestGroups]

    Start --> BuildGroups
    BuildGroups --> Register
    Register --> ShowAll
    ShowAll --> ShowProgress
    ShowProgress --> LeafDisplay
    ShowProgress --> GroupDisplay
    GroupDisplay --> ShowProgress
    PlayerProgress --> CheckGroup
    CheckGroup --> GiveReward
```

- `Main` constructs the tree bottom-up: leaves first, then groups wrapping them.
- `showAll()` triggers a top-down recursive traversal — each `QuestGroup` delegates to its children, and each `SimpleQuest` prints its own line.
- As the player completes quests, `QuestGroup.isCompleted()` propagates up the tree automatically.
- Rewards are granted explicitly by `Main` once completion is confirmed at each group level.

---

## Key Classes Reference

| Class              | Location              | Responsibility                                                                               |
|--------------------|-----------------------|-----------------------------------------------------------------------------------------------|
| `QuestComponent`   | QuestComponent.java   | Abstract base defining the unified interface for all quest nodes (leaf and composite).       |
| `SimpleQuest`      | SimpleQuest.java      | Leaf node representing a single completable quest with an individual XP reward.              |
| `QuestGroup`       | QuestGroup.java       | Composite node holding child quest components and granting a bonus XP when fully complete.   |
| `QuestLog`         | QuestLog.java         | Top-level registry that stores and displays the player's active quest tree.                  |
| `Main`             | Main.java             | Entry point that builds the quest hierarchy, simulates progress, and triggers rewards.       |

---

## Summary

- This codebase applies the **Composite** design pattern, allowing individual quests and groups of quests to be treated uniformly through the shared `QuestComponent` base class.
- `SimpleQuest` acts as the **leaf** — it has no children, tracks its own completion state, and grants XP directly on `markComplete()`.
- `QuestGroup` acts as the **composite** — it delegates `isCompleted()` and `showProgress()` recursively to its children, and only grants its bonus XP when every child is complete.
- `QuestLog` and `Main` operate entirely on the `QuestComponent` type, never needing to distinguish between leaves and composites.
- This approach makes the quest tree infinitely nestable — a `QuestGroup` can contain other `QuestGroup` instances — with zero changes required in the client code.