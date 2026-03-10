import java.rmi.Naming;

public class InventoryServer {
    public static void main(String[] args) {
        try{
            InventoryImpl impl=new InventoryImpl();
            Naming.rebind("rmi://localhost/InventoryService", impl);
            System.out.println("[InventoryServer] InventoryService bound in RMI registry.");
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
