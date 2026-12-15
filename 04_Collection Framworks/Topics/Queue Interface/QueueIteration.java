/*
 * Topic: Queue Interface - Iteration
 *
 * Question:
 * Demonstrate Queue traversal using Iterator, for-each
 * and forEach().
 *
 * Important Notes:
 * - LinkedList Queue iteration follows FIFO order.
 * - Iteration does not remove elements.
 * - poll() removes elements from the head.
 */

import java.util.Queue;
import java.util.LinkedList;
import java.util.Iterator;

public class QueueIteration {

    public static void main(String[] args) {

        // 1. Creating Queue
        Queue<Integer> numbers = new LinkedList<>();

        // 2. Adding elements
        numbers.offer(10);
        numbers.offer(20);
        numbers.offer(30);
        numbers.offer(40);

        // 3. Using for-each
        System.out.print("For-each: ");

        for (int number : numbers) {
            System.out.print(number + " ");
        }

        System.out.println();

        // 4. Using Iterator
        System.out.print("Iterator: ");

        Iterator<Integer> iterator = numbers.iterator();

        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }

        System.out.println();

        // 5. Using forEach
        System.out.print("forEach(): ");

        numbers.forEach(number -> System.out.print(number + " "));

        System.out.println();

        // 6. Checking Queue
        System.out.println("Original Queue: " + numbers);
    }
}

/*
 * Expected Output:
 *
 * For-each: 10 20 30 40
 * Iterator: 10 20 30 40
 * forEach(): 10 20 30 40
 * Original Queue: [10, 20, 30, 40]
 *
 * Time Complexity:
 * Full iteration - O(n)
 *
 * Space Complexity:
 * O(n) for storing elements
 */