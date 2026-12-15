/*
 * Topic: PriorityQueue - Null Handling
 *
 * Question:
 * Demonstrate null insertion behaviour in PriorityQueue
 * using offer() and add().
 *
 * Important Notes:
 * 1. PriorityQueue does not allow null elements.
 * 2. offer(null) throws NullPointerException.
 * 3. add(null) also throws NullPointerException.
 * 4. Empty PriorityQueue peek() and poll() return null.
 */

import java.util.PriorityQueue;

public class PriorityQueueNullHandling {

    public static void main(String[] args) {

        // 1. Creating PriorityQueue
        PriorityQueue<Integer> queue = new PriorityQueue<>();

        // 2. Adding valid elements
        queue.offer(10);
        queue.offer(20);

        // 3. Checking offer with null
        try {
            queue.offer(null);
        } catch (NullPointerException e) {
            System.out.println("offer(null): " +
                    e.getClass().getSimpleName());
        }

        // 4. Checking add with null
        try {
            queue.add(null);
        } catch (NullPointerException e) {
            System.out.println("add(null): " +
                    e.getClass().getSimpleName());
        }

        // 5. Displaying Queue
        System.out.println("Queue: " + queue);

        // 6. Removing all elements
        queue.clear();

        // 7. Checking empty Queue
        System.out.println("Empty peek(): " + queue.peek());
        System.out.println("Empty poll(): " + queue.poll());
    }
}

/*
 * Expected Output:

offer(null): NullPointerException
add(null): NullPointerException
Queue: [10, 20]
Empty peek(): null
Empty poll(): null

Time Complexity:
- offer(): O(log n)
- add(): O(log n)
- peek(): O(1)
- poll(): O(log n)
- clear(): O(n)

Space Complexity: O(n)
*/