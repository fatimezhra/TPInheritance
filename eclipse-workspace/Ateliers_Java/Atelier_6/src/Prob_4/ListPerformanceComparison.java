package Prob_4;

import java.util.*;

public class ListPerformanceComparison {

    private static final int SIZE = 100_000; // total elements
    private static final int OPERATIONS = 10_000; // random operations to test

    public static void main(String[] args) {

        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        System.out.println("---- Performance Comparison ----");

        System.out.println("---- Populate both lists ----");
        for (int i = 0; i < SIZE; i++) {
            // code here
            arrayList.add(i);
            // code here
            linkedList.add(i);
        }

        // 2️⃣ Random insertions and deletions
        testRandomInsertDelete(arrayList, "ArrayList");
        testRandomInsertDelete(linkedList, "LinkedList");

        // 3️⃣ Sequential insertions/deletions at beginning and end
        testSequentialInsertDelete(arrayList, "ArrayList");
        testSequentialInsertDelete(linkedList, "LinkedList");

        // 4️⃣ Random access test
        testRandomAccess(arrayList, "ArrayList");
        testRandomAccess(linkedList, "LinkedList");
    }

    // ------------------------------------------------------------

    private static void testRandomInsertDelete(List<Integer> list, String name) {
        Random random = new Random();
        long start = System.nanoTime();

        // insert your code here
        for (int i = 0; i < OPERATIONS; i++) {
            int index = random.nextInt(list.size());
            list.add(index, random.nextInt());
        }
        for (int i = 0; i < OPERATIONS; i++) {
            int index = random.nextInt(list.size());
            list.remove(index);
        }

        long end = System.nanoTime();
        System.out.printf("%s - Random insert/delete: %.3f ms%n",
                name, (end - start) / 1_000_000.0);
    }

    // ------------------------------------------------------------

    private static void testSequentialInsertDelete(List<Integer> list, String name) {
        long start = System.nanoTime();

        // Insertions at beginning and end

        // add your code here
        if (list instanceof LinkedList) {
            LinkedList<Integer> lList = (LinkedList<Integer>) list;
            for (int i = 0; i < OPERATIONS; i++) {
                lList.addFirst(i);
                lList.addLast(i);
            }
        } else if (list instanceof ArrayList) {
            ArrayList<Integer> aList = (ArrayList<Integer>) list;
            for (int i = 0; i < OPERATIONS; i++) {
                aList.add(0, i);
                aList.add(i);
            }
        }

        // Deletions at beginning and end

        // add your code here
        if (list instanceof LinkedList) {
            LinkedList<Integer> lList = (LinkedList<Integer>) list;
            for (int i = 0; i < OPERATIONS; i++) {
                lList.removeFirst();
                lList.removeLast();
            }
        } else if (list instanceof ArrayList) {
            ArrayList<Integer> aList = (ArrayList<Integer>) list;
            for (int i = 0; i < OPERATIONS; i++) {
                aList.remove(0);
                aList.remove(aList.size() - 1);
            }
        }

        long end = System.nanoTime();
        System.out.printf("%s - Sequential insert/delete (start/end): %.3f ms%n",
                name, (end - start) / 1_000_000.0);
    }

    // ------------------------------------------------------------

    private static void testRandomAccess(List<Integer> list, String name) {
        Random random = new Random();
        long start = System.nanoTime();

        long sum = 0;
        // sum of the all elements in the list
        // insert your code here
        for (int i = 0; i < OPERATIONS; i++) {
            int index = random.nextInt(list.size());
            sum += list.get(index);
        }

        long end = System.nanoTime();
        System.out.printf("%s - Random access (get): %.3f ms%n",
                name, (end - start) / 1_000_000.0);
    }
}
