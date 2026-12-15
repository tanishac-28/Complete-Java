/*
 * Topic: Set Interface - Bulk Operations
 *
 * Question:
 * Demonstrate addAll(), containsAll(), removeAll()
 * and retainAll() using HashSet.
 *
 * Important Notes:
 * 1. Set does not allow duplicate elements.
 * 2. Bulk operations work with another Collection.
 * 3. removeAll() removes matching elements.
 * 4. retainAll() keeps only matching elements.
 */

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class SetBulkOp {

    public static void main(String[] args) {

        Set<Integer> set1 = new HashSet<>();

        // 1. Adding Elements
        set1.addAll(Arrays.asList(10, 20, 30, 40));

        System.out.println("Set 1: " + set1);

        // 2. Adding Another Set
        Set<Integer> set2 = new HashSet<>(
            Arrays.asList(30, 40, 50, 60)
        );

        set1.addAll(set2);

        System.out.println("After addAll(): " + set1);

        // 3. Checking Elements
        System.out.println(
            "Contains All: " +
            set1.containsAll(Arrays.asList(10, 30))
        );

        // 4. Removing Matching Elements
        set1.removeAll(Arrays.asList(10, 50));

        System.out.println("After removeAll(): " + set1);

        // 5. Retaining Matching Elements
        set1.retainAll(Arrays.asList(30, 40, 60));

        System.out.println("After retainAll(): " + set1);
    }
}

/*
 * Possible Output:
 *
 * Set 1: [40, 10, 20, 30]
 * After addAll(): [50, 40, 10, 60, 20, 30]
 * Contains All: true
 * After removeAll(): [40, 60, 20, 30]
 * After retainAll(): [40, 60, 30]
 *
 * Note:
 * HashSet does not guarantee iteration order.
 * Output order may differ.
 *
 * Time Complexity:
 * addAll(): Average O(n) for n additions.
 * containsAll(): O(m) average for HashSet lookup.
 * removeAll(): Depends on the sizes of both collections.
 * retainAll(): Depends on the sizes of both collections.
 *
 * Space Complexity:
 * O(n) for storing the elements.
 */