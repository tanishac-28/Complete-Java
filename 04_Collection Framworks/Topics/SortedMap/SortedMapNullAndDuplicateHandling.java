package Topics.SortedMap;

// Topic: SortedMap Null and Duplicate Handling
// Question: Demonstrate duplicate keys, duplicate values, null keys and null values.
// Important Notes:
// 1. TreeMap natural ordering does not allow null keys.
// 2. Null values are allowed.
// 3. Duplicate keys replace old values.
// 4. Duplicate values are allowed.

import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapNullAndDuplicateHandling {

    public static void main(String[] args) {

        // 1. Create map
        SortedMap<Integer, String> map = new TreeMap<>();

        // 2. Insert entries
        map.put(10, "Java");
        map.put(20, "Python");

        // 3. Duplicate key
        map.put(10, "Spring Boot");

        // 4. Duplicate value
        map.put(30, "Python");

        System.out.println("Map: " + map);

        // 5. Null value
        map.put(40, null);

        System.out.println("Null Value: " + map);

        // 6. Null key
        try {
            map.put(null, "SQL");
        } catch (NullPointerException e) {
            System.out.println("Null key is not allowed");
        }

        // 7. Final map
        System.out.println("Final Map: " + map);
    }
}

/*
Expected Output:
Map: {10=Spring Boot, 20=Python, 30=Python}
Null Value: {10=Spring Boot, 20=Python, 30=Python, 40=null}
Null key is not allowed
Final Map: {10=Spring Boot, 20=Python, 30=Python, 40=null}

Time Complexity:
put(): O(log n)
Space Complexity: O(n)
*/