# Payment-jdbc-jbk-project

This is a JDBC-based UPI transaction project. It demonstrates how to perform atomic money transfers between customer accounts using Java and JDBC transactions.

## Features
- Atomic transactions (Withdraw and Deposit)
- Balance consistency check
- Rollback support on failure

## Classes
- `Customer.java`: Model for customer data.
- `CustomerTransaction.java`: Handles withdraw/deposit logic.
- `DBUtil.java`: Database connection utility.
- `SetupDB.java`: Initializes database and seed data.
- `Main.java`: Test execution class.

## Setup
1. Create a MySQL database named `upi_db`.
2. Run `SetupDB.java`.
3. Run `Main.java`.
