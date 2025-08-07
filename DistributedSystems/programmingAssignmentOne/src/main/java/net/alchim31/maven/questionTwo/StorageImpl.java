package net.alchim31.maven.questionTwo;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;


public class StorageImpl extends UnicastRemoteObject implements Storage {
    private final List<String> elements;

    public StorageImpl() throws RemoteException {
        elements = new ArrayList<>();
    }

    @Override
    public synchronized  void addElement(String element) throws RemoteException {
        elements.add(element);
        System.out.println("Element added: " + element);
        System.out.println("Current elements: " + elements);
    }

    @Override public synchronized  void removeElement(String element) throws RemoteException {
        elements.remove(element);
        System.out.println("Element added: " + element);
        System.out.println("Current elements: " + elements);
    }
}
