import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {
    public static void main(String[] args){
        String url = "jdbc:mysql://127.0.0.1:3306/student_portal";
        String user = "root";
        String password = System.getenv("DB_PASSWORD");

        try (
                Connection conn = DriverManager.getConnection(url,user,password);
                Statement statement = conn.createStatement();
        ) {
            System.out.println("Connected to the database successfully!");

        } catch (SQLException e) {
            System.err.println("ERROR: " + e.getMessage());
        }
    }
}
