package Student.database;
import java.sql.*;


public class DBConnection {

    private static final String url = "jdbc:mysql://localhost:3306/student_management";

    private static final String username = "root";

    private static final String password = "coderMT91268";

    public static Connection getConnection() throws SQLException {

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        return DriverManager.getConnection(url,username,password);
    }
    
}