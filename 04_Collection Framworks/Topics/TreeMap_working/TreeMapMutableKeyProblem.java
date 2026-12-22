package Topics.TreeMap_working;

import java.util.TreeMap;
import java.util.Comparator;

// Topic: TreeMap - Mutable Key Problem

// Question: Demonstrate how modifying a key's sorting field
// after insertion can break TreeMap searching and ordering.

// Important Notes:
// 1. TreeMap maintains keys according to Comparator or Comparable.
// 2. Do not modify fields used for key comparison after insertion.
// 3. Mutation can make get() and containsKey() unreliable.

class Task {

    int id;
    int priority;

    Task(int id, int priority) {
        this.id = id;
        this.priority = priority;
    }

    @Override
    public String toString() {
        return "Task ID: " + id + ", Priority: " + priority;
    }
}

public class TreeMapMutableKeyProblem {

    public static void main(String[] args) {

        // 1. Sort tasks by priority
        Comparator<Task> comparator = (t1, t2) ->
                Integer.compare(t1.priority, t2.priority);

        TreeMap<Task, String> tasks = new TreeMap<>(comparator);

        // 2. Insert tasks
        Task task1 = new Task(1, 20);
        Task task2 = new Task(2, 10);
        Task task3 = new Task(3, 30);

        tasks.put(task1, "Medium");
        tasks.put(task2, "Low");
        tasks.put(task3, "High");

        // 3. Display before modification
        System.out.println("Before Modification:");
        System.out.println(tasks);

        // 4. Modify a field used by Comparator
        task2.priority = 25;

        // 5. Search using the modified key
        System.out.println("\nAfter Modification:");

        System.out.println("Contains task2: " + tasks.containsKey(task2));
        System.out.println("Get task2: " + tasks.get(task2));

        // 6. Display TreeMap after modification
        System.out.println("\nTreeMap Entries:");

        for (Task task : tasks.keySet()) {
            System.out.println(task + " -> " + tasks.get(task));
        }
    }
}

/*
Expected Output:

Before Modification:
{Task ID: 2, Priority: 10=Low, Task ID: 1, Priority: 20=Medium, Task ID: 3, Priority: 30=High}

After Modification:
Contains task2: false
Get task2: null

TreeMap Entries:
Task ID: 2, Priority: 25 -> null
Task ID: 1, Priority: 20 -> Medium
Task ID: 3, Priority: 30 -> High

Time Complexity:
put()          - O(log n)
get()          - O(log n)
containsKey()  - O(log n)

Space Complexity:
O(n)
*/