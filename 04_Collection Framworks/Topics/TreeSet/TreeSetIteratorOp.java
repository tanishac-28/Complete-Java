package Topics.TreeSet;


/*
 * Topic: TreeSet - Iterator Operations
 *
 * Question:
 * Demonstrate Iterator traversal, safe removal using Iterator.remove()
 * and fail-fast behaviour using direct modification of TreeSet.
 *
 * Important Notes:
 * - Iterator.remove() safely removes the current element.
 * - Direct structural modification during iteration may cause
 *   ConcurrentModificationException.
 * - Fail-fast behaviour is best-effort, not guaranteed in every situation.
 */

import java.util.Iterator;
import java.util.TreeSet;
import java.util.ConcurrentModificationException;

public class TreeSetIteratorOp {
    public static void main(String[] args) {

        // 1. Creating TreeSet
        TreeSet<Integer> numbers = new TreeSet<>();

        // 2. Adding elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        // 3. Iterator traversal
        Iterator<Integer> iterator = numbers.iterator();

        System.out.println("Original elements:");

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // 4. Safe removal
        iterator = numbers.iterator();

        while (iterator.hasNext()) {
            int value = iterator.next();

            if (value == 30) {
                iterator.remove();
            }
        }

        System.out.println("After Iterator removal: " + numbers);

        // 5. Fail-fast demonstration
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

        // 6. Final elements
        System.out.println("Final TreeSet: " + numbers);
    }
}

/*
 * Expected Output:
 *
 * Original elements:
 * 10
 * 20
 * 30
 * 40
 * 50
 * After Iterator removal: [10, 20, 40, 50]
 * Concurrent modification detected
 * Final TreeSet: [10, 20, 40, 50, 60]
 *
 * Time Complexity:
 * Traversal - O(n)
 * Iterator removal - O(log n) per removal
 * add() - O(log n)
 *
 * Space Complexity:
 * O(n)
 */