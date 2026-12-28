
//Statement ka use simple, static SQL queries execute karne ke liye hota hai.

import java.sql.*;

public class StatementDemo {

    public static void main(String[] args) throws SQLException {

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/jdbc_demo",
            "root",
            "your_password"
        );

        // Create Statement
        Statement st = con.createStatement();

        // Execute SQL query
        String sql = "SELECT * FROM students";

        ResultSet rs = st.executeQuery(sql);

        // Read records
        while (rs.next()) {

            System.out.println(rs.getInt("id"));
            System.out.println(rs.getString("name"));
        }

        rs.close();
        st.close();
        con.close();
    }
}