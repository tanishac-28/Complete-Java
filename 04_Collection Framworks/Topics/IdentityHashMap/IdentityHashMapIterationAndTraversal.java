package Topics.IdentityHashMap;
// Topic: IdentityHashMap Iteration and Traversal
// Question: Traverse entries using keySet, values, entrySet and forEach.
// Important Notes:
// 1. Iteration order is not guaranteed.
// 2. entrySet provides key-value pairs.
// 3. setValue updates the existing entry.

import java.util.IdentityHashMap;
import java.util.Map;

public class IdentityHashMapIterationAndTraversal {
    public static void main(String[] args) {

        // 1. Create Map
        IdentityHashMap<String, Integer> map = new IdentityHashMap<>();

        map.put(new String("Java"), 100);
        map.put(new String("Python"), 200);
        map.put(new String("C++"), 300);

        // 2. Traverse Keys
        System.out.println("Keys:");

        for (String key : map.keySet()) {
            System.out.println(key);
        }

        // 3. Traverse Values
        System.out.println("Values:");

        for (Integer value : map.values()) {
            System.out.println(value);
        }

        // 4. Traverse Entries
        System.out.println("Entries:");

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // 5. Update Entry
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getKey().equals("Java")) {
                entry.setValue(500);
            }
        }

        // 6. Traverse Using ForEach
        System.out.println("After Update:");

        map.forEach((key, value) ->
                System.out.println(key + ": " + value));
    }
}

/*
Expected Output:

Keys, Values and Entries:
All three entries will be displayed.
Their order is not guaranteed.

After Update:
Java: 500
Python: 200
C++: 300

Time Complexity: O(n) for complete traversal.
Space Complexity: O(n)
*/