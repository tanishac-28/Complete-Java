/*
 * Topic: Queue Interface - element() vs peek()
 *
 * Question:
 * Demonstrate element() and peek() to retrieve
 * the head element without removing it.
 *
 * Important Notes:
 * - element() returns the head element.
 * - peek() also returns the head element.
 * - Neither method removes the element.
 * - element() throws NoSuchElementException if Queue is empty.
 * - peek() returns null if Queue is empty.
 */

import java.util.Queue;
import java.util.LinkedList;
import java.util.NoSuchElementException;

public class QueueRetrievalMethods {

    public static void main(String[] args) {

        // 1. Creating Queue
        Queue<Integer> numbers = new LinkedList<>();

        // 2. Adding elements
        numbers.offer(10);
        numbers.offer(20);
        numbers.offer(30);

        System.out.println("Original Queue: " + numbers);

        // 3. Using peek()
        System.out.println("Peek: " + numbers.peek());

        // 4. Using element()
        System.out.println("Element: " + numbers.element());

        // 5. Checking Queue
        System.out.println("After Retrieval: " + numbers);

        // 6. Clearing Queue
        numbers.clear();

        // 7. Testing peek()
        System.out.println("Empty Peek: " + numbers.peek());

        // 8. Testing element()
        try {
            numbers.element();
        } catch (NoSuchElementException e) {
            System.out.println("Element failed: Queue is empty");
        }
    }
}

/*
 * Expected Output:
 *
 * Original Queue: [10, 20, 30]
 * Peek: 10
 * Element: 10
 * After Retrieval: [10, 20, 30]
 * Empty Peek: null
 * Element failed: Queue is empty
 *
 * Time Complexity:
 * peek(), element() - O(1) for LinkedList
 * clear() - O(n)
 *
 * Space Complexity:
 * O(n)
 */