package Topics.LinkedHashMap;

import java.util.LinkedHashMap;
import java.util.Iterator;
import java.util.Map;

public class LinkedHashMapTraversalAndIterator {

    // Topic: LinkedHashMap - Traversal and Iterator

    // Question:
    // Demonstrate different traversal methods and safely
    // remove an entry using Iterator.

    // Important Notes:
    // 1. LinkedHashMap maintains insertion order.
    // 2. Iterator.remove() safely removes the current entry.
    // 3. entrySet() provides both key and value.

    public static void main(String[] args) {

        // 1. Create Map
        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");
        map.put(4, "SQL");

        // 2. Traverse Keys
        System.out.println("Keys:");

        for (Integer key : map.keySet()) {
            System.out.println(key);
        }

        // 3. Traverse Values
        System.out.println("\nValues:");

        for (String value : map.values()) {
            System.out.println(value);
        }

        // 4. Traverse Entries
        System.out.println("\nEntries:");

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // 5. Using forEach
        System.out.println("\nUsing forEach:");

        map.forEach((key, value) ->
                System.out.println(key + " = " + value));

        // 6. Iterator Removal
        Iterator<Map.Entry<Integer, String>> iterator =
                map.entrySet().iterator();

        while (iterator.hasNext()) {

            Map.Entry<Integer, String> entry = iterator.next();

            if (entry.getKey() == 2) {
                iterator.remove();
            }
        }

        System.out.println("\nAfter Iterator Removal: " + map);
    }
}

/*
Expected Output:

Keys:
1
2
3
4

Values:
Java
Python
C++
SQL

Entries:
1 = Java
2 = Python
3 = C++
4 = SQL

Using forEach:
1 = Java
2 = Python
3 = C++
4 = SQL

After Iterator Removal: {1=Java, 3=C++, 4=SQL}

Time Complexity:
Each full traversal - O(n)
Iterator removal - O(1) average

Space Complexity: O(n) for the map
*/