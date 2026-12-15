/*
 * Topic: Deque - Iteration and Descending Iterator
 *
 * Question:
 * Demonstrate normal iteration, descending iteration,
 * Iterator removal and forEach() in ArrayDeque.
 *
 * Important Notes:
 * 1. iterator() traverses from front to rear.
 * 2. descendingIterator() traverses from rear to front.
 * 3. Iterator.remove() safely removes the current element.
 * 4. Direct structural modification during iteration
 *    may cause ConcurrentModificationException.
 */

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

public class DequeIterationAndDescendingIterator {

    public static void main(String[] args) {

        // 1. Creating Deque
        Deque<Integer> deque = new ArrayDeque<>();

        // 2. Adding elements
        deque.addLast(10);
        deque.addLast(20);
        deque.addLast(30);
        deque.addLast(40);

        // 3. Normal iteration
        System.out.println("Normal Iteration:");

        Iterator<Integer> iterator = deque.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // 4. Descending iteration
        System.out.println("\nDescending Iteration:");

        Iterator<Integer> descendingIterator =
                deque.descendingIterator();

        while (descendingIterator.hasNext()) {
            System.out.println(descendingIterator.next());
        }

        // 5. Removing elements using Iterator
        Iterator<Integer> removeIterator = deque.iterator();

        while (removeIterator.hasNext()) {
            int value = removeIterator.next();

            if (value == 20) {
                removeIterator.remove();
            }
        }

        // 6. Displaying after removal
        System.out.println("\nAfter Iterator Removal: " + deque);

        // 7. Using forEach
        System.out.println("\nUsing forEach:");

        deque.forEach(value -> System.out.println(value));
    }
}

/*
 * Expected Output:

Normal Iteration:
10
20
30
40

Descending Iteration:
40
30
20
10

After Iterator Removal: [10, 30, 40]

Using forEach:
10
30
40

Time Complexity:
- Normal iteration: O(n)
- Descending iteration: O(n)
- Iterator removal: O(1) for ArrayDeque iterator removal
- forEach(): O(n)

Space Complexity:
- Iteration: O(1) auxiliary space
*/