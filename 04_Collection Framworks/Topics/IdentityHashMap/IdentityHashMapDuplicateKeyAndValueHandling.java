package Topics.IdentityHashMap;

// Topic: IdentityHashMap Duplicate Keys and Values
// Question: Demonstrate duplicate key and duplicate value handling.
// Important Notes:
// 1. Same reference means same key.
// 2. Different references can be separate keys.
// 3. Duplicate values are allowed.

import java.util.IdentityHashMap;

public class IdentityHashMapDuplicateKeyAndValueHandling {
    public static void main(String[] args) {

        // 1. Create Map
        IdentityHashMap<String, Integer> map = new IdentityHashMap<>();

        // 2. Create References
        String key1 = new String("Java");
        String key2 = new String("Java");
        String key3 = new String("Python");

        // 3. Insert Entries
        map.put(key1, 100);
        map.put(key2, 100);
        map.put(key3, 100);

        System.out.println("Initial Size: " + map.size());

        // 4. Replace Same Reference
        map.put(key1, 300);

        System.out.println("Updated Size: " + map.size());
        System.out.println("Key1 Value: " + map.get(key1));
        System.out.println("Key2 Value: " + map.get(key2));

        // 5. Check Duplicate Values
        System.out.println("Contains 100: " + map.containsValue(100));
        System.out.println("Contains 300: " + map.containsValue(300));
    }
}

/*
Expected Output:

Initial Size: 3
Updated Size: 3
Key1 Value: 300
Key2 Value: 100
Contains 100: true
Contains 300: true

Time Complexity: O(1) expected for put/get.
Space Complexity: O(n)
*/