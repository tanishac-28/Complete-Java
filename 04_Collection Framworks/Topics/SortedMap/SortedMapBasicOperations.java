package Topics.SortedMap;

// Topic: SortedMap Basic Operations
// Question: Perform basic Map operations using SortedMap.
// Important Notes:
// 1. SortedMap maintains sorted key order.
// 2. TreeMap is a common SortedMap implementation.
// 3. Duplicate keys replace previous values.

import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapBasicOperations {

    public static void main(String[] args) {

        // 1. Create map
        SortedMap<Integer, String> map = new TreeMap<>();

        // 2. Insert entries
        map.put(30, "Java");
        map.put(10, "Python");
        map.put(20, "SQL");

        // 3. Display map
        System.out.println("Map: " + map);

        // 4. Access value
        System.out.println("Get: " + map.get(20));

        // 5. Check key
        System.out.println("Contains Key: " + map.containsKey(10));

        // 6. Check value
        System.out.println("Contains Value: " + map.containsValue("Java"));

        // 7. Remove entry
        map.remove(20);

        // 8. Final map
        System.out.println("Final Map: " + map);

        // 9. Map size
        System.out.println("Size: " + map.size());
    }
}

/*
Expected Output:
Map: {10=Python, 20=SQL, 30=Java}
Get: SQL
Contains Key: true
Contains Value: true
Final Map: {10=Python, 30=Java}
Size: 2

Time Complexity:
put(), get(), remove(), containsKey(): O(log n)
containsValue(): O(n)

Space Complexity: O(n)
*/