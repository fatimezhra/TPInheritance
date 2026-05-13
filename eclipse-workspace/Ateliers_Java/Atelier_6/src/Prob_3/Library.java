package Prob_3;


import java.util.ArrayList;

public class Library {
    private int capacity;
    private ArrayList<Document> documents;

    public Library(int capacity) {
        this.capacity = capacity;
        this.documents = new ArrayList<>();
    }

    public void displayDocuments() {
        System.out.println("Library Documents:");
        if (documents.isEmpty()) {
            System.out.println("  Library is empty.");
        } else {
            for (Document doc : documents) {
                System.out.println("  " + doc.toString());
            }
        }
    }

    public boolean add(Document doc) {
        if (documents.size() < capacity) {
            documents.add(doc);
            return true;
        }
        System.out.println("Cannot add document. Library is at maximum capacity (" + capacity + ").");
        return false;
    }

    public boolean delete(Document doc) {
        return documents.remove(doc);
    }

    public Document document(int numEnrg) {
        for (Document doc : documents) {
            if (doc.getNumEnreg() == numEnrg) {
                return doc;
            }
        }
        return null; // Not found
    }

    public void displayAuthors() {
        System.out.println("Authors in the library:");
        boolean foundAny = false;
        for (Document doc : documents) {
            if (doc instanceof Book) {
                Book book = (Book) doc;
                System.out.println("  " + book.getAuthor() + " (Author of: '" + book.getTitle() + "')");
                foundAny = true;
            }
        }
        if (!foundAny) {
            System.out.println("  No authored works found in the library.");
        }
    }
}