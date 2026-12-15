/*
 * Topic: Queue Interface - add() vs offer()
 *
 * Question:
 * Demonstrate add() and offer() using LinkedList
 * and a bounded ArrayBlockingQueue.
 *
 * Important Notes:
 * - add() throws IllegalStateException if insertion fails.
 * - offer() returns false if insertion fails.
 * - LinkedList is unbounded and accepts null.
 * - ArrayBlockingQueue has a fixed capacity and rejects null.
 */

import java.util.Queue;
import java.util.LinkedList;
import java.util.concurrent.ArrayBlockingQueue;

public class QueueInsertionMethods {

    public static void main(String[] args) {

        // 1. Creating LinkedList Queue
        Queue<Integer> numbers = new LinkedList<>();

        // 2. Using add()
        System.out.println("Add 10: " + numbers.add(10));

        // 3. Using offer()
        System.out.println("Offer 20: " + numbers.offer(20));

        System.out.println("LinkedList Queue: " + numbers);

        // 4. Creating bounded Queue
        Queue<Integer> boundedQueue = new ArrayBlockingQueue<>(2);

        // 5. Filling Queue
        boundedQueue.add(100);
        boundedQueue.offer(200);

        System.out.println("Bounded Queue: " + boundedQueue);

        // 6. Testing offer()
        System.out.println("Offer 300: " + boundedQueue.offer(300));

        // 7. Testing add()
        try {
            boundedQueue.add(300);
        } catch (IllegalStateException e) {
            System.out.println("Add failed: Queue is full");
        }

        // 8. Final Queue
        System.out.println("Final Queue: " + boundedQueue);
    }
}

/*
 * Expected Output:
 *
 * Add 10: true
 * Offer 20: true
 * LinkedList Queue: [10, 20]
 * Bounded Queue: [100, 200]
 * Offer 300: false
 * Add failed: Queue is full
 * Final Queue: [100, 200]
 *
 * Time Complexity:
 * LinkedList add(), offer() - O(1)
 * ArrayBlockingQueue add(), offer() - O(1)
 *
 * Space Complexity:
 * O(n)
 */