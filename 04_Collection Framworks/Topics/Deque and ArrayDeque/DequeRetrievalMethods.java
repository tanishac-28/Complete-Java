/*
 * Topic: Deque - Retrieval Methods
 *
 * Question:
 * Demonstrate getFirst(), getLast(), peekFirst(),
 * peekLast(), peek() and element() methods.
 *
 * Important Notes:
 * 1. getFirst() and getLast() throw exception when empty.
 * 2. peekFirst() and peekLast() return null when empty.
 * 3. peek() retrieves the first element.
 * 4. element() retrieves the first element and throws
 *    NoSuchElementException when empty.
 * 5. Retrieval does not remove elements.
 */

import java.util.Deque;
import java.util.ArrayDeque;
import java.util.NoSuchElementException;

public class DequeRetrievalMethods {

    public static void main(String[] args) {

        // 1. Creating Deque
        Deque<Integer> deque = new ArrayDeque<>();

        // 2. Adding elements
        deque.addLast(10);
        deque.addLast(20);
        deque.addLast(30);
        deque.addLast(40);

        // 3. Retrieving first element
        System.out.println("getFirst: " + deque.getFirst());

        // 4. Retrieving last element
        System.out.println("getLast: " + deque.getLast());

        // 5. Peeking first element
        System.out.println("peekFirst: " + deque.peekFirst());

        // 6. Peeking last element
        System.out.println("peekLast: " + deque.peekLast());

        // 7. Using peek
        System.out.println("peek: " + deque.peek());

        // 8. Using element
        System.out.println("element: " + deque.element());

        // 9. Checking original Deque
        System.out.println("After Retrieval: " + deque);

        // 10. Testing empty Deque
        deque.clear();

        System.out.println("\nEmpty peekFirst: " + deque.peekFirst());
        System.out.println("Empty peekLast: " + deque.peekLast());

        // 11. Handling getFirst on empty Deque
        try {
            deque.getFirst();
        } catch (NoSuchElementException e) {
            System.out.println("getFirst: " +
                    e.getClass().getSimpleName());
        }

        // 12. Handling element on empty Deque
        try {
            deque.element();
        } catch (NoSuchElementException e) {
            System.out.println("element: " +
                    e.getClass().getSimpleName());
        }
    }
}

/*
 * Expected Output:

getFirst: 10
getLast: 40
peekFirst: 10
peekLast: 40
peek: 10
element: 10
After Retrieval: [10, 20, 30, 40]

Empty peekFirst: null
Empty peekLast: null
getFirst: NoSuchElementException
element: NoSuchElementException

Time Complexity:
- getFirst(): O(1)
- getLast(): O(1)
- peekFirst(): O(1)
- peekLast(): O(1)
- peek(): O(1)
- element(): O(1)

Space Complexity: O(n)
*/