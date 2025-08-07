package net.alchim31.maven.unitTests;

import net.alchim31.maven.questionOne.CalculatorImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.rmi.RemoteException;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorImplTest {

    private CalculatorImpl calculator;

    @BeforeEach
    public void setUp() throws RemoteException {
        calculator = new CalculatorImpl();
    }

    @Test
    public void testAddPositiveNumbers() throws RemoteException {
        int result = calculator.add(10, 20);
        assertEquals(30, result);
    }

    @Test
    public void testAddNegativeNumbers() throws RemoteException {
        int result = calculator.add(-5, -15);
        assertEquals(-20, result);
    }

    @Test
    public void testAddPositiveAndNegativeNumbers() throws RemoteException {
        int result = calculator.add(-10, 25);
        assertEquals(15, result);
    }

    @Test
    public void testAddWithZero() throws RemoteException {
        int result = calculator.add(0, 100);
        assertEquals(100, result);
    }

    @Test
    public void testAddZeros() throws RemoteException {
        int result = calculator.add(0, 0);
        assertEquals(0, result);
    }
}
