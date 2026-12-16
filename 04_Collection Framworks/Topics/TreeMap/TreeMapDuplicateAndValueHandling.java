package Topics.TreeMap;

import java.util.TreeMap;

public class TreeMapDuplicateAndValueHandling {

    // Topic: TreeMap - Duplicate Keys and Values
    // Question: Demonstrate duplicate key replacement and duplicate values.
    // Important Notes:
    // 1. Duplicate keys are not allowed.
    // 2. Existing key ki value replace hoti hai.
    // 3. Duplicate values are allowed.

    public static void main(String[] args) {

        // 1. Create TreeMap
        TreeMap<Integer, String> map = new TreeMap<>();

        // 2. Insert Entries
        map.put(10, "Java");
        map.put(20, "Python");
        map.put(30, "Java");

        System.out.println("Original Map: " + map);

        // 3. Duplicate Key
        map.put(20, "Spring Boot");

        System.out.println("After Duplicate Key: " + map);

        // 4. Duplicate Value
        map.put(40, "Java");

        System.out.println("After Duplicate Value: " + map);

        // 5. Check Duplicate Value
        System.out.println(
            "Contains Java: " + map.containsValue("Java")
        );

        // 6. Check Key Count
        System.out.println("Total Keys: " + map.size());

        // 7. Check Unique Keys
        System.out.println("Unique Keys: " + map.keySet().size());

        // 8. Display Entries
        System.out.println("Final TreeMap: " + map);
    }
}

/*
Expected Output:

Original Map: {10=Java, 20=Python, 30=Java}
After Duplicate Key: {10=Java, 20=Spring Boot, 30=Java}
After Duplicate Value: {10=Java, 20=Spring Boot, 30=Java, 40=Java}
Contains Java: true
Total Keys: 4
Unique Keys: 4
Final TreeMap: {10=Java, 20=Spring Boot, 30=Java, 40=Java}

Time Complexity:
put()           - O(log n)
containsValue() - O(n)
size()          - O(1)
keySet().size() - O(1)

Space Complexity: O(n)
*/