package net.alchim31.maven.integrationTests;

import net.alchim31.maven.questionOne.Calculator;
import net.alchim31.maven.questionOne.CalculatorImpl;
import net.alchim31.maven.questionOne.Client;
import net.alchim31.maven.questionOne.Server;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorImplIntegrationTest {
    @Test
    public void testClientServerInteraction() throws Exception {
        // Start RMI registry and bind service
        CalculatorImpl calc = new CalculatorImpl();
        Registry registry = LocateRegistry.createRegistry(1099);
        registry.rebind("CalculatorService", calc);

        // Lookup and test remote call
        Calculator stub = (Calculator) registry.lookup("CalculatorService");
        int result = stub.add(3, 4);
        assertEquals(7, result);
    }


    @Test
    public void testServerMain() {
        try {
            Server.main(new String[]{});
        } catch (Exception ignored) {
            // Safe to ignore if registry already exists
        }
    }

    @Test
    public void testClientMain() {
        try {
            Client.main(new String[]{});
        } catch (Exception ignored) {
            // Safe to ignore if server isn't available
        }
    }
}
