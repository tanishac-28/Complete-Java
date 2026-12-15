/*
 * Topic: Queue Interface - Implementations Comparison
 *
 * Question:
 * Compare LinkedList, ArrayDeque, PriorityQueue and ArrayBlockingQueue
 * based on ordering, capacity and thread-safety.
 *
 * Important Notes:
 * 1. LinkedList and ArrayDeque generally follow FIFO ordering.
 * 2. PriorityQueue follows priority-based ordering.
 * 3. ArrayBlockingQueue has a fixed capacity.
 * 4. LinkedList and ArrayDeque are not thread-safe.
 * 5. ArrayBlockingQueue is thread-safe.
 * 6. PriorityQueue iterator does not guarantee sorted order.
 */

import java.util.Queue;
import java.util.LinkedList;
import java.util.ArrayDeque;
import java.util.PriorityQueue;
import java.util.concurrent.ArrayBlockingQueue;

public class QueueImplementationComparison {

    public static void main(String[] args) {

        // 1. Creating LinkedList Queue
        Queue<Integer> linkedQueue = new LinkedList<>();


        // 2. Adding elements
        linkedQueue.offer(30);
        linkedQueue.offer(10);
        linkedQueue.offer(20);


        // 3. Displaying LinkedList Queue
        System.out.println("LinkedList: " + linkedQueue);


        // 4. Creating ArrayDeque Queue
        Queue<Integer> arrayQueue = new ArrayDeque<>();


        // 5. Adding elements
        arrayQueue.offer(30);
        arrayQueue.offer(10);
        arrayQueue.offer(20);


        // 6. Displaying ArrayDeque Queue
        System.out.println("ArrayDeque: " + arrayQueue);


        // 7. Creating PriorityQueue
        Queue<Integer> priorityQueue = new PriorityQueue<>();

        
        // 8. Adding elements
        priorityQueue.offer(30);
        priorityQueue.offer(10);
        priorityQueue.offer(20);


        // 9. Displaying PriorityQueue
        System.out.println("PriorityQueue: " + priorityQueue);


        // 10. Removing by priority
        System.out.print("Priority Removal: ");

        while (!priorityQueue.isEmpty()) {
            System.out.print(priorityQueue.poll() + " ");
        }


        // 11. Creating bounded Queue
        Queue<Integer> boundedQueue = new ArrayBlockingQueue<>(2);

        
        // 12. Adding within capacity
        System.out.println("\n\nArrayBlockingQueue:");
        System.out.println(boundedQueue.offer(100));
        System.out.println(boundedQueue.offer(200));

        
        // 13. Adding beyond capacity
        System.out.println("Adding third element: " + boundedQueue.offer(300));

        
        // 14. Displaying bounded Queue
        System.out.println("Elements: " + boundedQueue);
    }
}

/*
 * Expected Output:

LinkedList: [30, 10, 20]
ArrayDeque: [30, 10, 20]
PriorityQueue: [10, 30, 20]
Priority Removal: 10 20 30

ArrayBlockingQueue:
true
true
Adding third element: false
Elements: [100, 200]

Note:
PriorityQueue's displayed internal order is not guaranteed.
Only repeated poll() demonstrates priority order.

Time Complexity:
- LinkedList offer: O(1)
- ArrayDeque offer: Amortized O(1)
- PriorityQueue offer: O(log n)
- PriorityQueue poll: O(log n)
- ArrayBlockingQueue offer: O(1)

Space Complexity:
- O(n) for storing n elements.
*/