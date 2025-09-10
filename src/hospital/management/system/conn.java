package hospital.management.system;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conn {

    Connection connection;
    Statement statement;


    public conn(){
        try{
            connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital_management_system","root","deepu2005");
            statement = connection.createStatement();

        }catch(Exception e){
            e.printStackTrace();
        }

    }
}
