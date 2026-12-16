package Topics.LinkedHashMap;

import java.util.LinkedHashMap;

public class LinkedHashMapInsertionOrder {

    // Topic: LinkedHashMap - Insertion Order

    // Question:
    // Demonstrate how LinkedHashMap maintains insertion order
    // when inserting new entries and updating existing keys.

    // Important Notes:
    // 1. Insertion order is maintained by default.
    // 2. Updating an existing key does not change its position.
    // 3. A new key is added at the end.

    public static void main(String[] args) {

        // 1. Create Map
        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        // 2. Insert Entries
        map.put(3, "Java");
        map.put(1, "Python");
        map.put(2, "C++");

        System.out.println("Original Map: " + map);

        // 3. Update Existing Key
        map.put(1, "JavaScript");

        System.out.println("After Updating Key 1: " + map);

        // 4. Insert New Key
        map.put(4, "SQL");

        System.out.println("After Inserting Key 4: " + map);
    }
}

/*
Expected Output:

Original Map: {3=Java, 1=Python, 2=C++}

After Updating Key 1: {3=Java, 1=JavaScript, 2=C++}

After Inserting Key 4: {3=Java, 1=JavaScript, 2=C++, 4=SQL}

Time Complexity:
put() - O(1) average

Space Complexity: O(n)
*/