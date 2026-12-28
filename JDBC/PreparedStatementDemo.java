// PreparedStatement ka use parameterized SQL queries execute karne ke liye hota hai.

// Advantages:
// - SQL Injection se protection.
// - Parameters easily pass kar sakte hain.
// - Repeated executions mein performance benefits ho sakte hain.
// - Cleaner and maintainable code.
//PreparedStatement separates SQL code from parameter values.

import java.sql.*;

public class PreparedStatementDemo {

    public static void main(String[] args) throws SQLException {

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/jdbc_demo",
            "root",
            "your_password"
        );

        // ? is a placeholder
        String sql = "INSERT INTO students(name,email,age) VALUES(?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        // Set parameter values
        ps.setString(1, "Jagjit");
        ps.setString(2, "jagjit@gmail.com");
        ps.setInt(3, 22);

        // Execute insert query
        int rows = ps.executeUpdate();

        System.out.println(rows + " row inserted");

        ps.close();
        con.close();
    }
}