package Topics.IdentityHashMap;

// Topic: IdentityHashMap Basic Operations
// Question: Perform put, get, remove, containsKey, containsValue and size operations.
// Important Notes:
// 1. IdentityHashMap compares keys using ==.
// 2. Same reference par value replace hoti hai.

import java.util.IdentityHashMap;

public class IdentityHashMapBasicOperations {
    public static void main(String[] args) {

        // 1. Create Map
        IdentityHashMap<String, Integer> map = new IdentityHashMap<>();

        // 2. Insert Entries
        String key1 = new String("Java");
        String key2 = new String("Python");

        map.put(key1, 100);
        map.put(key2, 200);

        // 3. Get Values
        System.out.println("Java: " + map.get(key1));
        System.out.println("Python: " + map.get(key2));

        // 4. Check Entries
        System.out.println("Contains Key: " + map.containsKey(key1));
        System.out.println("Contains Value: " + map.containsValue(100));

        // 5. Map Size
        System.out.println("Size: " + map.size());

        // 6. Remove Entry
        map.remove(key1);

        System.out.println("After Removal: " + map.size());

        // 7. Clear Map
        map.clear();

        System.out.println("Is Empty: " + map.isEmpty());
    }
}

/*
Expected Output:

Java: 100
Python: 200
Contains Key: true
Contains Value: true
Size: 2
After Removal: 1
Is Empty: true

Time Complexity:
put(), get(), remove(): O(1) expected
containsValue(): O(n)

Space Complexity: O(n)
*/