/*
 * Topic: Queue Interface - Boundary Cases
 *
 * Question:
 * Demonstrate empty Queue operations, single element handling,
 * duplicate elements, searching and clearing a Queue.
 *
 * Important Notes:
 * 1. Queue allows duplicate elements.
 * 2. poll() and peek() return null when Queue is empty.
 * 3. remove() and element() throw NoSuchElementException when empty.
 * 4. contains() checks whether an element exists.
 * 5. clear() removes all elements.
 */

import java.util.Queue;
import java.util.LinkedList;
import java.util.NoSuchElementException;

public class QueueBoundaryCases {

    public static void main(String[] args) {

        // 1. Creating empty Queue
        Queue<Integer> queue = new LinkedList<>();

        // 2. Checking empty Queue
        System.out.println("Is Empty: " + queue.isEmpty());

        // 3. Using poll on empty Queue
        System.out.println("Poll: " + queue.poll());

        // 4. Using peek on empty Queue
        System.out.println("Peek: " + queue.peek());

        // 5. Handling remove on empty Queue
        try {
            queue.remove();
        } catch (NoSuchElementException e) {
            System.out.println("Remove: " + e.getClass().getSimpleName());
        }

        // 6. Handling element on empty Queue
        try {
            queue.element();
        } catch (NoSuchElementException e) {
            System.out.println("Element: " + e.getClass().getSimpleName());
        }

        // 7. Adding single element
        queue.offer(10);
        System.out.println("\nSingle Element: " + queue);

        // 8. Adding duplicate elements
        queue.offer(20);
        queue.offer(20);
        queue.offer(30);

        // 9. Displaying duplicates
        System.out.println("With Duplicates: " + queue);

        // 10. Searching elements
        System.out.println("Contains 20: " + queue.contains(20));
        System.out.println("Contains 50: " + queue.contains(50));

        // 11. Checking Queue size
        System.out.println("Size: " + queue.size());

        // 12. Clearing Queue
        queue.clear();

        // 13. Checking after clear
        System.out.println("After Clear: " + queue);
        System.out.println("Is Empty: " + queue.isEmpty());
    }
}

/*
 * Expected Output:

Is Empty: true
Poll: null
Peek: null
Remove: NoSuchElementException
Element: NoSuchElementException

Single Element: [10]
With Duplicates: [10, 20, 20, 30]
Contains 20: true
Contains 50: false
Size: 4
After Clear: []
Is Empty: true

Time Complexity:
- offer(): O(1) for LinkedList
- poll(): O(1) for LinkedList
- peek(): O(1) for LinkedList
- contains(): O(n)
- size(): O(1)
- clear(): O(n)

Space Complexity: O(n)
*/