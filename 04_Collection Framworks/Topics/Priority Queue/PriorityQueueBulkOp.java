/*
 * Topic: PriorityQueue - Bulk Operations
 *
 * Question:
 * Demonstrate addAll(), containsAll(), removeAll(),
 * retainAll() and clear() methods in PriorityQueue.
 *
 * Important Notes:
 * 1. addAll() adds all elements from another collection.
 * 2. containsAll() checks whether all elements exist.
 * 3. removeAll() removes matching elements.
 * 4. retainAll() keeps only matching elements.
 * 5. clear() removes all elements.
 */

import java.util.PriorityQueue;
import java.util.Arrays;
import java.util.List;

public class PriorityQueueBulkOp {

    public static void main(String[] args) {

        // 1. Creating PriorityQueue
        PriorityQueue<Integer> queue = new PriorityQueue<>();

        // 2. Adding initial elements
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);

        // 3. Creating another collection
        List<Integer> numbers = Arrays.asList(30, 40, 50, 60);

        // 4. Adding all elements
        queue.addAll(numbers);
        System.out.println("After addAll: " + queue);

        // 5. Checking all elements
        System.out.println("Contains All: " +
                queue.containsAll(numbers));

        // 6. Removing matching elements
        queue.removeAll(Arrays.asList(20, 40));
        System.out.println("After removeAll: " + queue);

        // 7. Retaining matching elements
        queue.retainAll(Arrays.asList(10, 50));
        System.out.println("After retainAll: " + queue);

        // 8. Clearing Queue
        queue.clear();
        System.out.println("After clear: " + queue);

        // 9. Checking empty status
        System.out.println("Is Empty: " + queue.isEmpty());
    }
}

/*
 * Possible Output:

After addAll: [10, 20, 30, 40, 50, 60]
Contains All: true
After removeAll: [10, 30, 50, 60]
After retainAll: [10, 50]
After clear: []
Is Empty: true

Note:
PriorityQueue's internal display order is not guaranteed
to be sorted.

Time Complexity:
- addAll(): Depends on collection size and implementation.
- containsAll(): O(n * m) worst-case for n queue elements
  and m searched elements.
- removeAll(): Depends on collection sizes.
- retainAll(): Depends on collection sizes.
- clear(): O(n)

Space Complexity: O(n)
*/