import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DBHelper {
    private Connection connection;

    public DBHelper() throws Exception{
        connection = DriverManager.getConnection("jdbc:sqlite:D:\\databases\\users.db");
        initTable();
    }

    private void initTable() throws SQLException{
        String sql = "CREATE TABLE IF NOT EXISTS users (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT)";
        try(Statement stmt = connection.createStatement()){
            stmt.execute(sql);
        }
    }

    public void addUser(String name) throws SQLException{
        String sql = "INSERT INTO users(name) VALUES(?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setString(1,name);
            ps.executeUpdate();
        }
    }

    public List<String> getUsers() throws SQLException{
        List<String> users =  new ArrayList<>();
        String sql = "SELECT name FROM users";
        try(Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql)){
                while (rs.next()){
                    users.add(rs.getString("name"));
                }
            }
        return users;
    }

}

