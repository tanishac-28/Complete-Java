/*
 * Topic: PriorityQueue - Iteration
 *
 * Question:
 * Demonstrate different ways to iterate over PriorityQueue
 * and understand the difference between iteration and polling.
 *
 * Important Notes:
 * 1. Iterator does not guarantee priority order.
 * 2. Enhanced for loop also does not guarantee priority order.
 * 3. poll() retrieves elements in priority order.
 * 4. Iteration does not remove elements.
 */

import java.util.PriorityQueue;
import java.util.Iterator;

public class PriorityQueueIteration {

    public static void main(String[] args) {

        // 1. Creating PriorityQueue
        PriorityQueue<Integer> queue = new PriorityQueue<>();

        // 2. Adding elements
        queue.offer(40);
        queue.offer(10);
        queue.offer(30);
        queue.offer(20);

        // 3. Iterating using for loop
        System.out.println("For Loop:");

        Object[] elements = queue.toArray();

        for (int i = 0; i < elements.length; i++) {
            System.out.println(elements[i]);
        }

        // 4. Iterating using Iterator
        System.out.println("\nIterator:");

        Iterator<Integer> iterator = queue.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // 5. Checking Queue after iteration
        System.out.println("\nAfter Iteration: " + queue);

        // 6. Removing in priority order
        System.out.println("\nPriority Order:");

        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
    }
}

/*
 * Possible Output:

For Loop:
10
20
30
40

Iterator:
10
20
30
40

After Iteration: [10, 20, 30, 40]

Priority Order:
10
20
30
40

Note:
The iteration output shown is one possible internal arrangement.
Do not depend on this order. Only poll() guarantees
removal according to the Queue's priority ordering.

Time Complexity:
- Iterator traversal: O(n)
- toArray(): O(n)
- poll(): O(log n)

Space Complexity:
- Iteration: O(1) auxiliary space
- toArray(): O(n) auxiliary space
*/