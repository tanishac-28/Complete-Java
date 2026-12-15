/*
 * Topic: PriorityQueue - Equal Priority Handling
 *
 * Question:
 * Demonstrate how PriorityQueue handles multiple objects
 * having equal priority.
 *
 * Important Notes:
 * 1. Equal priority elements are allowed.
 * 2. PriorityQueue does not guarantee FIFO for equal priorities.
 * 3. Equal priority elements may come out in any order.
 * 4. Use a secondary Comparator condition for deterministic ordering.
 */

import java.util.PriorityQueue;
import java.util.Comparator;

class Task {

    String name;
    int priority;

    Task(String name, int priority) {
        this.name = name;
        this.priority = priority;
    }

    public String toString() {
        return name + " - " + priority;
    }
}

public class PriorityQueueEqualPriority {

    public static void main(String[] args) {

        // 1. Creating PriorityQueue
        PriorityQueue<Task> tasks = new PriorityQueue<>(
            Comparator.comparingInt((Task task) -> task.priority)
                      .thenComparing(task -> task.name)
        );

        // 2. Adding tasks
        tasks.offer(new Task("Task C", 2));
        tasks.offer(new Task("Task A", 1));
        tasks.offer(new Task("Task B", 1));
        tasks.offer(new Task("Task D", 2));

        // 3. Removing by priority
        System.out.println("Tasks by Priority:");

        while (!tasks.isEmpty()) {
            System.out.println(tasks.poll());
        }
    }
}

/*
 * Expected Output:

Tasks by Priority:
Task A - 1
Task B - 1
Task C - 2
Task D - 2

Note:
The secondary name comparison determines the order
when priorities are equal. This is not FIFO behaviour.

Time Complexity:
- offer(): O(log n)
- poll(): O(log n)

Space Complexity: O(n)
*/