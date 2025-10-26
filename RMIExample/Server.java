import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Server {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099); // port default RMI
            HelloImpl obj = new HelloImpl();
            Naming.rebind("rmi://localhost/Hello", obj);
            System.out.println("Server RMI siap dan berjalan...");
        } catch (Exception e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}
