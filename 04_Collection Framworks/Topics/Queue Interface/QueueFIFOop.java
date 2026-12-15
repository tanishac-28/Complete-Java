/*
 * Topic: Queue Interface - FIFO Operations
 *
 * Question:
 * Simulate a customer service queue where customers
 * are served in the order they arrive.
 *
 * Important Notes:
 * - Queue follows FIFO order.
 * - First inserted element is removed first.
 * - LinkedList implements Queue.
 */

import java.util.Queue;
import java.util.LinkedList;

public class QueueFIFOop {

    public static void main(String[] args) {

        // 1. Creating Queue
        Queue<String> customers = new LinkedList<>();

        // 2. Adding customers
        customers.offer("Aman");
        customers.offer("Riya");
        customers.offer("Karan");
        customers.offer("Neha");

        System.out.println("Waiting Queue: " + customers);

        // 3. Serving customers
        System.out.println("Serving: " + customers.poll());
        System.out.println("Serving: " + customers.poll());

        // 4. Checking next customer
        System.out.println("Next Customer: " + customers.peek());

        // 5. Remaining customers
        System.out.println("Remaining Queue: " + customers);

        // 6. Serving remaining customers
        while (!customers.isEmpty()) {
            System.out.println("Serving: " + customers.poll());
        }

        // 7. Final Queue
        System.out.println("Final Queue: " + customers);
    }
}

/*
 * Expected Output:
 *
 * Waiting Queue: [Aman, Riya, Karan, Neha]
 * Serving: Aman
 * Serving: Riya
 * Next Customer: Karan
 * Remaining Queue: [Karan, Neha]
 * Serving: Karan
 * Serving: Neha
 * Final Queue: []
 *
 * Time Complexity:
 * offer() - O(1)
 * poll() - O(1)
 * peek() - O(1)
 * Full traversal - O(n)
 *
 * Space Complexity:
 * O(n)
 */