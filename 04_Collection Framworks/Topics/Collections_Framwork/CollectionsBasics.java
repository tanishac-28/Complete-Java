package Topics.Collections_Framwork;


// Topic: Collection Framework Basics

// Question:
// Create ArrayList, HashSet, Queue and HashMap.
// Add elements and display all collections.

import java.util.*;

public class CollectionsBasics {

    public static void main(String[] args) {

        // ArrayList
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);

        // HashSet
        HashSet<Integer> set = new HashSet<>();
        set.add(10);
        set.add(20);
        set.add(30);

        // Queue
        Queue<Integer> queue = new LinkedList<>();
        queue.add(10);
        queue.add(20);
        queue.add(30);

        // HashMap
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Java");
        map.put(2, "Python");

        // Display
        System.out.println("ArrayList: " + list);
        System.out.println("HashSet: " + set);
        System.out.println("Queue: " + queue);
        System.out.println("HashMap: " + map);
    }
}

/*
Output:

ArrayList: [10, 20, 30]
HashSet: [10, 20, 30]
Queue: [10, 20, 30]
HashMap: {1=Java, 2=Python}

Note:
HashSet and HashMap order is not guaranteed.
*/