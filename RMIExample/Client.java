import java.rmi.Naming;

public class Client {
    public static void main(String[] args) {
        try {
            Hello obj = (Hello) Naming.lookup("rmi://localhost/Hello");
            System.out.println("Pesan dari server: " + obj.sayHello());
        } catch (Exception e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}
