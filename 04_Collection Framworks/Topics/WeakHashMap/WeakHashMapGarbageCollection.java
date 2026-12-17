package Topics.WeakHashMap;

// Topic: WeakHashMap Garbage Collection
// Question: Demonstrate how garbage collection can remove
//            entries whose keys have no remaining strong references.

// Important Notes:
// 1. WeakHashMap does not keep keys alive.
// 2. GC may collect eligible keys.
// 3. System.gc() is only a request.
// 4. Entry removal is nondeterministic.

import java.util.WeakHashMap;

public class WeakHashMapGarbageCollection {

    public static void main(String[] args)
            throws InterruptedException {

        // 1. Create map
        WeakHashMap<Object, String> map = new WeakHashMap<>();

        // 2. Create key
        Object key = new Object();

        // 3. Insert mapping
        map.put(key, "Java");

        System.out.println("Before GC Size: " + map.size());

        // 4. Remove strong reference
        key = null;

        // 5. Request garbage collection
        System.gc();

        // 6. Allow processing time
        Thread.sleep(1000);

        // 7. Check map
        System.out.println("After GC Size: " + map.size());

        System.out.println("Final Map: " + map);
    }
}

/*
Expected Output:
Before GC Size: 1
After GC Size: 0 or 1
Final Map: {} or may contain the entry

Note:
Exact output is not guaranteed because GC is nondeterministic.

Time Complexity:
put()  - O(1) average
size() - O(n) worst-case when stale entries need cleanup

Space Complexity: O(n)
*/