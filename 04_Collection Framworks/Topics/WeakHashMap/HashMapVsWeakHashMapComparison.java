package Topics.WeakHashMap;

// Topic: HashMap vs WeakHashMap
// Question: Compare HashMap and WeakHashMap using basic operations.

// Important Notes:
// 1. HashMap strongly references keys.
// 2. WeakHashMap weakly references keys.
// 3. Both allow null keys and null values.
// 4. Neither guarantees iteration order.
// 5. Neither is thread-safe.

import java.util.HashMap;
import java.util.WeakHashMap;

public class HashMapVsWeakHashMapComparison {

    public static void main(String[] args) {

        // 1. Create maps
        HashMap<Object, String> hashMap = new HashMap<>();

        WeakHashMap<Object, String> weakHashMap =
                new WeakHashMap<>();

        // 2. Create separate keys
        Object strongKey = new Object();
        Object weakKey = new Object();

        // 3. Insert mappings
        hashMap.put(strongKey, "HashMap Value");
        weakHashMap.put(weakKey, "WeakHashMap Value");

        // 4. Display initial sizes
        System.out.println("HashMap Size: " + hashMap.size());
        System.out.println("WeakHashMap Size: " + weakHashMap.size());

        // 5. Remove external references
        strongKey = null;
        weakKey = null;

        // 6. Request GC
        System.gc();

        // 7. Display current sizes
        System.out.println("HashMap After GC: " + hashMap.size());
        System.out.println("WeakHashMap After GC: " + weakHashMap.size());

        // 8. Clear maps
        hashMap.clear();
        weakHashMap.clear();

        System.out.println("HashMap After Clear: " + hashMap.size());
        System.out.println("WeakHashMap After Clear: " + weakHashMap.size());
    }
}

/*
Expected Output:
HashMap Size: 1
WeakHashMap Size: 1
HashMap After GC: 1
WeakHashMap After GC: 0 or 1
HashMap After Clear: 0
WeakHashMap After Clear: 0

Note:
HashMap retains its key through a strong reference.
WeakHashMap may lose its key after GC.
Exact WeakHashMap size after GC is not guaranteed.

Time Complexity:
put()  - O(1) average
size() - O(n) worst-case when cleanup is needed

Space Complexity: O(n)
*/