package Topics.WeakHashMap;

// Topic: WeakHashMap Value-to-Key Reference Problem
// Question: Demonstrate how a value strongly referencing its key
//            can prevent garbage collection.

// Important Notes:
// 1. Keys are weakly referenced.
// 2. Values are strongly referenced.
// 3. Value-to-key reference keeps key reachable.
// 4. This can defeat the purpose of WeakHashMap.

import java.util.WeakHashMap;

public class WeakHashMapValueToKeyReferenceProblem {

    static class Data {

        // 1. Store key reference
        Object key;

        Data(Object key) {
            this.key = key;
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        // 2. Create map
        WeakHashMap<Object, Data> map = new WeakHashMap<>();

        // 3. Create key
        Object key = new Object();

        // 4. Create value referencing key
        Data value = new Data(key);

        // 5. Insert mapping
        map.put(key, value);

        System.out.println("Before GC Size: " + map.size());

        // 6. Remove external key reference
        key = null;

        // 7. Request GC
        System.gc();

        Thread.sleep(1000);

        // 8. Check mapping
        System.out.println("After GC Size: " + map.size());

        // 9. Remove mapping
        map.clear();

        System.out.println("After Clear Size: " + map.size());
    }
}

/*
Expected Output:
Before GC Size: 1
After GC Size: 1
After Clear Size: 0

Explanation:
Map -> Value -> Key
The value strongly references the key.
Therefore, the key remains reachable through the value.

Time Complexity: O(1) average for map operations
Space Complexity: O(1) for this example
*/