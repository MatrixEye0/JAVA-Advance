import java.sql.*;

public class TransactionDemo {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/jdbc_demo";

        try (Connection con = DriverManager.getConnection(
                url, "root", "your_password")) {

            // Disable automatic commit
            con.setAutoCommit(false);

            try {

                // Deduct money from A
                PreparedStatement debit = con.prepareStatement(
                    "UPDATE accounts SET balance = balance - ? WHERE id = ?"
                );

                debit.setDouble(1, 2000);
                debit.setInt(2, 1);

                int debitRows = debit.executeUpdate();

                if (debitRows != 1) {
                    throw new SQLException("Debit failed");
                }

                // Add money to B
                PreparedStatement credit = con.prepareStatement(
                    "UPDATE accounts SET balance = balance + ? WHERE id = ?"
                );

                credit.setDouble(1, 2000);
                credit.setInt(2, 2);

                int creditRows = credit.executeUpdate();

                if (creditRows != 1) {
                    throw new SQLException("Credit failed");
                }

                // Both operations successful
                con.commit();

                System.out.println("Transaction Successful");

            } catch (SQLException e) {

                // Undo all operations
                con.rollback();

                System.out.println("Transaction Failed");
                e.printStackTrace();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}