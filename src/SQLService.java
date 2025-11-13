import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

interface SQLService extends Remote {
    void addUser(String name) throws RemoteException;
    List<String> getUsers()throws RemoteException;
}
