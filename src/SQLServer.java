import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;

public class SQLServer implements SQLService {
    private DBHelper db;
    public SQLServer() throws Exception{
        db = new DBHelper();
    }

    @Override
    public void addUser(String name){
        try{
            db.addUser(name);
            System.out.println("Додано користувача"+ name);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public List<String>getUsers(){
        try{
            return db.getUsers();
        }catch (Exception e){
            e.printStackTrace();
            return List.of();
        }
    }

    public static void main(String[] args){
        try{
            SQLServer server = new SQLServer();
            SQLService service = (SQLService) UnicastRemoteObject.exportObject(server,0);
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("SQLService",service);
            System.out.println("Сервер RMI запущено!");
        }catch (Exception e){
            e.printStackTrace();
        }
    }


}
