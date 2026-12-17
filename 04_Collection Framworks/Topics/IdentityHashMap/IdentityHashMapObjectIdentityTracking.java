package Topics.IdentityHashMap;

// Topic: IdentityHashMap Object Identity Tracking
// Question: Track objects using identity-based keys.
// Important Notes:
// 1. Same object reference is treated as the same key.
// 2. Different references are treated as separate keys.
// 3. Useful for object graph traversal and reference tracking.

import java.util.IdentityHashMap;

public class IdentityHashMapObjectIdentityTracking {
    public static void main(String[] args) {

        // 1. Create Map
        IdentityHashMap<Object, Boolean> visited =
                new IdentityHashMap<>();

        // 2. Create Objects
        String object1 = new String("Java");
        String object2 = new String("Java");

        // 3. Track First Object
        visited.put(object1, true);

        // 4. Track Second Object
        visited.put(object2, true);

        // 5. Track Same Reference
        visited.put(object1, true);

        // 6. Check Tracking
        System.out.println("Object1 Visited: "
                + visited.containsKey(object1));

        System.out.println("Object2 Visited: "
                + visited.containsKey(object2));

        // 7. Check New Reference
        String object3 = new String("Java");

        System.out.println("Object3 Visited: "
                + visited.containsKey(object3));

        // 8. Display Count
        System.out.println("Tracked Objects: " + visited.size());
    }
}

/*
Expected Output:

Object1 Visited: true
Object2 Visited: true
Object3 Visited: false
Tracked Objects: 2

Time Complexity: O(1) expected for lookup and insertion.
Space Complexity: O(n)
*/
