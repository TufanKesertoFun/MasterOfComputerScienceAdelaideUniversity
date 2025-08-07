package net.alchim31.maven.questionTwo;
import java.rmi.Remote;
import java.rmi.RemoteException;


public interface Storage extends Remote {
    void addElement(String element) throws RemoteException;
    void removeElement(String element) throws RemoteException;
}
