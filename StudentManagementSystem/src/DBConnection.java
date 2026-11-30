import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Database details
    private static final String URL =
        "jdbc:mysql://localhost:3306/college_db";

    private static final String USER = "root";

    private static final String PASSWORD = "your_password";

    // Connection method
    public static Connection getConnection() throws SQLException {

        Connection con = DriverManager.getConnection(
            URL, USER, PASSWORD
        );

        return con;
    }
}