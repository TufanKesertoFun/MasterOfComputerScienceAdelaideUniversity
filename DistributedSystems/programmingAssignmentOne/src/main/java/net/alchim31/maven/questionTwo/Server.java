package net.alchim31.maven.questionTwo;
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Server {
    public static void main(String[] args){
        try {
            LocateRegistry.createRegistry(1099);
            Storage service = new StorageImpl();
            Naming.rebind("Storage", service);
            System.out.println("Server is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}