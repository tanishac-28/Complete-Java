/*
 * Topic: Queue Interface - Basic Operations
 *
 * Question:
 * Create a Queue and demonstrate add(), offer(), peek(),
 * element(), poll(), remove(), size() and isEmpty().
 *
 * Important Notes:
 * - Queue generally follows FIFO (First In, First Out).
 * - offer() inserts an element.
 * - poll() retrieves and removes the head.
 * - peek() retrieves the head without removing it.
 * - LinkedList is used as the Queue implementation here.
 */

import java.util.Queue;
import java.util.LinkedList;

public class QueueOp {

    public static void main(String[] args) {

        // 1. Creating Queue
        Queue<Integer> numbers = new LinkedList<>();

        // 2. Adding elements
        numbers.add(10);
        numbers.offer(20);
        numbers.offer(30);
        numbers.offer(40);

        // 3. Displaying Queue
        System.out.println("Queue: " + numbers);

        // 4. Checking head
        System.out.println("Peek: " + numbers.peek());
        System.out.println("Element: " + numbers.element());

        // 5. Removing elements
        System.out.println("Poll: " + numbers.poll());
        System.out.println("Remove: " + numbers.remove());

        // 6. Checking remaining elements
        System.out.println("Remaining Queue: " + numbers);

        // 7. Checking size
        System.out.println("Size: " + numbers.size());

        // 8. Checking empty
        System.out.println("Is Empty: " + numbers.isEmpty());
    }
}

/*
 * Expected Output:
 *
 * Queue: [10, 20, 30, 40]
 * Peek: 10
 * Element: 10
 * Poll: 10
 * Remove: 20
 * Remaining Queue: [30, 40]
 * Size: 2
 * Is Empty: false
 *
 * Time Complexity:
 * add(), offer(), poll(), remove(), peek(), element() - O(1)
 * size(), isEmpty() - O(1)
 * (For LinkedList implementation)
 *
 * Space Complexity:
 * O(n)
 */