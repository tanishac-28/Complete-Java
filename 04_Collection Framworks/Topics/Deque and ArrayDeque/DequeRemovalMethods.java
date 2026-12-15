/*
 * Topic: Deque - Removal Methods
 *
 * Question:
 * Demonstrate removeFirst(), removeLast(), pollFirst(),
 * pollLast(), pop() and poll() methods.
 *
 * Important Notes:
 * 1. removeFirst() and removeLast() throw exception when empty.
 * 2. pollFirst() and pollLast() return null when empty.
 * 3. pop() removes the first element.
 * 4. poll() removes the first element.
 * 5. ArrayDeque does not allow null elements.
 */

import java.util.Deque;
import java.util.ArrayDeque;

public class DequeRemovalMethods {

    public static void main(String[] args) {

        // 1. Creating Deque
        Deque<Integer> deque = new ArrayDeque<>();

        // 2. Adding elements
        deque.addLast(10);
        deque.addLast(20);
        deque.addLast(30);
        deque.addLast(40);
        deque.addLast(50);

        System.out.println("Original Deque: " + deque);

        // 3. Removing first element
        System.out.println("removeFirst: " + deque.removeFirst());

        // 4. Removing last element
        System.out.println("removeLast: " + deque.removeLast());

        // 5. Polling first element
        System.out.println("pollFirst: " + deque.pollFirst());

        // 6. Polling last element
        System.out.println("pollLast: " + deque.pollLast());

        // 7. Adding elements for pop
        deque.addFirst(100);
        deque.addLast(200);

        // 8. Removing using pop
        System.out.println("pop: " + deque.pop());

        // 9. Removing using poll
        System.out.println("poll: " + deque.poll());

        // 10. Displaying final Deque
        System.out.println("Final Deque: " + deque);
    }
}

/*
 * Expected Output:

Original Deque: [10, 20, 30, 40, 50]
removeFirst: 10
removeLast: 50
pollFirst: 20
pollLast: 40
pop: 100
poll: 30
Final Deque: [200]

Time Complexity:
- removeFirst(): Amortized O(1)
- removeLast(): Amortized O(1)
- pollFirst(): Amortized O(1)
- pollLast(): Amortized O(1)
- pop(): Amortized O(1)
- poll(): Amortized O(1)

Space Complexity: O(n)
*/