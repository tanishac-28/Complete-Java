/*
 * Topic: Deque - SequencedCollection Methods
 *
 * Question:
 * Demonstrate Java 21+ SequencedCollection methods using ArrayDeque.
 *
 * Important Notes:
 * 1. Deque already provides addFirst(), addLast(), getFirst(),
 *    getLast(), removeFirst() and removeLast().
 * 2. Java 21 introduced the SequencedCollection interface
 *    and the reversed() method.
 * 3. reversed() returns a backed reverse-order view.
 */

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.SequencedCollection;

public class DequeSequencedCollectionMethods {

    public static void main(String[] args) {

        Deque<Integer> deque = new ArrayDeque<>();

        // 1. Adding Elements
        deque.addFirst(20);
        deque.addLast(30);
        deque.addFirst(10);

        System.out.println("Original Deque: " + deque);

        // 2. First And Last
        System.out.println("First: " + deque.getFirst());
        System.out.println("Last: " + deque.getLast());

        // 3. Reversed View
        SequencedCollection<Integer> reversed = deque.reversed();

        System.out.println("Reversed View: " + reversed);

        // 4. Adding Through View
        reversed.addFirst(40);

        System.out.println("After View Addition: " + deque);
        System.out.println("Updated Reversed View: " + reversed);

        // 5. Removing Through View
        reversed.removeFirst();

        System.out.println("After View Removal: " + deque);

        // 6. Reversing Again
        System.out.println("Double Reversed: " + reversed.reversed());

        // 7. Removing First And Last
        deque.removeFirst();
        deque.removeLast();

        System.out.println("Final Deque: " + deque);
    }
}

/*
 * Possible Output:
 *
 * Original Deque: [10, 20, 30]
 * First: 10
 * Last: 30
 * Reversed View: [30, 20, 10]
 * After View Addition: [10, 20, 30, 40]
 * Updated Reversed View: [40, 30, 20, 10]
 * After View Removal: [10, 20, 30]
 * Double Reversed: [10, 20, 30]
 * Final Deque: [20]
 *
 * Time Complexity:
 * addFirst(), addLast(), getFirst(), getLast(),
 * removeFirst(), removeLast(): O(1) amortized for ArrayDeque.
 * Creating reversed view: O(1).
 *
 * Space Complexity:
 * O(1) auxiliary space for the view reference.
 */