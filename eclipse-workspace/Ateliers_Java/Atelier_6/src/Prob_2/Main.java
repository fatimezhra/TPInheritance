package Prob_2;


public class Main {
    public static void main(String[] args) {
        Bank myBank = new Bank("National Java Bank");

        System.out.println("Adding customers...");
        myBank.addCustomer("Alice");
        myBank.addCustomer("Bob");
        myBank.addCustomer("Alice"); // Should not add duplicate

        System.out.println("\nAdding transactions...");
        // Alice transactions
        myBank.addCustomerTransaction("Fatimaezzahra", 3000.00); // Credit
        myBank.addCustomerTransaction("Fatimaezzahra", -205.50); // Debit
        myBank.addCustomerTransaction("Fatimaezzahra", 75.75); // Credit

        // Bob transactions
        myBank.addCustomerTransaction("Chaimaa", 900.00); // Credit
        myBank.addCustomerTransaction("Chaimaa", -2000.00); // Debit

        // Invalid customer transaction
        myBank.addCustomerTransaction("Nouhaila", 200.0); // Fails gracefully

        System.out.println("\nPrinting Statements...");
        System.out.println("-------------------------");
        myBank.printCustomerStatement("Fatimaezzahra");
        System.out.println("-------------------------");
        myBank.printCustomerStatement("Chaimaa");
        System.out.println("-------------------------");
        myBank.printCustomerStatement("Nouhaila"); // Fails gracefully
    }
}