import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BackpackInventory implements Inventory {

     private final Item[] items;
    private int count=0;
    private final int maxWeight;
    private int currentWeight=0;

    public BackpackInventory(int capacity,int maxWeight){
        this.items=new Item[capacity];
        this.maxWeight=maxWeight;
    }

    public void addItem(Item item){
        if(count>=items.length){
            System.out.println("Backpack is full! Cannot add: "+item.getName());
            return;
        }
        if(currentWeight+item.getWeight()>maxWeight){
            System.out.println("Backpack is too heavy! Cannot add: "+item.getName());
            return;
        }
        items[count++]=item;
        currentWeight+=item.getWeight();
    }

    @Override
    public Iterator<Item> createIterator(){
        return new BackpackIterator(items);
    }
}
