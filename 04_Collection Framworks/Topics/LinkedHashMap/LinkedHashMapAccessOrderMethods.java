package Topics.LinkedHashMap;

import java.util.LinkedHashMap;

public class LinkedHashMapAccessOrderMethods {

    // Topic: LinkedHashMap - Access Order Methods

    // Question:
    // Demonstrate how different Map methods affect
    // entry ordering when accessOrder is enabled.

    // Important Notes:
    // 1. Accessed entries move to the end.
    // 2. Existing key update can change its position.
    // 3. Access order is enabled using true.

    public static void main(String[] args) {

        // 1. Create Map
        LinkedHashMap<Integer, String> map =
                new LinkedHashMap<>(16, 0.75f, true);

        // 2. Insert Entries
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");
        map.put(4, "SQL");

        System.out.println("Original Map: " + map);

        // 3. Get Or Default
        map.getOrDefault(2, "Not Found");

        System.out.println("After getOrDefault(2): " + map);

        // 4. Update Existing Key
        map.put(1, "JavaScript");

        System.out.println("After put(1): " + map);

        // 5. Put If Absent
        map.putIfAbsent(3, "C");

        System.out.println("After putIfAbsent(3): " + map);

        // 6. Replace Value
        map.replace(4, "MySQL");

        System.out.println("After replace(4): " + map);
    }
}

/*
Expected Output:

Original Map: {1=Java, 2=Python, 3=C++, 4=SQL}
After getOrDefault(2): {1=Java, 3=C++, 4=SQL, 2=Python}
After put(1): {3=C++, 4=SQL, 2=Python, 1=JavaScript}
After putIfAbsent(3): {4=SQL, 2=Python, 1=JavaScript, 3=C++}
After replace(4): {2=Python, 1=JavaScript, 3=C++, 4=MySQL}

Time Complexity:
getOrDefault() - O(1) average
put()          - O(1) average
putIfAbsent()  - O(1) average
replace()      - O(1) average

Space Complexity: O(n)
*/