package com.upi;

import java.sql.Connection;
import java.sql.Statement;

public class SetupDB {
    public static void main(String[] args) {
        try (Connection con = DBUtil.getConnection();
             Statement stmt = con.createStatement()) {
            
            // Create table
            stmt.execute("CREATE TABLE IF NOT EXISTS customer (" +
                         "accNo INT PRIMARY KEY, " +
                         "name VARCHAR(50), " +
                         "balance DOUBLE)");
            
            // Clear old data
            stmt.execute("DELETE FROM customer");
            
            // Insert initial data
            stmt.execute("INSERT INTO customer VALUES (101, 'Customer 1', 3000.0)");
            stmt.execute("INSERT INTO customer VALUES (102, 'Customer 2', 1500.0)");
            
            System.out.println("Database setup completed successfully.");
            
        } catch (Exception e) {
            System.err.println("Error setting up database: " + e.getMessage());
            System.err.println("Make sure you have a MySQL database named 'upi_db' and the driver in classpath.");
        }
    }
}
