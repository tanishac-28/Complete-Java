/*
 * Topic: Deque - Bulk Operations
 *
 * Question:
 * Demonstrate addAll(), containsAll(), removeAll(),
 * retainAll(), remove(Object), and clear() using ArrayDeque.
 *
 * Important Notes:
 * 1. These methods are inherited from Collection.
 * 2. ArrayDeque allows duplicate elements but rejects null.
 * 3. remove(Object) removes the first matching occurrence.
 */

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

public class DequeBulkOp {

    public static void main(String[] args) {

        Deque<Integer> deque = new ArrayDeque<>();

        // 1. Adding Elements
        deque.addAll(Arrays.asList(10, 20, 30, 20, 40));

        System.out.println("Original Deque: " + deque);

        // 2. Checking Elements
        List<Integer> checkList = Arrays.asList(10, 20);

        System.out.println(
            "Contains All: " + deque.containsAll(checkList)
        );

        // 3. Removing One Match
        deque.remove(Integer.valueOf(20));

        System.out.println("After remove(Object): " + deque);

        // 4. Removing Matching Elements
        deque.removeAll(Arrays.asList(10, 40));

        System.out.println("After removeAll(): " + deque);

        // 5. Retaining Matching Elements
        deque.retainAll(Arrays.asList(20, 30));

        System.out.println("After retainAll(): " + deque);

        // 6. Clearing Elements
        deque.clear();

        System.out.println("After clear(): " + deque);
        System.out.println("Is Empty: " + deque.isEmpty());
    }
}

/*
 * Expected Output:
 *
 * Original Deque: [10, 20, 30, 20, 40]
 * Contains All: true
 * After remove(Object): [10, 30, 20, 40]
 * After removeAll(): [30, 20]
 * After retainAll(): [30, 20]
 * After clear(): []
 * Is Empty: true
 *
 * Time Complexity:
 * addAll(): O(n) for n inserted elements (amortized).
 * containsAll(): O(n * m) in the general case.
 * remove(Object): O(n).
 * removeAll(): O(n * m) in the general case.
 * retainAll(): O(n * m) in the general case.
 * clear(): O(n).
 *
 * Space Complexity:
 * O(m) for the supplied collection.
 */