import java.sql.Connection;
import java.sql.Statement;

class JdbcDemo1 {
    public static void main(String[] args) {

        Connection connection=JdbcConnection.connect();
        Statement statement = null;
        int result=0;
        try{
            statement = connection.createStatement();
            result=statement.executeUpdate("insert into employee values(102,'Pranav',50000)");
        }
        catch(Exception e){
            e.printStackTrace();    
        }
        if(result>0){
            System.out.println("Record Inserted Successfully");
        }
        else{
            System.out.println("Insertion Failed");
        }

    }
}