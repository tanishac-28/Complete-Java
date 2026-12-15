/*
 * Topic: Queue Interface - Null Handling
 *
 * Question:
 * Demonstrate null insertion behaviour in LinkedList,
 * ArrayDeque and PriorityQueue.
 *
 * Important Notes:
 * - LinkedList allows null.
 * - ArrayDeque does not allow null.
 * - PriorityQueue does not allow null.
 * - Queue implementations have different null policies.
 */

import java.util.Queue;
import java.util.LinkedList;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

public class QueueNullHandling {

    public static void main(String[] args) {

        // 1. LinkedList Queue
        Queue<Integer> linkedQueue = new LinkedList<>();

        linkedQueue.offer(10);
        linkedQueue.offer(null);

        System.out.println("LinkedList Queue: " + linkedQueue);

        // 2. ArrayDeque Queue
        Queue<Integer> arrayQueue = new ArrayDeque<>();

        arrayQueue.offer(20);

        try {
            arrayQueue.offer(null);
        } catch (NullPointerException e) {
            System.out.println("ArrayDeque does not allow null");
        }

        System.out.println("ArrayDeque: " + arrayQueue);

        // 3. PriorityQueue
        Queue<Integer> priorityQueue = new PriorityQueue<>();

        priorityQueue.offer(30);

        try {
            priorityQueue.offer(null);
        } catch (NullPointerException e) {
            System.out.println("PriorityQueue does not allow null");
        }

        System.out.println("PriorityQueue: " + priorityQueue);
    }
}

/*
 * Expected Output:
 *
 * LinkedList Queue: [10, null]
 * ArrayDeque does not allow null
 * ArrayDeque: [20]
 * PriorityQueue does not allow null
 * PriorityQueue: [30]
 *
 * Time Complexity:
 * LinkedList offer() - O(1)
 * ArrayDeque offer() - Amortized O(1)
 * PriorityQueue offer() - O(log n)
 *
 * Space Complexity:
 * O(n)
 */