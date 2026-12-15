/*
 * Topic: Queue Interface - remove() vs poll()
 *
 * Question:
 * Demonstrate remove() and poll() for removing
 * elements from a Queue, including empty Queue behaviour.
 *
 * Important Notes:
 * - remove() removes and returns the head element.
 * - poll() also removes and returns the head element.
 * - remove() throws NoSuchElementException if Queue is empty.
 * - poll() returns null if Queue is empty.
 */

import java.util.Queue;
import java.util.LinkedList;
import java.util.NoSuchElementException;

public class QueueRemovalMethods {

    public static void main(String[] args) {

        // 1. Creating Queue
        Queue<Integer> numbers = new LinkedList<>();

        // 2. Adding elements
        numbers.offer(10);
        numbers.offer(20);
        numbers.offer(30);

        System.out.println("Original Queue: " + numbers);

        // 3. Using remove()
        System.out.println("Remove: " + numbers.remove());

        // 4. Using poll()
        System.out.println("Poll: " + numbers.poll());

        // 5. Remaining Queue
        System.out.println("Remaining Queue: " + numbers);

        // 6. Clearing Queue
        numbers.clear();

        // 7. Testing poll()
        System.out.println("Empty Poll: " + numbers.poll());

        // 8. Testing remove()
        try {
            numbers.remove();
        } catch (NoSuchElementException e) {
            System.out.println("Remove failed: Queue is empty");
        }
    }
}

/*
 * Expected Output:
 *
 * Original Queue: [10, 20, 30]
 * Remove: 10
 * Poll: 20
 * Remaining Queue: [30]
 * Empty Poll: null
 * Remove failed: Queue is empty
 *
 * Time Complexity:
 * remove(), poll() - O(1) for LinkedList
 * clear() - O(n)
 *
 * Space Complexity:
 * O(n)
 */