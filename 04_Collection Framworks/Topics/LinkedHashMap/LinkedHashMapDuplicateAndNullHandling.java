package Topics.LinkedHashMap;

import java.util.LinkedHashMap;

public class LinkedHashMapDuplicateAndNullHandling {

    // Topic: LinkedHashMap - Duplicate and Null Handling

    // Question:
    // Demonstrate duplicate keys, duplicate values,
    // null key and multiple null values.

    // Important Notes:
    // 1. Duplicate keys are not allowed.
    // 2. Duplicate values are allowed.
    // 3. Only one null key is allowed.
    // 4. Multiple null values are allowed.

    public static void main(String[] args) {

        // 1. Create Map
        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        // 2. Insert Entries
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "Java");

        System.out.println("Original Map: " + map);

        // 3. Duplicate Key
        map.put(1, "C++");

        System.out.println("After Duplicate Key: " + map);

        // 4. Null Key
        map.put(null, "JavaScript");

        // 5. Null Values
        map.put(4, null);
        map.put(5, null);

        System.out.println("After Null Handling: " + map);

        // 6. Check Null Key
        System.out.println("Contains Null Key: "
                + map.containsKey(null));

        // 7. Count Entries
        System.out.println("Map Size: " + map.size());
    }
}

/*
Expected Output:

Original Map: {1=Java, 2=Python, 3=Java}

After Duplicate Key: {1=C++, 2=Python, 3=Java}

After Null Handling:
{1=C++, 2=Python, 3=Java, null=JavaScript, 4=null, 5=null}

Contains Null Key: true
Map Size: 6

Time Complexity:
put()          - O(1) average
containsKey()  - O(1) average

Space Complexity: O(n)
*/