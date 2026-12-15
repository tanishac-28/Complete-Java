package Topics.LinkedHashSet;

/*
 * Topic: LinkedHashSet - SequencedSet Methods
 *
 * Question:
 * Demonstrate Java 21+ SequencedSet methods:
 * addFirst(), addLast(), getFirst(), getLast(),
 * removeFirst(), removeLast() and reversed().
 *
 * Important Notes:
 * 1. LinkedHashSet maintains insertion order.
 * 2. addFirst() and addLast() control element position.
 * 3. Duplicate elements are not added again.
 * 4. reversed() returns a backed reverse-order view.
 * 5. These SequencedSet methods require Java 21+.
 */

import java.util.LinkedHashSet;
import java.util.SequencedSet;

public class LinkedHashSetSequencedSetMethods {

    public static void main(String[] args) {

        // 1. Creating LinkedHashSet
        LinkedHashSet<Integer> numbers = new LinkedHashSet<>();

        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        System.out.println("Original Set: " + numbers);

        // 2. Adding At First
        numbers.addFirst(10);

        System.out.println("After addFirst(): " + numbers);

        // 3. Adding At Last
        numbers.addLast(50);

        System.out.println("After addLast(): " + numbers);

        // 4. Adding Duplicate
        numbers.addFirst(30);

        System.out.println("After Duplicate: " + numbers);

        // 5. Getting First And Last
        System.out.println("First: " + numbers.getFirst());
        System.out.println("Last: " + numbers.getLast());

        // 6. Creating Reversed View
        SequencedSet<Integer> reversed = numbers.reversed();

        System.out.println("Reversed View: " + reversed);

        // 7. Modifying Reversed View
        reversed.addFirst(60);

        System.out.println("After View Addition: " + numbers);
        System.out.println("Updated Reversed View: " + reversed);

        // 8. Removing First
        numbers.removeFirst();

        System.out.println("After removeFirst(): " + numbers);

        // 9. Removing Last
        numbers.removeLast();

        System.out.println("After removeLast(): " + numbers);
    }
}

/*
 * Expected Output:
 *
 * Original Set: [20, 30, 40]
 * After addFirst(): [10, 20, 30, 40]
 * After addLast(): [10, 20, 30, 40, 50]
 * After Duplicate: [10, 20, 30, 40, 50]
 * First: 10
 * Last: 50
 * Reversed View: [50, 40, 30, 20, 10]
 * After View Addition: [10, 20, 30, 40, 50, 60]
 * Updated Reversed View: [60, 50, 40, 30, 20, 10]
 * After removeFirst(): [20, 30, 40, 50, 60]
 * After removeLast(): [20, 30, 40, 50]
 *
 * Important:
 * addFirst() and addLast() do not change the position
 * of an element that already exists in the set.
 *
 * Time Complexity:
 * Basic insertion/removal and first/last access:
 * O(1) average.
 * Creating reversed view: O(1).
 *
 * Space Complexity:
 * O(1) auxiliary space for the view reference.
 */