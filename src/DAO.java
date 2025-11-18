import java.sql.Connection;
import java.sql.DriverManager;

public class DAO {
    public static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/receitas?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "";
        return DriverManager.getConnection(url, user, password);
    }
}
