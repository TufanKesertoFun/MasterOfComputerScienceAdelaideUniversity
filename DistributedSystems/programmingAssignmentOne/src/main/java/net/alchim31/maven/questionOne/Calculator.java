package net.alchim31.maven.questionOne;
import java.rmi.Remote;
import java.rmi.RemoteException;
public interface Calculator extends Remote {
    int add(int a, int b) throws RemoteException;
}