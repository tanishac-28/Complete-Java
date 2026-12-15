package Topics.Collections_Framwork;

// Topic: Duplicate Handling in Collections

// Question:
// Add duplicate elements to ArrayList, HashSet and HashMap.
// Observe how each collection handles duplicates.

import java.util.*;

public class DuplicateHandling {

    public static void main(String[] args) {

        // ArrayList
        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(10);
        list.add(30);

        // HashSet
        HashSet<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(10);
        set.add(30);

        // HashMap
        HashMap<Integer, String> map = new HashMap<>();

        map.put(1, "Java");
        map.put(2, "Python");
        map.put(1, "C++");

        // Display
        System.out.println("ArrayList: " + list);
        System.out.println("HashSet: " + set);
        System.out.println("HashMap: " + map);
    }
}

/*
Output:

ArrayList: [10, 20, 10, 30]
HashSet: [20, 10, 30]
HashMap: {1=C++, 2=Python}

Explanation:
1. ArrayList allows duplicate elements.
2. HashSet does not allow duplicate elements.
3. HashMap does not allow duplicate keys.
4. When an existing key is inserted again,
   its previous value gets replaced.

Note:
HashSet and HashMap iteration order is not guaranteed.
*/