package Topics.LinkedHashMap;

import java.util.LinkedHashMap;

public class LinkedHashMapAccessOrder {

    // Topic: LinkedHashMap - Access Order

    // Question:
    // Demonstrate how accessing entries changes their
    // position when accessOrder is enabled.

    // Important Notes:
    // 1. true enables access order.
    // 2. Recently accessed entry moves to the end.
    // 3. Default accessOrder is false.

    public static void main(String[] args) {

        // 1. Create Map
        LinkedHashMap<Integer, String> map =
                new LinkedHashMap<>(16, 0.75f, true);

        // 2. Insert Entries
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");
        map.put(4, "JavaScript");

        System.out.println("Original Map: " + map);

        // 3. Access Entry
        map.get(2);

        System.out.println("After get(2): " + map);

        // 4. Access Another
        map.get(1);

        System.out.println("After get(1): " + map);

        // 5. Access Again
        map.get(3);

        System.out.println("After get(3): " + map);
    }
}

/*
Expected Output:

Original Map: {1=Java, 2=Python, 3=C++, 4=JavaScript}
After get(2): {1=Java, 3=C++, 4=JavaScript, 2=Python}
After get(1): {3=C++, 4=JavaScript, 2=Python, 1=Java}
After get(3): {4=JavaScript, 2=Python, 1=Java, 3=C++}

Time Complexity:
put() - O(1) average
get() - O(1) average

Space Complexity: O(n)
*/