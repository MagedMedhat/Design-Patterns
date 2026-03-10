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
