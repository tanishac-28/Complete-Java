/*
 * Topic: PriorityQueue - Boundary Cases
 *
 * Question:
 * Demonstrate empty Queue, single element, duplicate values,
 * remove(Object), and exception handling.
 *
 * Important Notes:
 * 1. Duplicate elements are allowed.
 * 2. poll() returns null when Queue is empty.
 * 3. remove() throws NoSuchElementException when empty.
 * 4. remove(Object) removes a matching element.
 * 5. PriorityQueue does not guarantee FIFO for equal priorities.
 */

import java.util.PriorityQueue;
import java.util.NoSuchElementException;

public class PriorityQueueBoundaryCases {

    public static void main(String[] args) {

        // 1. Creating empty Queue
        PriorityQueue<Integer> queue = new PriorityQueue<>();

        // 2. Checking empty Queue
        System.out.println("Is Empty: " + queue.isEmpty());

        // 3. Checking peek and poll
        System.out.println("Peek: " + queue.peek());
        System.out.println("Poll: " + queue.poll());

        // 4. Handling remove on empty Queue
        try {
            queue.remove();
        } catch (NoSuchElementException e) {
            System.out.println("Remove: " +
                    e.getClass().getSimpleName());
        }

        // 5. Adding single element
        queue.offer(50);
        System.out.println("\nSingle Element: " + queue);

        // 6. Adding duplicate elements
        queue.offer(20);
        queue.offer(20);
        queue.offer(30);

        // 7. Displaying duplicates
        System.out.println("With Duplicates: " + queue);

        // 8. Removing specific element
        System.out.println("Remove 20: " + queue.remove(20));
        System.out.println("After Removal: " + queue);

        // 9. Removing all by priority
        System.out.print("Priority Removal: ");

        while (!queue.isEmpty()) {
            System.out.print(queue.poll() + " ");
        }

        // 10. Final empty check
        System.out.println("\nIs Empty: " + queue.isEmpty());
    }
}

/*
 * Possible Output:

Is Empty: true
Peek: null
Poll: null
Remove: NoSuchElementException

Single Element: [50]
With Duplicates: [20, 20, 30, 50]
Remove 20: true
After Removal: [20, 50, 30]
Priority Removal: 20 30 50
Is Empty: true

Note:
Internal display order is not guaranteed to be sorted.

Time Complexity:
- offer(): O(log n)
- poll(): O(log n)
- peek(): O(1)
- remove(Object): O(n)
- isEmpty(): O(1)

Space Complexity: O(n)
*/