package Topics.IdentityHashMap;

// Topic: IdentityHashMap Iterator Removal and Fail-Fast
// Question: Demonstrate safe iterator removal and fail-fast behaviour.
// Important Notes:
// 1. iterator.remove() safely removes current entry.
// 2. Direct structural modification can cause CME.
// 3. Fail-fast behaviour is best-effort.

import java.util.IdentityHashMap;
import java.util.Iterator;

public class IdentityHashMapIteratorRemovalAndFailFast {
    public static void main(String[] args) {

        // 1. Create Map
        IdentityHashMap<String, Integer> map = new IdentityHashMap<>();

        map.put(new String("Java"), 100);
        map.put(new String("Python"), 200);
        map.put(new String("C++"), 300);

        // 2. Safe Removal
        Iterator<String> iterator = map.keySet().iterator();

        while (iterator.hasNext()) {
            String key = iterator.next();

            if (key.equals("Java")) {
                iterator.remove();
            }
        }

        System.out.println("After Iterator Removal: " + map.size());

        // 3. Direct Modification
        map.put(new String("Java"), 100);
        map.put(new String("C"), 400);

        try {
            Iterator<String> secondIterator = map.keySet().iterator();

            while (secondIterator.hasNext()) {
                String key = secondIterator.next();

                if (key.equals("Python")) {
                    map.put(new String("Go"), 500);
                }
            }

            System.out.println("No exception detected.");
        } catch (java.util.ConcurrentModificationException e) {
            System.out.println("ConcurrentModificationException detected.");
        }

        // 4. Final Size
        System.out.println("Final Size: " + map.size());
    }
}

/*
Expected Output:

After Iterator Removal: 2
ConcurrentModificationException detected.
Final Size: 5

Note:
Fail-fast is best-effort, not an absolute guarantee.

Time Complexity: O(n) for traversal.
Space Complexity: O(n)
*/