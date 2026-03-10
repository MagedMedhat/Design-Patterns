import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface InventoryRemote extends Remote {
    List<String> listItems(String playerId)throws RemoteException;
    void addItem(String playerId,String item)throws RemoteException;
    void removeItem(String playerId,String item)throws RemoteException;
}
