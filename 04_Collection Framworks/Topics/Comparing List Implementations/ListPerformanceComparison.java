// Topic: Comparing List Implementations

// Question:
// Compare ArrayList and LinkedList performance
// for insertion, indexed access and removal.

import java.util.ArrayList;
import java.util.LinkedList;

public class ListPerformanceComparison {

    public static void main(String[] args) {

        int size = 100000;

        ArrayList<Integer> arrayList = new ArrayList<>();
        LinkedList<Integer> linkedList = new LinkedList<>();

        // 1. Adding elements at the end

        long start = System.nanoTime();

        for (int i = 0; i < size; i++) {
            arrayList.add(i);
        }

        long arrayAddTime = System.nanoTime() - start;

        start = System.nanoTime();

        for (int i = 0; i < size; i++) {
            linkedList.add(i);
        }

        long linkedAddTime = System.nanoTime() - start;

        
        // 2. Accessing elements by index

        start = System.nanoTime();

        for (int i = 0; i < size; i++) {
            arrayList.get(i);
        }

        long arrayAccessTime = System.nanoTime() - start;

        start = System.nanoTime();

        for (int i = 0; i < size; i++) {
            linkedList.get(i);
        }

        long linkedAccessTime = System.nanoTime() - start;


        // 3. Removing elements from beginning

        start = System.nanoTime();

        while (!arrayList.isEmpty()) {
            arrayList.remove(0);
        }

        long arrayRemoveTime = System.nanoTime() - start;

        start = System.nanoTime();

        while (!linkedList.isEmpty()) {
            linkedList.removeFirst();
        }

        long linkedRemoveTime = System.nanoTime() - start;

        // Display results

        System.out.println("ArrayList Add: " + arrayAddTime + " ns");
        System.out.println("LinkedList Add: " + linkedAddTime + " ns");

        System.out.println("ArrayList Access: " + arrayAccessTime + " ns");
        System.out.println("LinkedList Access: " + linkedAccessTime + " ns");

        System.out.println("ArrayList Remove First: " + arrayRemoveTime + " ns");
        System.out.println("LinkedList Remove First: " + linkedRemoveTime + " ns");
    }
}

/*
Output:
Execution times will vary on every run and computer.

Expected complexity:

Operation                 ArrayList       LinkedList

Add at end                Amortized O(1)  O(1)
Access by index           O(1)            O(n)
Remove first element      O(n)            O(1)

Important:

1. ArrayList uses a dynamic array.
2. LinkedList uses a doubly linked list.
3. ArrayList indexed access is faster asymptotically.
4. LinkedList removal at the beginning is O(1).
5. Actual benchmark results depend on JVM warm-up,
   hardware, garbage collection and other factors.

For reliable Java benchmarking, use JMH rather than
a single System.nanoTime() comparison.
*/