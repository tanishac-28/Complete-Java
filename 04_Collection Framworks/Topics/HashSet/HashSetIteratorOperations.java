package Topics.HashSet;

/*
 * Topic: HashSet - Iterator Operations
 *
 * Question:
 * Demonstrate iterator traversal, safe removal,
 * and fail-fast behaviour in HashSet.
 *
 * Important Notes:
 * 1. HashSet iterator does not guarantee iteration order.
 * 2. Iterator.remove() safely removes the current element.
 * 3. Structural modification outside the iterator during
 *    iteration may cause ConcurrentModificationException.
 * 4. Fail-fast behaviour is best-effort, not guaranteed.
 */

import java.util.HashSet;
import java.util.Iterator;
import java.util.ConcurrentModificationException;
import java.util.Set;

public class HashSetIteratorOperations {

    public static void main(String[] args) {

        Set<Integer> numbers = new HashSet<>();

        // 1. Adding Elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        // 2. Creating Iterator
        Iterator<Integer> iterator = numbers.iterator();

        System.out.println("Iterator Traversal:");

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // 3. Safe Removal
        Iterator<Integer> removeIterator = numbers.iterator();

        while (removeIterator.hasNext()) {

            int value = removeIterator.next();

            if (value == 30) {
                removeIterator.remove();
            }
        }

        System.out.println("After Safe Removal: " + numbers);

        // 4. Fail-Fast Demonstration
        try {

            Iterator<Integer> failFastIterator = numbers.iterator();

            while (failFastIterator.hasNext()) {

                int value = failFastIterator.next();

                if (value == 20) {
                    numbers.add(60);
                }
            }

        } catch (ConcurrentModificationException e) {

            System.out.println("Concurrent Modification Detected");
        }

        System.out.println("Final Set: " + numbers);
    }
}

/*
 * Possible Output:
 *
 * Iterator Traversal:
 * 50
 * 20
 * 40
 * 10
 * 30
 *
 * After Safe Removal: [50, 20, 40, 10]
 * Concurrent Modification Detected
 * Final Set: [50, 20, 40, 10, 60]
 *
 * Note:
 * HashSet iteration order may differ.
 * The fail-fast exception is expected in this example
 * on standard Java implementations, but fail-fast behaviour
 * is not a correctness guarantee.
 *
 * Time Complexity:
 * Full iteration: O(n).
 * Iterator.remove(): O(1) average for HashSet.
 *
 * Space Complexity:
 * O(1) auxiliary space.
 */