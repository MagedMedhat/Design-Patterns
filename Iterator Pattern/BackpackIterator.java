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
