package net.alchim31.maven.unitTests;

import net.alchim31.maven.questionTwo.StorageImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StorageImplTest {

    private StorageImpl storage;

    @BeforeEach
    void setUp() {
        assertDoesNotThrow(() -> storage = new StorageImpl());
    }

    @Test
    void testAddElement() {
        assertDoesNotThrow(() -> {
            storage.addElement("Apple");
            List<String> elements = getElementsViaReflection(storage);
            assertTrue(elements.contains("Apple"));
            assertEquals(1, elements.size());
        });
    }

    @Test
    void testRemoveElement() {
        assertDoesNotThrow(() -> {
            storage.addElement("Banana");
            storage.removeElement("Banana");
            List<String> elements = getElementsViaReflection(storage);
            assertFalse(elements.contains("Banana"));
            assertEquals(0, elements.size());
        });
    }

    @Test
    void testAddMultipleElements() {
        assertDoesNotThrow(() -> {
            storage.addElement("A");
            storage.addElement("B");
            storage.addElement("C");
            List<String> elements = getElementsViaReflection(storage);
            assertEquals(3, elements.size());
            assertTrue(elements.containsAll(List.of("A", "B", "C")));
        });
    }


    private List<String> getElementsViaReflection(StorageImpl storageImpl) {
        try {
            var field = StorageImpl.class.getDeclaredField("elements");
            field.setAccessible(true);
            return (List<String>) field.get(storageImpl);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Unable to access elements list", e);
        }
    }
}
