package Topics.IdentityHashMap;

// Topic: IdentityHashMap Null Handling
// Question: Demonstrate null key and multiple null values.
// Important Notes:
// 1. One null key is allowed.
// 2. Multiple null values are allowed.
// 3. Inserting null key again replaces its value.

import java.util.IdentityHashMap;

public class IdentityHashMapNullKeyAndNullValueHandling {
    public static void main(String[] args) {

        // 1. Create Map
        IdentityHashMap<String, Integer> map = new IdentityHashMap<>();

        // 2. Insert Null Key
        map.put(null, 100);
        map.put(null, 200);

        // 3. Insert Null Values
        map.put(new String("Java"), null);
        map.put(new String("Python"), null);

        // 4. Display Results
        System.out.println("Size: " + map.size());
        System.out.println("Null Key Value: " + map.get(null));

        // 5. Check Null Entries
        System.out.println("Contains Null Key: " + map.containsKey(null));
        System.out.println("Contains Null Value: " + map.containsValue(null));

        // 6. Check Missing Key
        System.out.println("Missing Key: " + map.get("C++"));
    }
}

/*
Expected Output:

Size: 3
Null Key Value: 200
Contains Null Key: true
Contains Null Value: true
Missing Key: null

Time Complexity: O(1) expected for basic operations.
Space Complexity: O(n)
*/