import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InventoryImpl extends UnicastRemoteObject implements InventoryRemote {
    private final Map<String,List<String>> store=new HashMap<>();

    protected InventoryImpl()throws RemoteException{
        super();
        System.out.println("[InventoryServer] InventoryImpl created");
    }

    @Override
    public synchronized List<String> listItems(String playerId) throws RemoteException{
        return new ArrayList<>(store.getOrDefault(playerId, Collections.emptyList()));
    }

    @Override
    public synchronized void addItem(String playerId,String item) throws RemoteException{
        store.computeIfAbsent(playerId, k->new ArrayList<>()).add(item);
        System.out.println("[Inventory] Added "+item+" to "+playerId);
    }

    @Override
    public synchronized void removeItem(String playerId,String item)throws RemoteException{
        List<String> items=store.get(playerId);
        if(items!=null){
            items.remove(item);
            System.out.println("[Inventory] Removed "+item+" from "+playerId);
        }
    }
}
