/*
 * Topic: Deque - Basic Operations
 *
 * Question:
 * Create a Deque and demonstrate insertion, retrieval,
 * removal and basic checking operations from both ends.
 *
 * Important Notes:
 * 1. Deque allows operations at both ends.
 * 2. addFirst() inserts at the front.
 * 3. addLast() inserts at the rear.
 * 4. removeFirst() removes from the front.
 * 5. removeLast() removes from the rear.
 * 6. ArrayDeque and LinkedList implement Deque.
 */

import java.util.Deque;
import java.util.ArrayDeque;

public class DequeOp {

    public static void main(String[] args) {

        // 1. Creating Deque
        Deque<Integer> deque = new ArrayDeque<>();

        // 2. Adding elements at both ends
        deque.addFirst(20);
        deque.addLast(30);
        deque.addFirst(10);
        deque.addLast(40);

        // 3. Displaying Deque
        System.out.println("Deque: " + deque);

        // 4. Retrieving first element
        System.out.println("First: " + deque.getFirst());

        // 5. Retrieving last element
        System.out.println("Last: " + deque.getLast());

        // 6. Checking elements
        System.out.println("Contains 20: " + deque.contains(20));

        // 7. Checking size
        System.out.println("Size: " + deque.size());

        // 8. Removing first element
        System.out.println("Removed First: " + deque.removeFirst());

        // 9. Removing last element
        System.out.println("Removed Last: " + deque.removeLast());

        // 10. Displaying final Deque
        System.out.println("Final Deque: " + deque);

        // 11. Checking empty status
        System.out.println("Is Empty: " + deque.isEmpty());
    }
}

/*
 * Expected Output:

Deque: [10, 20, 30, 40]
First: 10
Last: 40
Contains 20: true
Size: 4
Removed First: 10
Removed Last: 40
Final Deque: [20, 30]
Is Empty: false

Time Complexity:
- addFirst()/addLast(): Amortized O(1)
- removeFirst()/removeLast(): Amortized O(1)
- getFirst()/getLast(): O(1)
- contains(): O(n)

Space Complexity: O(n)
*/