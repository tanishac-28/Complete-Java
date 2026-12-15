/*
 * Topic: NavigableSet - Polling Operations
 *
 * Question:
 * Demonstrate pollFirst() and pollLast() to retrieve
 * and remove the first and last elements.
 *
 * Important Notes:
 * - pollFirst() removes and returns the smallest element.
 * - pollLast() removes and returns the largest element.
 * - Both return null when the set is empty.
 * - poll() operations modify the original set.
 */

import java.util.NavigableSet;
import java.util.TreeSet;

public class NavigableSetPollingOp {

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

        // 3. Polling first
        System.out.println("Polled First: " + numbers.pollFirst());

        // 4. Polling last
        System.out.println("Polled Last: " + numbers.pollLast());

        // 5. Displaying remaining elements
        System.out.println("Remaining Set: " + numbers);

        // 6. Empty set polling
        numbers.clear();

        System.out.println("Empty pollFirst: " + numbers.pollFirst());
        System.out.println("Empty pollLast: " + numbers.pollLast());
    }
}

/*
 * Expected Output:
 *
 * Original Set: [10, 20, 30, 40, 50]
 * Polled First: 10
 * Polled Last: 50
 * Remaining Set: [20, 30, 40]
 * Empty pollFirst: null
 * Empty pollLast: null
 *
 * Time Complexity:
 * pollFirst() - O(log n)
 * pollLast() - O(log n)
 * clear() - O(n)
 *
 * Space Complexity:
 * O(n)
 */