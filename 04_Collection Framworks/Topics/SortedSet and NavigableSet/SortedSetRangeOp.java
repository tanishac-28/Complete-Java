/*
 * Topic: SortedSet - Range Operations
 *
 * Question:
 * Demonstrate headSet(), tailSet() and subSet()
 * to retrieve elements within specific ranges.
 *
 * Important Notes:
 * - headSet() returns elements smaller than the given element.
 * - tailSet() returns elements greater than or equal to the given element.
 * - subSet() returns elements within the specified range.
 * - These methods return backed views, not independent copies.
 */

import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetRangeOp {

    public static void main(String[] args) {

        // 1. Creating SortedSet
        SortedSet<Integer> numbers = new TreeSet<>();

        // 2. Adding elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        numbers.add(60);

        System.out.println("Original Set: " + numbers);

        // 3. HeadSet operation
        SortedSet<Integer> head = numbers.headSet(40);
        System.out.println("HeadSet: " + head);

        // 4. TailSet operation
        SortedSet<Integer> tail = numbers.tailSet(30);
        System.out.println("TailSet: " + tail);

        // 5. SubSet operation
        SortedSet<Integer> sub = numbers.subSet(20, 50);
        System.out.println("SubSet: " + sub);

        // 6. Modifying range view
        head.remove(20);

        System.out.println("After View Removal: " + numbers);

        // 7. Adding through range view
        head.add(35);

        System.out.println("After View Addition: " + numbers);
    }
}

/*
 * Expected Output:
 *
 * Original Set: [10, 20, 30, 40, 50, 60]
 * HeadSet: [10, 20, 30]
 * TailSet: [30, 40, 50, 60]
 * SubSet: [20, 30, 40]
 * After View Removal: [10, 30, 40, 50, 60]
 * After View Addition: [10, 30, 35, 40, 50, 60]
 *
 * Time Complexity:
 * Range view creation - O(log n)
 * Removal through view - O(log n)
 * Addition through view - O(log n)
 *
 * Space Complexity:
 * O(1) additional space for each backed view
 */