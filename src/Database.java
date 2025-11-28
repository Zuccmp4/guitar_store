import java.sql.*;

public class Database {
    public static Connection connection;

    public static void connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost/guitar_shop?serverTimezone=EST"
            , "root", "JandA070205?");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
