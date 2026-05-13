package Prob_2;


import java.util.ArrayList;

public class Customer {
    private String name;
    private ArrayList<Double> transactions;

    public Customer(String name) {
        this.name = name;
        this.transactions = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public ArrayList<Double> getTransactions() {
        return transactions;
    }

    // A positive amount represents a credit, a negative amount represents a debit.
    public void addTransaction(double amount) {
        transactions.add(Double.valueOf(amount));
    }
}
