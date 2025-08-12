package net.alchim31.maven;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
public class CalculatorServer {
    public static void main(String[] args){
        try {
            Calculator calc = new CalculatorImplementation();
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("CalculatorService", calc);
            System.out.println("Calculator RMI Server ready.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
