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
