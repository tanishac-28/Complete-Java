/*
 * Topic: SortedSet - Basic Operations
 *
 * Question:
 * Create a SortedSet and demonstrate add(), remove(),
 * contains(), first(), last(), size() and isEmpty().
 *
 * Important Notes:
 * - SortedSet maintains elements in sorted order.
 * - Duplicate elements are not allowed.
 * - TreeSet is a common implementation of SortedSet.
 */

import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetOp {

    public static void main(String[] args) {

        // 1. Creating SortedSet
        SortedSet<Integer> numbers = new TreeSet<>();

        // 2. Adding elements
        numbers.add(40);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);

        // 3. Displaying elements
        System.out.println("SortedSet: " + numbers);

        // 4. Checking element
        System.out.println("Contains 20: " + numbers.contains(20));

        // 5. First and last
        System.out.println("First: " + numbers.first());
        System.out.println("Last: " + numbers.last());

        // 6. Removing element
        numbers.remove(30);
        System.out.println("After removal: " + numbers);

        // 7. Checking size
        System.out.println("Size: " + numbers.size());

        // 8. Checking empty
        System.out.println("Is Empty: " + numbers.isEmpty());
    }
}

/*
 * Expected Output:
 *
 * SortedSet: [10, 20, 30, 40]
 * Contains 20: true
 * First: 10
 * Last: 40
 * After removal: [10, 20, 40]
 * Size: 3
 * Is Empty: false
 *
 * Time Complexity:
 * add(), remove(), contains() - O(log n) with TreeSet
 * first(), last() - O(log n) with TreeSet
 * size(), isEmpty() - O(1)
 *
 * Space Complexity:
 * O(n)
 */