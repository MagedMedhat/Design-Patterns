import java.util.Iterator;

public class InventoryManager {
    public void showInventory(String title,Inventory inventory){
        System.out.println("== "+title+" ==");
        Iterator<Item> it=inventory.createIterator();
        while (it.hasNext()) {
            Item item=it.next();
            System.out.println("• " +item);
        }
        System.out.println();
    }
}
