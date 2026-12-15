/*
 * Topic: PriorityQueue - Custom Comparator
 *
 * Question:
 * Demonstrate ascending and descending priority ordering
 * using Comparator in PriorityQueue.
 *
 * Important Notes:
 * 1. Default PriorityQueue uses natural ordering.
 * 2. Comparator changes the priority ordering.
 * 3. Comparator.reverseOrder() creates max-first ordering.
 * 4. PriorityQueue does not guarantee sorted iteration.
 */

import java.util.PriorityQueue;
import java.util.Comparator;

public class PriorityQueueComparator {

    public static void main(String[] args) {

        // 1. Creating ascending PriorityQueue
        PriorityQueue<Integer> ascendingQueue = new PriorityQueue<>();

        // 2. Adding elements
        ascendingQueue.offer(40);
        ascendingQueue.offer(10);
        ascendingQueue.offer(30);
        ascendingQueue.offer(20);

        // 3. Removing in ascending order
        System.out.print("Ascending Order: ");

        while (!ascendingQueue.isEmpty()) {
            System.out.print(ascendingQueue.poll() + " ");
        }

        // 4. Creating descending PriorityQueue
        PriorityQueue<Integer> descendingQueue =
                new PriorityQueue<>(Comparator.reverseOrder());

        // 5. Adding elements
        descendingQueue.offer(40);
        descendingQueue.offer(10);
        descendingQueue.offer(30);
        descendingQueue.offer(20);

        // 6. Removing in descending order
        System.out.print("\nDescending Order: ");

        while (!descendingQueue.isEmpty()) {
            System.out.print(descendingQueue.poll() + " ");
        }
    }
}

/*
 * Expected Output:

Ascending Order: 10 20 30 40
Descending Order: 40 30 20 10

Time Complexity:
- offer(): O(log n)
- poll(): O(log n)
- peek(): O(1)

Space Complexity: O(n)
*/