package net.alchim31.maven.integrationTests;
import net.alchim31.maven.questionTwo.Client;
import net.alchim31.maven.questionTwo.Server;
import net.alchim31.maven.questionTwo.Storage;
import net.alchim31.maven.questionTwo.StorageImpl;
import org.junit.jupiter.api.Test;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;


public class StorageImplIntegrationTest {
    @Test
    public void testServerMain() {
        try {
            Server.main(new String[]{});
        } catch (Exception ignored) {

        }
    }

    @Test
    public void testClientMain() {
        try {
            Client.main(new String[]{});
        } catch (Exception ignored) {

        }
    }

    @Test
    public void testStorageServiceOverRMI() throws Exception {
        // Use a different port to avoid conflict
        int port = 2099;
        StorageImpl storage = new StorageImpl();

        Registry registry;
        try {
            registry = LocateRegistry.createRegistry(port);
        } catch (Exception e) {
            registry = LocateRegistry.getRegistry(port);
        }

        registry.rebind("StorageTest", storage);

        Storage stub = (Storage) registry.lookup("StorageTest");
        assertDoesNotThrow(() -> stub.addElement("test123"));
        assertDoesNotThrow(() -> stub.removeElement("test123"));
    }
}
