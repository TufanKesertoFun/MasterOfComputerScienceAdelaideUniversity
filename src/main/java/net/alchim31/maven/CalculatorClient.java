package net.alchim31.maven;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
    public class CalculatorClient {
        public static void main(String[] args) {
            try {
                Registry registry = LocateRegistry.getRegistry("localhost", 1099);
                Calculator calc = (Calculator) registry.lookup("CalculatorService");

                calc.pushValue(10);
                calc.pushValue(20);
                calc.pushOperation("max");
                System.out.println("Popped: " + calc.pop());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

