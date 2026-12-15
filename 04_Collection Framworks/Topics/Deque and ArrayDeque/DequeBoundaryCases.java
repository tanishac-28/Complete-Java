/*
 * Topic: Deque - Boundary Cases
 *
 * Question:
 * Demonstrate empty Deque operations, single element,
 * duplicate handling, null restriction and exception handling.
 *
 * Important Notes:
 * 1. ArrayDeque does not allow null elements.
 * 2. Duplicate elements are allowed.
 * 3. pollFirst() and pollLast() return null when empty.
 * 4. removeFirst() and removeLast() throw NoSuchElementException.
 * 5. removeFirstOccurrence() removes the first matching element.
 * 6. removeLastOccurrence() removes the last matching element.
 */

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

public class DequeBoundaryCases {

    public static void main(String[] args) {

        // 1. Creating empty Deque
        Deque<Integer> deque = new ArrayDeque<>();

        // 2. Checking empty Deque
        System.out.println("Is Empty: " + deque.isEmpty());

        // 3. Testing empty retrieval
        System.out.println("pollFirst: " + deque.pollFirst());
        System.out.println("pollLast: " + deque.pollLast());

        // 4. Handling empty removal
        try {
            deque.removeFirst();
        } catch (NoSuchElementException e) {
            System.out.println("removeFirst: " +
                    e.getClass().getSimpleName());
        }

        // 5. Testing null insertion
        try {
            deque.offerFirst(null);
        } catch (NullPointerException e) {
            System.out.println("Null: " +
                    e.getClass().getSimpleName());
        }

        // 6. Adding single element
        deque.offer(10);
        System.out.println("\nSingle Element: " + deque);

        // 7. Adding duplicates
        deque.offer(20);
        deque.offer(10);
        deque.offer(30);
        deque.offer(10);

        // 8. Displaying duplicates
        System.out.println("With Duplicates: " + deque);

        // 9. Removing first occurrence
        System.out.println("Remove First 10: " +
                deque.removeFirstOccurrence(10));

        // 10. Removing last occurrence
        System.out.println("Remove Last 10: " +
                deque.removeLastOccurrence(10));

        // 11. Displaying final Deque
        System.out.println("Final Deque: " + deque);

        // 12. Clearing Deque
        deque.clear();

        // 13. Final empty check
        System.out.println("After Clear: " + deque);
        System.out.println("Is Empty: " + deque.isEmpty());
    }
}

/*
 * Expected Output:

Is Empty: true
pollFirst: null
pollLast: null
removeFirst: NoSuchElementException
Null: NullPointerException

Single Element: [10]
With Duplicates: [10, 20, 10, 30, 10]
Remove First 10: true
Remove Last 10: true
Final Deque: [20, 10, 30]
After Clear: []
Is Empty: true

Time Complexity:
- offerFirst()/offerLast(): Amortized O(1)
- pollFirst()/pollLast(): Amortized O(1)
- removeFirstOccurrence(): O(n)
- removeLastOccurrence(): O(n)
- contains(): O(n)
- clear(): O(n)

Space Complexity: O(n)
*/