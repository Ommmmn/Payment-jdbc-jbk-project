package com.upi;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CustomerTransaction {

    public void withdraw(double amt, Customer c1, Customer c2, Connection con) throws SQLException {
        String sql = "UPDATE customer SET balance = balance - ? WHERE accNo = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, amt);
            ps.setInt(2, c1.getAccNo());
            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new SQLException("Withdraw failed: Account not found or insufficient funds.");
            }
            // Update local object balance
            c1.setBalance(c1.getBalance() - amt);
            System.out.println("Amount " + amt + " withdrawn from " + c1.getName());
        }
    }

    public void deposite(double amt, Customer c1, Customer c2, Connection con) throws SQLException {
        String sql = "UPDATE customer SET balance = balance + ? WHERE accNo = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, amt);
            ps.setInt(2, c2.getAccNo());
            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new SQLException("Deposit failed: Target account not found.");
            }
            // Update local object balance
            c2.setBalance(c2.getBalance() + amt);
            System.out.println("Amount " + amt + " deposited to " + c2.getName());
        }
    }

    public void transfer(double amt, Customer c1, Customer c2) {
        Connection con = null;
        try {
            con = DBUtil.getConnection();
            con.setAutoCommit(false); // Start transaction

            withdraw(amt, c1, c2, con);
            
            // Simulating a failure condition for testing if needed
            // if(true) throw new SQLException("Simulated Failure");

            deposite(amt, c1, c2, con);

            con.commit(); // Success
            System.out.println("Transaction Successful!");
            System.out.println("Final Balances -> " + c1.getName() + ": " + c1.getBalance() + ", " + c2.getName() + ": " + c2.getBalance());

        } catch (SQLException e) {
            System.err.println("Transaction Failed: " + e.getMessage());
            try {
                if (con != null) {
                    con.rollback(); // Rollback on failure
                    System.err.println("Balances rolled back. No changes made.");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            try {
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
