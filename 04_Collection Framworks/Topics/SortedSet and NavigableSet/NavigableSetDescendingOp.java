/*
 * Topic: NavigableSet - Descending Operations
 *
 * Question:
 * Demonstrate descendingSet() and descendingIterator()
 * to traverse elements in reverse sorted order.
 *
 * Important Notes:
 * - descendingSet() returns a reverse-order backed view.
 * - descendingIterator() traverses elements in descending order.
 * - Changes through the view affect the original set.
 */

import java.util.Iterator;
import java.util.NavigableSet;
import java.util.TreeSet;

public class NavigableSetDescendingOp {

    public static void main(String[] args) {

        // 1. Creating NavigableSet
        NavigableSet<Integer> numbers = new TreeSet<>();

        // 2. Adding elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        System.out.println("Original Set: " + numbers);

        // 3. Descending Set
        NavigableSet<Integer> descending = numbers.descendingSet();

        System.out.println("Descending Set: " + descending);

        // 4. Descending Iterator
        Iterator<Integer> iterator = numbers.descendingIterator();

        System.out.print("Descending Iterator: ");

        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }

        System.out.println();

        // 5. Removing through view
        descending.remove(40);

        System.out.println("After View Removal: " + numbers);
    }
}

/*
 * Expected Output:
 *
 * Original Set: [10, 20, 30, 40, 50]
 * Descending Set: [50, 40, 30, 20, 10]
 * Descending Iterator: 50 40 30 20 10
 * After View Removal: [10, 20, 30, 50]
 *
 * Time Complexity:
 * descendingSet() - O(1) view creation
 * Iterator creation - O(1)
 * Full traversal - O(n)
 * remove() - O(log n)
 *
 * Space Complexity:
 * O(n) for storing elements
 */