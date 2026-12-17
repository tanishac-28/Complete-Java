package Topics.WeakHashMap;

// Topic: WeakHashMap Key Lifecycle
// Question: Demonstrate how a key moves through its lifecycle
//            inside a WeakHashMap.

// Important Notes:
// 1. Initially key has a strong reference.
// 2. Map stores a weak reference to the key.
// 3. Removing external strong reference makes it eligible for GC.
// 4. GC may collect the key and remove its mapping.

import java.util.WeakHashMap;

public class WeakHashMapKeyLifecycle {

    public static void main(String[] args)
            throws InterruptedException {

        // 1. Create map
        WeakHashMap<Object, String> map = new WeakHashMap<>();

        // 2. Create key
        Object key = new Object();

        // 3. Insert mapping
        map.put(key, "Java");

        System.out.println("Inserted: " + map.containsKey(key));

        // 4. Remove strong reference
        key = null;

        // 5. Request GC
        System.gc();

        // 6. Wait for cleanup
        for (int i = 0; i < 20; i++) {

            System.gc();

            if (map.isEmpty()) {
                break;
            }

            Thread.sleep(100);
        }

        // 7. Check lifecycle
        System.out.println("Final Map Size: " + map.size());
    }
}

/*
Expected Output:
Inserted: true
Final Map Size: 0 or 1

Note:
The final size is nondeterministic.
GC and stale-entry cleanup are not guaranteed to happen immediately.

Time Complexity:
put()  - O(1) average
size() - O(n) worst-case when cleanup is needed

Space Complexity: O(n)
*/