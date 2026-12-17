package Topics.IdentityHashMap;

// Topic: IdentityHashMap Compute and Merge Methods
// Question: Demonstrate compute, computeIfAbsent, computeIfPresent and merge.
// Important Notes:
// 1. Remapping function returning null removes the mapping.
// 2. computeIfAbsent does not insert when function returns null.
// 3. Key matching is identity-based.

import java.util.IdentityHashMap;

public class IdentityHashMapComputeAndMergeMethods {
    public static void main(String[] args) {

        // 1. Create Map
        IdentityHashMap<String, Integer> map = new IdentityHashMap<>();

        String key1 = new String("Java");
        String key2 = new String("Python");

        map.put(key1, 100);

        // 2. Compute Value
        map.compute(key1, (key, value) -> value + 50);

        System.out.println("Compute: " + map.get(key1));

        // 3. Compute If Absent
        map.computeIfAbsent(key2, key -> 200);

        System.out.println("Absent: " + map.get(key2));

        // 4. Compute If Present
        map.computeIfPresent(key1, (key, value) -> value * 2);

        System.out.println("Present: " + map.get(key1));

        // 5. Merge Values
        map.merge(key2, 50, (oldValue, newValue) ->
                oldValue + newValue);

        System.out.println("Merge: " + map.get(key2));

        // 6. Remove Using Compute
        map.compute(key1, (key, value) -> null);

        System.out.println("Final Size: " + map.size());
    }
}

/*
Expected Output:

Compute: 150
Absent: 200
Present: 300
Merge: 250
Final Size: 1

Time Complexity: O(1) expected per operation.
Space Complexity: O(n)
*/