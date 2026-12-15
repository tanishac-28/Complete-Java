/*
 * Topic: ArrayDeque - Operations
 *
 * Question:
 * Demonstrate ArrayDeque creation, insertion, searching,
 * duplicate handling, removal and clearing operations.
 *
 * Important Notes:
 * 1. ArrayDeque uses a resizable array internally.
 * 2. It grows automatically when required.
 * 3. Duplicate elements are allowed.
 * 4. Null elements are not allowed.
 * 5. ArrayDeque is not thread-safe.
 * 6. Most end operations are amortized O(1).
 */

import java.util.ArrayDeque;

public class ArrayDequeOp {

    public static void main(String[] args) {

        // 1. Creating ArrayDeque
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        // 2. Adding elements
        deque.add(10);
        deque.add(20);
        deque.add(30);

        // 3. Displaying elements
        System.out.println("Original: " + deque);

        // 4. Adding duplicate elements
        deque.add(20);
        System.out.println("With Duplicates: " + deque);

        // 5. Adding at front
        deque.addFirst(5);

        // 6. Adding at rear
        deque.addLast(40);

        System.out.println("After Insertion: " + deque);

        // 7. Searching elements
        System.out.println("Contains 20: " + deque.contains(20));
        System.out.println("Contains 50: " + deque.contains(50));

        // 8. Checking size
        System.out.println("Size: " + deque.size());

        // 9. Removing specific element
        System.out.println("Remove 20: " + deque.removeFirstOccurrence(20));

        // 10. Removing last occurrence
        System.out.println("Remove Last 20: " +
                deque.removeLastOccurrence(20));

        // 11. Displaying after removal
        System.out.println("After Removal: " + deque);

        // 12. Clearing ArrayDeque
        deque.clear();

        // 13. Checking empty status
        System.out.println("After Clear: " + deque);
        System.out.println("Is Empty: " + deque.isEmpty());
    }
}

/*
 * Expected Output:

Original: [10, 20, 30]
With Duplicates: [10, 20, 30, 20]
After Insertion: [5, 10, 20, 30, 20, 40]
Contains 20: true
Contains 50: false
Size: 6
Remove 20: true
Remove Last 20: true
After Removal: [5, 10, 30, 40]
After Clear: []
Is Empty: true

Time Complexity:
- addFirst()/addLast(): Amortized O(1)
- removeFirst()/removeLast(): Amortized O(1)
- contains(): O(n)
- removeFirstOccurrence(): O(n)
- removeLastOccurrence(): O(n)
- clear(): O(n)

Space Complexity: O(n)
*/