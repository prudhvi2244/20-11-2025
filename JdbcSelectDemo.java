import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

class JdbcSelectDemo {
    public static void main(String[] args) {
        Connection connection = JdbcConnection.connect();
        Statement statement = null;
        ResultSet resultSet = null;

        try {
            statement = connection.createStatement();
            resultSet = statement.executeQuery("select * from employee");
            while (resultSet.next()) {
                System.out.println("ID: " + resultSet.getString(1) + ", Name: " + resultSet.getString(2) + ", Salary: " + resultSet.getDouble(3));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}