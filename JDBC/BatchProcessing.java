// Suppose tumhe 10,000 students ka data insert karna hai.
// Agar individually 10,000 queries execute karoge toh network round trips zyada ho sakte hain.
// Batch processing multiple SQL operations ko batch mein execute karne ki facility deti hai.

import java.sql.*;

public class BatchProcessing {

    public static void main(String[] args) throws SQLException {

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/jdbc_demo",
            "root",
            "your_password"
        );

        String sql =
            "INSERT INTO students(name,email,age) VALUES(?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        // First student
        ps.setString(1, "Aman");
        ps.setString(2, "aman@gmail.com");
        ps.setInt(3, 21);
        ps.addBatch();

        // Second student
        ps.setString(1, "Rahul");
        ps.setString(2, "rahul@gmail.com");
        ps.setInt(3, 22);
        ps.addBatch();

        // Execute batch
        int[] result = ps.executeBatch();

        System.out.println("Batch executed");

        ps.close();
        con.close();
    }
}