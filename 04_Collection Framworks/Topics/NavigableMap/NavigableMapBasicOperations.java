package Topics.NavigableMap;

// Topic: NavigableMap - Basic Operations
// Question: Demonstrate basic NavigableMap operations.
// Important Notes:
// 1. NavigableMap extends SortedMap.
// 2. TreeMap implements NavigableMap.
// 3. Keys are stored in sorted order.

import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapBasicOperations {

    public static void main(String[] args) {

        // 1. Create map
        NavigableMap<Integer, String> map = new TreeMap<>();

        // 2. Insert elements
        map.put(30, "Java");
        map.put(10, "Python");
        map.put(40, "C++");
        map.put(20, "SQL");

        // 3. Display map
        System.out.println("NavigableMap: " + map);

        // 4. Access value
        System.out.println("Value at 20: " + map.get(20));

        // 5. Check key
        System.out.println("Contains 30: " + map.containsKey(30));

        // 6. Remove element
        map.remove(40);

        // 7. Final map
        System.out.println("After removal: " + map);
    }
}

/*
Expected Output:
NavigableMap: {10=Python, 20=SQL, 30=Java, 40=C++}
Value at 20: SQL
Contains 30: true
After removal: {10=Python, 20=SQL, 30=Java}

Time Complexity:
put/get/remove: O(log n)
containsKey: O(log n)

Space Complexity: O(n)
*/