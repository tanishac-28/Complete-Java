package Topics.Collections_Framwork;

// Topic: Collection Interface References

// Question:
// Create different collection objects using interface references.
// Perform operations and display their elements.

import java.util.*;

public class CollectionInterfaceReferences {

    public static void main(String[] args) {

        // List reference
        List<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        // Set reference
        Set<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);

        // Queue reference
        Queue<Integer> queue = new LinkedList<>();

        queue.add(10);
        queue.add(20);
        queue.add(30);

        // Map reference
        Map<Integer, String> map = new HashMap<>();

        map.put(1, "Java");
        map.put(2, "Python");

        // Display
        System.out.println("List: " + list);
        System.out.println("Set: " + set);
        System.out.println("Queue: " + queue);
        System.out.println("Map: " + map);
    }
}

/*
Output (one possible output):

List: [10, 20, 30]
Set: [20, 10, 30]
Queue: [10, 20, 30]
Map: {1=Java, 2=Python}

Explanation:

1. List, Set, Queue and Map are interfaces.
2. ArrayList, HashSet, LinkedList and HashMap
   are concrete implementations.
3. Interface references provide flexibility.
4. We can change the implementation with less
   impact on the rest of the code.

Important:
Map is NOT a child interface of Collection.

Time Complexity:
Insertion: Depends on implementation.
Display: O(n) for n elements.

Space Complexity: O(n)
*/