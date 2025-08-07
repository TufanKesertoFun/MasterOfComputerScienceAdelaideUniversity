package net.alchim31.maven.questionTwo;
import java.rmi.Naming;

public class Client {
    public static void main(String[] args){
        try {
            Storage storageService = (Storage) Naming.lookup("rmi://localhost/Storage");
            storageService.addElement("hello");
            storageService.addElement("world");
            storageService.removeElement("hello");
            storageService.removeElement("world");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
