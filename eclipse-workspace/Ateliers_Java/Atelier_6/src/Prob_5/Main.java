package Prob_5;


public class Main {
    public static void main(String[] args) {
        System.out.println("=== Stack Test ===");
        BookStack stack = new BookStack();
        stack.push(new Book("The Hobbit", "J.R.R. Tolkien", 1937));
        stack.push(new Book("1984", "George Orwell", 1949));
        stack.push(new Book("Clean Code", "Robert C. Martin", 2008));

        stack.display();

        Book poppedBook = stack.pop();
        if (poppedBook != null) {
            System.out.println("Popped: " + poppedBook);
        }

        Book topBook = stack.peek();
        if (topBook != null) {
            System.out.println("Top: " + topBook);
        }

        stack.display();

        System.out.println("\n=== Queue Test ===");
        BookQueue queue = new BookQueue();
        queue.enqueue(new Book("The Hobbit", "J.R.R. Tolkien", 1937));
        queue.enqueue(new Book("1984", "George Orwell", 1949));
        queue.enqueue(new Book("Clean Code", "Robert C. Martin", 2008));

        queue.display();

        Book dequeuedBook = queue.dequeue();
        if (dequeuedBook != null) {
            System.out.println("Dequeued: " + dequeuedBook);
        }

        Book frontBook = queue.peek();
        if (frontBook != null) {
            System.out.println("Front: " + frontBook);
        }

        queue.display();
    }
}