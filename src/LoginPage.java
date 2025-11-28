import java.sql.*;

public class LoginPage {
    public static void main(String[] args) {

        Database.connect();
        autoCloseDB();

    }

    public static void autoCloseDB() {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try { Database.connection.close(); System.out.println("Application closed - Database connection" +
                    " has been closed"); } catch (SQLException e) { throw new RuntimeException(e); }
            }, "Shutdown-Thread"));

        }
    }
