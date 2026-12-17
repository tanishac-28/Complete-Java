package Topics.WeakHashMap;

// Topic: WeakHashMap Duplicate and Null Handling
// Question: Demonstrate duplicate keys, duplicate values, null key and null values.

// Important Notes:
// 1. Duplicate keys replace old values.
// 2. Duplicate values are allowed.
// 3. One null key is allowed.
// 4. Multiple null values are allowed.
// 5. Null key is specially handled, not weakly referenced.

import java.util.WeakHashMap;

public class WeakHashMapDuplicateAndNullHandling {

    public static void main(String[] args) {

        // 1. Create map
        WeakHashMap<Integer, String> map = new WeakHashMap<>();

        // 2. Duplicate keys
        map.put(1, "Java");
        map.put(1, "Python");

        // 3. Duplicate values
        map.put(2, "Python");
        map.put(3, "Python");

        // 4. Null key
        map.put(null, "JavaScript");

        // 5. Null values
        map.put(4, null);
        map.put(5, null);

        // 6. Display map
        System.out.println("Map: " + map);

        // 7. Check null key
        System.out.println("Null Key Exists: " + map.containsKey(null));

        // 8. Check null value
        System.out.println("Null Value Exists: " + map.containsValue(null));

        // 9. Get null key
        System.out.println("Null Key Value: " + map.get(null));

        // 10. Check duplicate key result
        System.out.println("Key 1 Value: " + map.get(1));
    }
}

/*
Expected Output:
Map: {null=JavaScript, 1=Python, 2=Python, 3=Python, 4=null, 5=null}
Null Key Exists: true
Null Value Exists: true
Null Key Value: JavaScript
Key 1 Value: Python

Note: Map iteration order is not guaranteed.

Time Complexity:
put()          - O(1) average
get()          - O(1) average
containsKey()  - O(1) average
containsValue()- O(n)

Space Complexity: O(n)
*/