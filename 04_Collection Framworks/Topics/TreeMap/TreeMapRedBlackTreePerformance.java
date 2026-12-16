package Topics.TreeMap;

import java.util.TreeMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class TreeMapRedBlackTreePerformance {

    // Topic: TreeMap - Red-Black Tree and Performance
    // Question: Compare TreeMap, HashMap and LinkedHashMap operations and ordering.
    // Important Notes:
    // 1. TreeMap internally uses a Red-Black Tree.
    // 2. Red-Black Tree is a self-balancing Binary Search Tree.
    // 3. TreeMap maintains sorted key order.
    // 4. TreeMap put, get and remove take O(log n).
    // 5. HashMap and LinkedHashMap have average O(1) basic operations.
    // 6. This program demonstrates behaviour, not a reliable benchmark.

    public static void main(String[] args) {

        // 1. Create Maps
        TreeMap<Integer, String> treeMap = new TreeMap<>();
        HashMap<Integer, String> hashMap = new HashMap<>();
        LinkedHashMap<Integer, String> linkedMap = new LinkedHashMap<>();

        // 2. Insert Entries
        treeMap.put(30, "C++");
        treeMap.put(10, "Java");
        treeMap.put(40, "Python");
        treeMap.put(20, "JavaScript");

        hashMap.put(30, "C++");
        hashMap.put(10, "Java");
        hashMap.put(40, "Python");
        hashMap.put(20, "JavaScript");

        linkedMap.put(30, "C++");
        linkedMap.put(10, "Java");
        linkedMap.put(40, "Python");
        linkedMap.put(20, "JavaScript");

        // 3. Display Ordering
        System.out.println("TreeMap: " + treeMap);
        System.out.println("HashMap: " + hashMap);
        System.out.println("LinkedHashMap: " + linkedMap);

        // 4. Search Operation
        System.out.println("TreeMap get(20): " + treeMap.get(20));
        System.out.println("HashMap get(20): " + hashMap.get(20));
        System.out.println("LinkedHashMap get(20): " + linkedMap.get(20));

        // 5. Remove Operation
        treeMap.remove(30);
        hashMap.remove(30);
        linkedMap.remove(30);

        System.out.println("TreeMap After Removal: " + treeMap);
        System.out.println("HashMap After Removal: " + hashMap);
        System.out.println("LinkedHashMap After Removal: " + linkedMap);

        // 6. TreeMap Sorted Traversal
        System.out.println("TreeMap Sorted Traversal:");

        for (Map.Entry<Integer, String> entry : treeMap.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}

/*
Expected Output:

TreeMap: {10=Java, 20=JavaScript, 30=C++, 40=Python}
HashMap: { ... }
LinkedHashMap: {30=C++, 10=Java, 40=Python, 20=JavaScript}

TreeMap get(20): JavaScript
HashMap get(20): JavaScript
LinkedHashMap get(20): JavaScript

TreeMap After Removal: {10=Java, 20=JavaScript, 40=Python}
HashMap After Removal: { ... }
LinkedHashMap After Removal: {10=Java, 40=Python, 20=JavaScript}

TreeMap Sorted Traversal:
10 = Java
20 = JavaScript
40 = Python

Note:
HashMap iteration order is unspecified, so its exact output
is intentionally not fixed.

Time Complexity:
TreeMap put/get/remove       - O(log n)
HashMap put/get/remove       - Average O(1)
LinkedHashMap put/get/remove - Average O(1)
TreeMap traversal            - O(n)

Space Complexity:
Each Map - O(n)
*/