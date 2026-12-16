package Topics.LinkedHashMap;

import java.util.LinkedHashMap;

public class LinkedHashMapBasicOperations {

    // Topic: LinkedHashMap - Basic Operations

    // Question:
    // Demonstrate basic operations of LinkedHashMap
    // including insertion, retrieval, searching and deletion.

    // Important Notes:
    // 1. LinkedHashMap maintains insertion order.
    // 2. Keys must be unique.
    // 3. Duplicate values are allowed.

    public static void main(String[] args) {

        // 1. Create Map
        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        // 2. Insert Entries
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");

        System.out.println("Original Map: " + map);

        // 3. Retrieve Value
        System.out.println("Value of Key 2: " + map.get(2));

        // 4. Check Key
        System.out.println("Contains Key 1: " + map.containsKey(1));

        // 5. Check Value
        System.out.println("Contains Value Java: "
                + map.containsValue("Java"));

        // 6. Count Entries
        System.out.println("Map Size: " + map.size());

        // 7. Remove Entry
        map.remove(2);

        System.out.println("After Removal: " + map);

        // 8. Check Empty
        System.out.println("Is Map Empty: " + map.isEmpty());

        // 9. Clear Map
        map.clear();

        System.out.println("After Clear: " + map);
        System.out.println("Is Map Empty: " + map.isEmpty());
    }
}

/*
Expected Output:

Original Map: {1=Java, 2=Python, 3=C++}
Value of Key 2: Python
Contains Key 1: true
Contains Value Java: true
Map Size: 3
After Removal: {1=Java, 3=C++}
Is Map Empty: false
After Clear: {}
Is Map Empty: true

Time Complexity:
put()          - O(1) average
get()           - O(1) average
containsKey()   - O(1) average
containsValue() - O(n)
remove()        - O(1) average
size()          - O(1)
clear()         - O(n)

Space Complexity: O(n)
*/