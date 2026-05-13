package Prob_2;


import java.util.ArrayList;

public class Bank {
    private String name;
    private ArrayList<Customer> customers;

    public Bank(String name) {
        this.name = name;
        this.customers = new ArrayList<>();
    }

    // Add a new customer, if they're not yet already in the list
    public boolean addCustomer(String customerName) {
        if (findCustomer(customerName) == null) {
            customers.add(new Customer(customerName));
            return true;
        }
        return false;
    }

    // Allow a customer to add a transaction to an existing Customer
    public boolean addCustomerTransaction(String customerName, double amount) {
        Customer existingCustomer = findCustomer(customerName);
        if (existingCustomer != null) {
            existingCustomer.addTransaction(amount);
            return true;
        }
        return false;
    }

    // Helper method to find a customer by name
    private Customer findCustomer(String customerName) {
        for (Customer c : customers) {
            if (c.getName().equals(customerName)) {
                return c;
            }
        }
        return null; // Not found
    }

    // Print a statement that includes the customer name, and the transaction
    // amounts using unboxing
    public boolean printCustomerStatement(String customerName) {
        Customer existingCustomer = findCustomer(customerName);
        if (existingCustomer != null) {
            System.out.println("Statement for customer: " + existingCustomer.getName());
            ArrayList<Double> transactions = existingCustomer.getTransactions();

            if (transactions.isEmpty()) {
                System.out.println("  No transactions found.");
            } else {
                for (int i = 0; i < transactions.size(); i++) {
                    // This method explicitly requires using *unboxing*
                    // transactions.get(i) returns a Double object. DoubleObject.doubleValue() or
                    // implicit assignment unboxes it.
                    double unboxedAmount = transactions.get(i); // Implicit unboxing here
                    System.out.println("  Transaction " + (i + 1) + ": " +
                            (unboxedAmount >= 0 ? "Credit " : "Debit ") +
                            String.format("$%.2f", Math.abs(unboxedAmount)));
                }
            }
            return true;
        }

        System.out.println("Customer " + customerName + " not found.");
        return false;
    }
}