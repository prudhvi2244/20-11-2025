import java.sql.DriverManager;
import java.sql.Connection;

public class JdbcConnection {
    static Connection connect() {
        String url = "jdbc:mysql://localhost:3306/ems";
        String username = "root";
        String password = "12345678";
        Connection connection = null;
        // Establishing a connection to the database
        try {
            connection = DriverManager.getConnection(url, username, password);
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (connection != null) {
            System.out.println("Connection Success");
        } else {
            System.out.println("Connection Failed");
        }
        return connection;
    }
}