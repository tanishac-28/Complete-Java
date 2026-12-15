/*
 * Topic: PriorityQueue - Internal Working
 *
 * Question:
 * Demonstrate Min-Heap structure, insertion, removal,
 * and internal ordering of PriorityQueue.
 *
 * Important Notes:
 * 1. PriorityQueue is internally implemented using a binary heap.
 * 2. Natural ordering creates a Min-Heap.
 * 3. Parent index = (i - 1) / 2.
 * 4. Left child index = (2 * i) + 1.
 * 5. Right child index = (2 * i) + 2.
 * 6. Insertion uses sift-up.
 * 7. Removal of root uses sift-down.
 * 8. Internal array is not completely sorted.
 * 9. Capacity grows automatically when required.
 */

import java.util.PriorityQueue;
import java.util.Comparator;

public class PriorityQueueInternalWorking {

    public static void main(String[] args) {

        // 1. Creating Min-Heap
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();


        // 2. Inserting elements
        minHeap.offer(40);
        minHeap.offer(20);
        minHeap.offer(30);
        minHeap.offer(10);
        minHeap.offer(50);


        // 3. Displaying heap structure
        System.out.println("Min-Heap: " + minHeap);


        // 4. Accessing root
        System.out.println("Root Element: " + minHeap.peek());


        // 5. Removing root
        System.out.println("Removed Root: " + minHeap.poll());


        // 6. Displaying after removal
        System.out.println("After Removal: " + minHeap);


        // 7. Creating Max-Heap
        PriorityQueue<Integer> maxHeap =
                new PriorityQueue<>(Comparator.reverseOrder());


        // 8. Inserting elements
        maxHeap.offer(40);
        maxHeap.offer(20);
        maxHeap.offer(30);
        maxHeap.offer(10);
        maxHeap.offer(50);


        // 9. Displaying Max-Heap
        System.out.println("Max-Heap: " + maxHeap);


        // 10. Accessing maximum element
        System.out.println("Maximum Element: " + maxHeap.peek());


        // 11. Removing maximum element
        System.out.println("Removed Maximum: " + maxHeap.poll());

        
        // 12. Displaying final Max-Heap
        System.out.println("After Removal: " + maxHeap);
    }
}

/*
 * Possible Output:

Min-Heap: [10, 20, 30, 40, 50]
Root Element: 10
Removed Root: 10
After Removal: [20, 40, 30, 50]
Max-Heap: [50, 40, 30, 10, 20]
Maximum Element: 50
Removed Maximum: 50
After Removal: [40, 20, 30, 10]

Note:
Heap's internal array representation can vary.
Do not assume that all elements are sorted.

Time Complexity:
- Insertion: O(log n)
- Root removal: O(log n)
- Peek: O(1)
- Searching: O(n)

Space Complexity: O(n)
*/