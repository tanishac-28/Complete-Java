package Topics.IdentityHashMap;

// Topic: IdentityHashMap vs HashMap
// Question: Compare key handling in HashMap and IdentityHashMap.
// Important Notes:
// 1. HashMap uses equals() and hashCode().
// 2. IdentityHashMap uses == and identity-based hashing.

import java.util.HashMap;
import java.util.IdentityHashMap;

public class IdentityHashMapVsHashMap {
    public static void main(String[] args) {

        // 1. Create Objects
        String key1 = new String("Java");
        String key2 = new String("Java");

        // 2. Create Maps
        HashMap<String, Integer> hashMap = new HashMap<>();

        IdentityHashMap<String, Integer> identityMap =
                new IdentityHashMap<>();

        // 3. Insert HashMap
        hashMap.put(key1, 100);
        hashMap.put(key2, 200);

        // 4. Insert IdentityHashMap
        identityMap.put(key1, 100);
        identityMap.put(key2, 200);

        // 5. Compare Results
        System.out.println("Equals: " + key1.equals(key2));
        System.out.println("Same Reference: " + (key1 == key2));

        System.out.println("HashMap Size: " + hashMap.size());
        System.out.println("IdentityHashMap Size: " + identityMap.size());

        System.out.println("HashMap Value: " + hashMap.get(key1));
        System.out.println("IdentityMap Value 1: " + identityMap.get(key1));
        System.out.println("IdentityMap Value 2: " + identityMap.get(key2));
    }
}

/*
Expected Output:

Equals: true
Same Reference: false
HashMap Size: 1
IdentityHashMap Size: 2
HashMap Value: 200
IdentityMap Value 1: 100
IdentityMap Value 2: 200

Time Complexity: O(1) expected for basic operations.
Space Complexity: O(n)
*/