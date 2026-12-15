package Topics.TreeSet;

/*
 * Topic: TreeSet - SequencedSet Methods
 *
 * Question:
 * Demonstrate getFirst(), getLast(), addFirst(), addLast(),
 * removeFirst(), removeLast() and reversed().
 *
 * Important Notes:
 * - TreeSet maintains sorted order.
 * - addFirst() and addLast() are not supported by TreeSet.
 * - getFirst(), getLast(), removeFirst(), removeLast()
 *   and reversed() are supported.
 */

import java.util.TreeSet;

public class TreeSetSequencedSetMethods {

    public static void main(String[] args) {

        // 1. Creating TreeSet
        TreeSet<Integer> numbers = new TreeSet<>();

        // 2. Adding elements
        numbers.add(30);
        numbers.add(10);
        numbers.add(40);
        numbers.add(20);

        // 3. First and last
        System.out.println("First: " + numbers.getFirst());
        System.out.println("Last: " + numbers.getLast());

        // 4. Removing first
        System.out.println("Removed First: " + numbers.removeFirst());

        // 5. Removing last
        System.out.println("Removed Last: " + numbers.removeLast());

        // 6. Reversed view
        System.out.println("Reversed: " + numbers.reversed());

        // 7. Final TreeSet
        System.out.println("Original: " + numbers);

        // 8. Testing addFirst
        try {
            numbers.addFirst(5);
        } catch (UnsupportedOperationException e) {
            System.out.println("addFirst() is not supported");
        }

        // 9. Testing addLast
        try {
            numbers.addLast(50);
        } catch (UnsupportedOperationException e) {
            System.out.println("addLast() is not supported");
        }
    }
}

/*
 * Expected Output:
 *
 * First: 10
 * Last: 40
 * Removed First: 10
 * Removed Last: 40
 * Reversed: [30, 20]
 * Original: [20, 30]
 * addFirst() is not supported
 * addLast() is not supported
 *
 * Time Complexity:
 * getFirst() - O(log n)
 * getLast() - O(log n)
 * removeFirst() - O(log n)
 * removeLast() - O(log n)
 * reversed() - O(1) view creation
 *
 * Space Complexity:
 * O(n) for storing elements
 */