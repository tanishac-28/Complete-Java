package Topics.NavigableMap;

// Topic: NavigableMap - Iteration and Edge Cases

// Question: Demonstrate iteration, iterator removal, null handling,
// duplicate keys and custom ordering.

// Important Notes:
// 1. TreeMap does not allow null keys with natural ordering.
// 2. Null values are allowed.
// 3. Duplicate keys replace old values.
// 4. TreeMap iterators are fail-fast (best-effort).
// 5. Iterator.remove() safely removes the current entry.

import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapIterationAndEdgeCases {

    public static void main(String[] args) {

        // 1. Create map
        NavigableMap<Integer, String> map = new TreeMap<>();

        // 2. Insert elements
        map.put(30, "Java");
        map.put(10, "Python");
        map.put(20, "SQL");
        map.put(20, "Updated SQL");
        map.put(40, null);

        // 3. Entry iteration
        System.out.println("Entry iteration:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // 4. Iterator removal
        Iterator<Map.Entry<Integer, String>> iterator =
                map.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<Integer, String> entry = iterator.next();

            if (entry.getKey() == 30) {
                iterator.remove();
            }
        }

        // 5. Display after removal
        System.out.println("After iterator removal: " + map);

        // 6. Null key handling
        try {
            map.put(null, "Test");
        } catch (NullPointerException e) {
            System.out.println("Null key not allowed");
        }

        // 7. Custom ordering
        NavigableMap<Integer, String> reverseMap =
                new TreeMap<>(Comparator.reverseOrder());

        reverseMap.put(10, "A");
        reverseMap.put(20, "B");
        reverseMap.put(30, "C");

        System.out.println("Custom ordering: " + reverseMap);
    }
}

/*
Expected Output:
Entry iteration:
10 = Python
20 = Updated SQL
30 = Java
40 = null
After iterator removal: {10=Python, 20=Updated SQL, 40=null}
Null key not allowed
Custom ordering: {30=C, 20=B, 10=A}

Time Complexity:
Insertion/removal: O(log n)
Traversal: O(n)
ContainsKey: O(log n)

Space Complexity: O(n)
*/





