package Topics.WeakHashMap;
// Topic: WeakHashMap Iterator Removal and Fail-Fast
// Question: Demonstrate safe removal using Iterator and
//            fail-fast behaviour during direct modification.

// Important Notes:
// 1. iterator.remove() is the safe removal method.
// 2. Direct structural modification may cause CME.
// 3. Fail-fast behaviour is best-effort.
// 4. WeakHashMap iterators are not thread-safe.

import java.util.Iterator;
import java.util.WeakHashMap;

public class WeakHashMapIteratorRemovalAndFailFast {

    public static void main(String[] args) {

        // 1. Create map
        WeakHashMap<Integer, String> map = new WeakHashMap<>();

        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");

        // 2. Safe iterator removal
        Iterator<Integer> iterator = map.keySet().iterator();

        while (iterator.hasNext()) {

            Integer key = iterator.next();

            if (key == 2) {
                iterator.remove();
            }
        }

        System.out.println("After Iterator Removal: " + map);

        // 3. Create another map
        WeakHashMap<Integer, String> map2 = new WeakHashMap<>();

        map2.put(1, "Java");
        map2.put(2, "Python");

        // 4. Direct modification
        try {

            Iterator<Integer> iterator2 =
                    map2.keySet().iterator();

            while (iterator2.hasNext()) {

                Integer key = iterator2.next();

                if (key == 1) {
                    map2.put(3, "C++");
                }
            }

        } catch (java.util.ConcurrentModificationException e) {

            System.out.println("Concurrent Modification Detected");
        }
    }
}

/*
Expected Output:
After Iterator Removal: {1=Java, 3=C++}
Concurrent Modification Detected

Note:
Fail-fast is best-effort, not an absolute guarantee.

Time Complexity: O(n)
Space Complexity: O(n)
*/