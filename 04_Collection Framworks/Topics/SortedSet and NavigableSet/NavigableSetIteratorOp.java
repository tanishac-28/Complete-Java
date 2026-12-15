/*
 * Topic: NavigableSet - Iterator Operations
 *
 * Question:
 * Demonstrate normal iteration, descending iteration,
 * safe removal and fail-fast behaviour.
 *
 * Important Notes:
 * - iterator() traverses in ascending order.
 * - descendingIterator() traverses in descending order.
 * - Iterator.remove() safely removes the current element.
 * - Direct structural modification may cause ConcurrentModificationException.
 */

import java.util.Iterator;
import java.util.NavigableSet;
import java.util.TreeSet;
import java.util.ConcurrentModificationException;

public class NavigableSetIteratorOp {

    public static void main(String[] args) {

        // 1. Creating NavigableSet
        NavigableSet<Integer> numbers = new TreeSet<>();

        // 2. Adding elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        // 3. Ascending iteration
        System.out.print("Ascending: ");

        Iterator<Integer> iterator = numbers.iterator();

        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }

        System.out.println();

        // 4. Descending iteration
        System.out.print("Descending: ");

        Iterator<Integer> reverseIterator = numbers.descendingIterator();

        while (reverseIterator.hasNext()) {
            System.out.print(reverseIterator.next() + " ");
        }

        System.out.println();

        // 5. Safe removal
        iterator = numbers.iterator();

        while (iterator.hasNext()) {
            if (iterator.next() == 30) {
                iterator.remove();
            }
        }

        System.out.println("After Iterator Removal: " + numbers);

        // 6. Fail-fast demonstration
        iterator = numbers.iterator();

        try {
            while (iterator.hasNext()) {
                int value = iterator.next();

                if (value == 40) {
                    numbers.add(60);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Concurrent modification detected");
        }

        // 7. Final set
        System.out.println("Final Set: " + numbers);
    }
}

/*
 * Expected Output:
 *
 * Ascending: 10 20 30 40 50
 * Descending: 50 40 30 20 10
 * After Iterator Removal: [10, 20, 40, 50]
 * Concurrent modification detected
 * Final Set: [10, 20, 40, 50, 60]
 *
 * Time Complexity:
 * Full traversal - O(n)
 * Iterator removal - O(log n)
 * add() - O(log n)
 *
 * Space Complexity:
 * O(n)
 */