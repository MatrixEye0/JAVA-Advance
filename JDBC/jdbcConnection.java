import java.sql.*;

public class jdbcConnection {

    public static void main(String[] args) {

        // Database URL
        String url = "jdbc:mysql://localhost:3306/jdbc_demo";

        // Database username
        String username = "root";

        // Database password
        String password = "your_password";

        try {

            // Establish database connection
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            // Close connection
            con.close();

        } catch (SQLException e) {

            // Handle database exception
            e.printStackTrace();
        }
    }
}