package Topics.TreeMap;

import java.util.TreeMap;

public class TreeMapBasicOperations {

    // Topic: TreeMap - Basic Operations
    // Question: Perform basic operations using TreeMap.
    // Important Notes:
    // 1. TreeMap stores unique keys.
    // 2. Keys are maintained in ascending order.
    // 3. Duplicate keys replace existing values.

    public static void main(String[] args) {

        // 1. Create TreeMap
        TreeMap<Integer, String> map = new TreeMap<>();

        // 2. Insert Entries
        map.put(30, "Java");
        map.put(10, "Python");
        map.put(40, "C++");
        map.put(20, "SQL");

        System.out.println("Original TreeMap: " + map);

        // 3. Access Value
        System.out.println("Value of key 20: " + map.get(20));

        // 4. Default Value
        System.out.println("Key 50: " + map.getOrDefault(50, "Not Found"));

        // 5. Check Key
        System.out.println("Contains key 30: " + map.containsKey(30));

        // 6. Check Value
        System.out.println("Contains value Java: " + map.containsValue("Java"));

        // 7. Update Entry
        map.put(20, "MySQL");
        System.out.println("After Update: " + map);

        // 8. Remove Entry
        map.remove(40);
        System.out.println("After Removal: " + map);

        // 9. Map Size
        System.out.println("Size: " + map.size());

        // 10. Check Empty
        System.out.println("Is Empty: " + map.isEmpty());

        // 11. Clear Map
        map.clear();
        System.out.println("After Clear: " + map);
    }
}

/*
Expected Output:

Original TreeMap: {10=Python, 20=SQL, 30=Java, 40=C++}
Value of key 20: SQL
Key 50: Not Found
Contains key 30: true
Contains value Java: true
After Update: {10=Python, 20=MySQL, 30=Java, 40=C++}
After Removal: {10=Python, 20=MySQL, 30=Java}
Size: 3
Is Empty: false
After Clear: {}

Time Complexity:
put()       - O(log n)
get()       - O(log n)
remove()    - O(log n)
containsKey - O(log n)
containsValue - O(n)

Space Complexity: O(n)
*/