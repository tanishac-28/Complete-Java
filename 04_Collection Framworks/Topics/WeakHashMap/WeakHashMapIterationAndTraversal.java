package Topics.WeakHashMap;

// Topic: WeakHashMap Iteration and Traversal
// Question: Traverse WeakHashMap using keySet(), values()
//            and entrySet().

// Important Notes:
// 1. keySet() returns keys.
// 2. values() returns values.
// 3. entrySet() returns key-value pairs.
// 4. Iteration order is not guaranteed.

import java.util.Map;
import java.util.WeakHashMap;

public class WeakHashMapIterationAndTraversal {

    public static void main(String[] args) {

        // 1. Create map
        WeakHashMap<Integer, String> map = new WeakHashMap<>();

        // 2. Insert elements
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");

        // 3. Traverse keys
        System.out.println("Keys:");

        for (Integer key : map.keySet()) {
            System.out.println(key);
        }

        // 4. Traverse values
        System.out.println("Values:");

        for (String value : map.values()) {
            System.out.println(value);
        }

        // 5. Traverse entries
        System.out.println("Entries:");

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(
                    entry.getKey() + " = " + entry.getValue()
            );
        }
    }
}

/*
Expected Output:
Keys:
1
2
3

Values:
Java
Python
C++

Entries:
1 = Java
2 = Python
3 = C++

Note:
Actual iteration order may differ.

Time Complexity: O(n)
Space Complexity: O(n)
*/