import java.rmi.Naming;
import java.util.List;

public class InventoryClient {
    public static void main(String[] args) {
        try{
            System.out.println("[Client] Looking up remote InventoryService...");
            InventoryRemote inv=(InventoryRemote) Naming.lookup("rmi://localhost/InventoryService");
        

            String pid="player1";
            inv.addItem(pid, "Sword of Dawn");
            inv.addItem(pid, "Potion x3");

            List<String> items=inv.listItems(pid);
            System.out.println("Items for "+pid+": "+items);
            
            
            inv.removeItem(pid, "Potion x3");
            System.out.println("After removal: "+inv.listItems(pid));
        }
        catch(Exception e){
            e.printStackTrace();
        }

    }
}
