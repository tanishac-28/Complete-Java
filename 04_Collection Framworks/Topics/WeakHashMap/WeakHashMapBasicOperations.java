package Topics.WeakHashMap;

// Topic: WeakHashMap Basic Operations
// Question: Perform put, get, containsKey, containsValue, remove and clear operations.

// Important Notes:
// 1. WeakHashMap stores key-value pairs.
// 2. Keys are weakly referenced.
// 3. Values are strongly referenced.

import java.util.WeakHashMap;

public class WeakHashMapBasicOperations {

    public static void main(String[] args) {

        // 1. Create map
        WeakHashMap<Integer, String> map = new WeakHashMap<>();

        // 2. Insert elements
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");

        System.out.println("Map: " + map);

        // 3. Get value
        System.out.println("Value: " + map.get(1));

        // 4. Check key
        System.out.println("Contains Key 2: " + map.containsKey(2));

        // 5. Check value
        System.out.println("Contains Value Java: " + map.containsValue("Java"));

        // 6. Remove element
        map.remove(3);
        System.out.println("After Remove: " + map);

        // 7. Map size
        System.out.println("Size: " + map.size());

        // 8. Clear map
        map.clear();
        System.out.println("After Clear: " + map);
    }
}

/*
Expected Output:
Map: {3=C++, 2=Python, 1=Java}
Value: Java
Contains Key 2: true
Contains Value Java: true
After Remove: {2=Python, 1=Java}
Size: 2
After Clear: {}

Note: Map iteration order is not guaranteed.

Time Complexity:
put()          - O(1) average
get()          - O(1) average
remove()       - O(1) average
containsKey()  - O(1) average
containsValue()- O(n)

Space Complexity: O(n)
*/