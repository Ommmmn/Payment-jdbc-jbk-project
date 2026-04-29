package com.upi;

public class Main {
    public static void main(String[] args) {
        // Initializing customer objects with the data from the prompt
        Customer c1 = new Customer(101, "Customer 1", 3000.0);
        Customer c2 = new Customer(102, "Customer 2", 1500.0);

        System.out.println("Before Transaction:");
        System.out.println(c1);
        System.out.println(c2);
        System.out.println("-------------------------------------------");

        CustomerTransaction transaction = new CustomerTransaction();
        
        // c1 sends 1000 to c2
        double transferAmount = 1000.0;
        System.out.println("Initiating transfer of " + transferAmount + " from " + c1.getName() + " to " + c2.getName() + "...");
        
        transaction.transfer(transferAmount, c1, c2);

        System.out.println("-------------------------------------------");
        System.out.println("After Transaction Status:");
        System.out.println(c1);
        System.out.println(c2);
    }
}
