/*
 * Topic: ArrayDeque - Stack and Queue Behaviour
 *
 * Question:
 * Demonstrate how ArrayDeque can work as both Stack
 * and Queue using different methods.
 *
 * Important Notes:
 * 1. Stack follows LIFO.
 * 2. Queue follows FIFO.
 * 3. push() and pop() implement Stack behaviour.
 * 4. offer() and poll() implement Queue behaviour.
 * 5. ArrayDeque is generally preferred over legacy Stack.
 */

import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDequeStackAndQueue {

    public static void main(String[] args) {

        // 1. Creating Stack using ArrayDeque
        Deque<Integer> stack = new ArrayDeque<>();

        // 2. Pushing elements
        stack.push(10);
        stack.push(20);
        stack.push(30);

        // 3. Displaying Stack
        System.out.println("Stack: " + stack);

        // 4. Accessing top element
        System.out.println("Stack Peek: " + stack.peek());

        // 5. Removing top element
        System.out.println("Stack Pop: " + stack.pop());

        // 6. Displaying updated Stack
        System.out.println("After Pop: " + stack);

        // 7. Creating Queue using ArrayDeque
        Deque<Integer> queue = new ArrayDeque<>();

        // 8. Inserting elements
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        // 9. Displaying Queue
        System.out.println("\nQueue: " + queue);

        // 10. Accessing front element
        System.out.println("Queue Peek: " + queue.peek());

        // 11. Removing front element
        System.out.println("Queue Poll: " + queue.poll());

        // 12. Displaying updated Queue
        System.out.println("After Poll: " + queue);
    }
}

/*
 * Expected Output:

Stack: [30, 20, 10]
Stack Peek: 30
Stack Pop: 30
After Pop: [20, 10]

Queue: [10, 20, 30]
Queue Peek: 10
Queue Poll: 10
After Poll: [20, 30]

Time Complexity:
- push(): Amortized O(1)
- pop(): Amortized O(1)
- peek(): O(1)
- offer(): Amortized O(1)
- poll(): Amortized O(1)

Space Complexity: O(n)
*/