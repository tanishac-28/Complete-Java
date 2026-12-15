/*
 * Topic: NavigableSet - Inclusive and Exclusive Range Operations
 *
 * Question:
 * Demonstrate subSet(), headSet() and tailSet()
 * using inclusive and exclusive boundaries.
 *
 * Important Notes:
 * - Inclusive true includes the boundary element.
 * - Inclusive false excludes the boundary element.
 * - Range methods return backed views.
 * - Changes through views affect the original set.
 */

import java.util.NavigableSet;
import java.util.TreeSet;

public class NavigableSetInclusiveExclusiveRanges {

    public static void main(String[] args) {

        // 1. Creating NavigableSet
        NavigableSet<Integer> numbers = new TreeSet<>();

        // 2. Adding elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        numbers.add(60);

        System.out.println("Original Set: " + numbers);

        // 3. SubSet ranges
        System.out.println(
                "SubSet Inclusive: " + numbers.subSet(20, true, 50, true)
        );

        System.out.println(
                "SubSet Exclusive: " + numbers.subSet(20, false, 50, false)
        );

        // 4. HeadSet ranges
        System.out.println(
                "HeadSet Inclusive: " + numbers.headSet(40, true)
        );

        System.out.println(
                "HeadSet Exclusive: " + numbers.headSet(40, false)
        );

        // 5. TailSet ranges
        System.out.println(
                "TailSet Inclusive: " + numbers.tailSet(30, true)
        );

        System.out.println(
                "TailSet Exclusive: " + numbers.tailSet(30, false)
        );
    }
}

/*
 * Expected Output:
 *
 * Original Set: [10, 20, 30, 40, 50, 60]
 * SubSet Inclusive: [20, 30, 40, 50]
 * SubSet Exclusive: [30, 40]
 * HeadSet Inclusive: [10, 20, 30, 40]
 * HeadSet Exclusive: [10, 20, 30]
 * TailSet Inclusive: [30, 40, 50, 60]
 * TailSet Exclusive: [40, 50, 60]
 *
 * Time Complexity:
 * Range view creation - O(log n)
 *
 * Space Complexity:
 * O(1) additional space for each backed view
 */