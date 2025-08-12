package net.alchim31.maven;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.*;

public class CalculatorImplementation extends UnicastRemoteObject implements Calculator {
    private final Stack<Integer> stack = new Stack<>();

    public CalculatorImplementation() throws RemoteException {}

    public synchronized void pushValue(int val) { stack.push(val); }

    public synchronized void pushOperation(String operator) {
        if (stack.isEmpty()) return;
        int result = 0;
        List<Integer> values = new ArrayList<>(stack);
        stack.clear();
        switch (operator) {
            case "min": result = values.stream().min(Integer::compare).orElse(0); break;
            case "max": result = values.stream().max(Integer::compare).orElse(0); break;
            case "lcm": result = values.stream().reduce(1, this::lcm); break;
            case "gcd": result = values.stream().reduce(values.get(0), this::gcd); break;
        }
        stack.push(result);
    }

    public synchronized int pop() { return stack.pop(); }

    public synchronized boolean isEmpty() { return stack.isEmpty(); }

    public synchronized int delayPop(int millis) {
        try { Thread.sleep(millis); } catch (InterruptedException ignored) {}
        return pop();
    }

    private int gcd(int a, int b) { return b == 0 ? a : gcd(b, a % b); }
    private int lcm(int a, int b) { return a * (b / gcd(a, b)); }
}
