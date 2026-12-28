
// Stored procedures execute karne ke liye CallableStatement use hota hai.

import java.sql.*;

public class CallableDemo {

    public static void main(String[] args) throws SQLException {

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/jdbc_demo",
            "root",
            "your_password"
        );

        // Call stored procedure
        CallableStatement cs =
            con.prepareCall("{CALL getStudents()}");

        ResultSet rs = cs.executeQuery();

        while (rs.next()) {

            System.out.println(
                rs.getString("name")
            );
        }

        rs.close();
        cs.close();
        con.close();
    }
}