package malaika;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DBConnectivity {
    private static final String DB_URL = "jdbc:sqlserver://DESKTOP-KU8HO0Q\\LAST;databaseName=cafeteria;user=sa;password=malaika00;encrypt=false;";

    public static Connection connect() {
        try {
            Connection conn = DriverManager.getConnection(DB_URL);
            System.out.println("Connected to the database successfully!");
            return conn;
        } catch (SQLException e) { // Catch SQLException instead of generic Exception
            e.printStackTrace();
            return null;
        }
    }

    public static void insertBill(
            int customerId,
            String beverageName,
            String beverageQuantities,
            String breakfastName,
            String breakfastQuantities,
            String lunchName,
            String lunchQuantities,
            String snacksName,
            String snacksQuantities,
            int bill,
            int tax,
            int finalBill
    ) {
        try (Connection conn = connect()) { // Use try-with-resources for closing connection automatically
            if (conn != null) {
                // SQL query to insert data into BillData table
                String sql = "INSERT INTO BillData (CustomerId, BeverageName, BeverageQty, BreakfastName, BreakfastQty, LunchName, LunchQty, SnacksName, SnacksQty, Bill, Tax, FinalBill) " +
                             "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setInt(1, customerId);
                    stmt.setString(2, beverageName != null ? beverageName : ""); // Set beverage names
                    stmt.setString(3, beverageQuantities != null ? beverageQuantities : ""); // Set beverage quantities
                    stmt.setString(4, breakfastName != null ? breakfastName : ""); // Set breakfast names
                    stmt.setString(5, breakfastQuantities != null ? breakfastQuantities : ""); // Set breakfast quantities
                    stmt.setString(6, lunchName != null ? lunchName : ""); // Set lunch names
                    stmt.setString(7, lunchQuantities != null ? lunchQuantities : ""); // Set lunch quantities
                    stmt.setString(8, snacksName != null ? snacksName : ""); // Set snacks names
                    stmt.setString(9, snacksQuantities != null ? snacksQuantities : ""); // Set snacks quantities
                    stmt.setInt(10, bill); // Set total bill amount
                    stmt.setInt(11, tax); // Set tax amount
                    stmt.setInt(12, finalBill); // Set final bill amount

                    // Execute the update to insert the data
                    int rowsInserted = stmt.executeUpdate();
                    if (rowsInserted > 0) {
                        System.out.println("Bill record inserted successfully!");
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        } catch (SQLException e) { // Catch SQLException for connection issues
            e.printStackTrace();
        }
    }
}
