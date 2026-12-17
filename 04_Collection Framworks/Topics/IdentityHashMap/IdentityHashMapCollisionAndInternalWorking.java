package Topics.IdentityHashMap;

// Topic: IdentityHashMap Collision and Internal Working
// Question: Demonstrate identity-based keys and expected maximum size.
// Important Notes:
// 1. Uses open addressing and linear probing.
// 2. Stores keys and values in adjacent array slots.
// 3. Actual collision positions are implementation-dependent.
// 4. This program does not force a specific collision.

import java.util.IdentityHashMap;

public class IdentityHashMapCollisionAndInternalWorking {
    public static void main(String[] args) {

        // 1. Create Map
        IdentityHashMap<Object, String> map =
                new IdentityHashMap<>(10);

        // 2. Create Objects
        Object key1 = new Object();
        Object key2 = new Object();
        Object key3 = new Object();

        // 3. Insert Entries
        map.put(key1, "First");
        map.put(key2, "Second");
        map.put(key3, "Third");

        // 4. Display Size
        System.out.println("Map Size: " + map.size());

        // 5. Check References
        System.out.println("Key1 Present: " + map.containsKey(key1));
        System.out.println("Key2 Present: " + map.containsKey(key2));

        // 6. Check New Reference
        Object newKey = new Object();

        System.out.println("New Key Present: " + map.containsKey(newKey));

        // 7. Display Values
        System.out.println("Key1 Value: " + map.get(key1));
        System.out.println("Key2 Value: " + map.get(key2));
        System.out.println("Key3 Value: " + map.get(key3));
    }
}

/*
Expected Output:

Map Size: 3
Key1 Present: true
Key2 Present: true
New Key Present: false
Key1 Value: First
Key2 Value: Second
Key3 Value: Third

Time Complexity: O(1) expected for basic operations.
Space Complexity: O(n)

Important:
IdentityHashMap constructor's expectedMaxSize is not the
same thing as the internal array capacity.
*/