package Topics.TreeMap;

import java.util.TreeMap;
import java.util.Map;

public class TreeMapDescendingAndTraversal {

    // Topic: TreeMap - Descending Map and Traversal
    // Question: Demonstrate descendingMap(), descendingKeySet(),
    // navigableKeySet() and different traversal methods.
    // Important Notes:
    // 1. descendingMap() returns a reverse-order backed view.
    // 2. descendingKeySet() returns keys in descending order.
    // 3. navigableKeySet() returns keys in ascending order.
    // 4. Changes in descendingMap() affect the original map.

    public static void main(String[] args) {

        // 1. Create TreeMap
        TreeMap<Integer, String> map = new TreeMap<>();

        map.put(10, "Java");
        map.put(20, "Python");
        map.put(30, "C++");
        map.put(40, "JavaScript");

        System.out.println("Original Map: " + map);

        // 2. Descending Map
        System.out.println("Descending Map: " + map.descendingMap());

        // 3. Descending Key Set
        System.out.println("Descending Keys: " + map.descendingKeySet());

        // 4. Ascending Key Set
        System.out.println("Ascending Keys: " + map.navigableKeySet());

        // 5. EntrySet Traversal
        System.out.println("EntrySet Traversal:");

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // 6. Descending Traversal
        System.out.println("Descending Traversal:");

        for (Map.Entry<Integer, String> entry : map.descendingMap().entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // 7. forEach Traversal
        System.out.println("forEach Traversal:");

        map.forEach((key, value) ->
                System.out.println(key + " = " + value)
        );

        // 8. Backed View Update
        Map<Integer, String> descending = map.descendingMap();
        descending.put(50, "Go");

        System.out.println("After Descending View Update: " + map);
    }
}

/*
Expected Output:

Original Map: {10=Java, 20=Python, 30=C++, 40=JavaScript}
Descending Map: {40=JavaScript, 30=C++, 20=Python, 10=Java}
Descending Keys: [40, 30, 20, 10]
Ascending Keys: [10, 20, 30, 40]

EntrySet Traversal:
10 = Java
20 = Python
30 = C++
40 = JavaScript

Descending Traversal:
40 = JavaScript
30 = C++
20 = Python
10 = Java

forEach Traversal:
10 = Java
20 = Python
30 = C++
40 = JavaScript

After Descending View Update: {10=Java, 20=Python, 30=C++, 40=JavaScript, 50=Go}

Time Complexity:
descendingMap()     - O(1) view creation
descendingKeySet()  - O(1) view creation
Traversal           - O(n)
put()               - O(log n)

Space Complexity:
TreeMap storage - O(n)
View creation   - O(1) auxiliary space
*/