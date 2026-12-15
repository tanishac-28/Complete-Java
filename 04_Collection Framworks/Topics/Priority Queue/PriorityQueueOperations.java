/*
 * Topic: PriorityQueue - Basic Operations
 *
 * Question:
 * Demonstrate creation, insertion, retrieval, removal,
 * searching and size operations in PriorityQueue.
 *
 * Important Notes:
 * 1. PriorityQueue uses natural ordering by default.
 * 2. Smallest element gets highest priority.
 * 3. Duplicate elements are allowed.
 * 4. Null elements are not allowed.
 * 5. PriorityQueue is not thread-safe.
 */

import java.util.PriorityQueue;

public class PriorityQueueOperations {

    public static void main(String[] args) {

        // 1. Creating PriorityQueue
        PriorityQueue<Integer> queue = new PriorityQueue<>();

        // 2. Adding elements
        queue.offer(40);
        queue.offer(10);
        queue.offer(30);
        queue.offer(20);

        // 3. Displaying Queue
        System.out.println("PriorityQueue: " + queue);

        // 4. Checking highest priority
        System.out.println("Peek: " + queue.peek());

        // 5. Checking size
        System.out.println("Size: " + queue.size());

        // 6. Searching element
        System.out.println("Contains 30: " + queue.contains(30));

        // 7. Removing highest priority
        System.out.println("Poll: " + queue.poll());

        // 8. Displaying after removal
        System.out.println("After Poll: " + queue);

        // 9. Removing specific element
        System.out.println("Remove 30: " + queue.remove(30));

        // 10. Displaying final Queue
        System.out.println("Final Queue: " + queue);

        // 11. Checking empty status
        System.out.println("Is Empty: " + queue.isEmpty());
    }
}

/*
 * Possible Output:

PriorityQueue: [10, 20, 30, 40]
Peek: 10
Size: 4
Contains 30: true
Poll: 10
After Poll: [20, 40, 30]
Remove 30: true
Final Queue: [20, 40]
Is Empty: false

Note:
PriorityQueue's internal display order is not guaranteed
to be fully sorted.

Time Complexity:
- offer(): O(log n)
- poll(): O(log n)
- peek(): O(1)
- contains(): O(n)
- remove(Object): O(n)

Space Complexity: O(n)
*/