package Topics.IdentityHashMap;

// Topic: IdentityHashMap Important Methods
// Question: Demonstrate important Map interface methods.
// Important Notes:
// 1. putIfAbsent inserts when key is absent or mapped to null.
// 2. replace updates an existing mapping.
// 3. getOrDefault returns default for absent keys.

import java.util.IdentityHashMap;

public class IdentityHashMapImportantMethods {
    public static void main(String[] args) {

        // 1. Create Map
        IdentityHashMap<String, Integer> map = new IdentityHashMap<>();

        String key1 = new String("Java");
        String key2 = new String("Python");

        // 2. Insert Entries
        map.put(key1, 100);
        map.put(key2, null);

        // 3. Default Value
        System.out.println("Default: " + map.getOrDefault(
                new String("C++"), 500));

        // 4. Put If Absent
        map.putIfAbsent(key1, 200);
        map.putIfAbsent(key2, 300);

        System.out.println("Java: " + map.get(key1));
        System.out.println("Python: " + map.get(key2));

        // 5. Replace Value
        map.replace(key1, 400);

        System.out.println("Replaced: " + map.get(key1));

        // 6. Conditional Remove
        System.out.println("Removed: " + map.remove(key1, 400));

        // 7. Final Size
        System.out.println("Size: " + map.size());
    }
}

/*
Expected Output:

Default: 500
Java: 100
Python: 300
Replaced: 400
Removed: true
Size: 1

Time Complexity: O(1) expected for basic operations.
Space Complexity: O(n)
*/