package Prob_3;

public class Main {
    public static void main(String[] args) {
        // Initialize Library with a capacity of 5
        Library library = new Library(5);

        System.out.println("Adding documents...");
        library.add(new Novel("The Great Gatsby", "F. Scott Fitzgerald", 180, 15.99));
        library.add(new Magazine("National Geographic", "October", 2023));
        library.add(new Textbook("Java 101", "John Doe", 450, "Beginner Level"));

        System.out.println("\n--- All Documents ---");
        library.displayDocuments();

        System.out.println("\n--- All Authors ---");
        library.displayAuthors();

        System.out.println("\n--- Deleting Document (National Geographic) ---");
        // Magazine was the second document added (numEnreg = 2)
        Document docToDelete = library.document(2);
        if (docToDelete != null) {
            library.delete(docToDelete);
            System.out.println("Success! Document deleted.");
        }

        System.out.println("\n--- Final Documents ---");
        library.displayDocuments();
    }
}