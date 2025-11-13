import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;




public class SQLClient {
    public static void main(String[]args){
        try{
            Registry registry = LocateRegistry.getRegistry("localhost",1099);
            SQLService service = (SQLService) registry.lookup("SQLService");

            service.addUser("Anna");
            service.addUser("Oleg");

            List<String> users = service.getUsers();
            System.out.println("Користувачі у бд");
            users.forEach(System.out::println);
        }catch (Exception e){
                e.printStackTrace();
        }
    }
}
