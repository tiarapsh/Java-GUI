package backend;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestConnection {
   public static void main(String[] args) {
        Connection conn = getConnection();
        if (conn != null) {
            System.out.println("Connection SUCCESSFUL!");
        } else {
            System.out.println("Connection FAILED!");
        }
    }

    public static Connection getConnection() {
        String url = "jdbc:postgresql://localhost:5432/db_gym";
        String user = "postgres";
        String pass = "tiara";

        try {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            System.out.println("Connection failed: " + e.getMessage());
            return null;
        }
    }
}
