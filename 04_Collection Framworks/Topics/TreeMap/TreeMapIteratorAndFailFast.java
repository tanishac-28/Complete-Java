package Topics.TreeMap;

import java.util.TreeMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ConcurrentModificationException;

public class TreeMapIteratorAndFailFast {

    // Topic: TreeMap - Iterator and Fail-Fast Behaviour
    // Question: Demonstrate Iterator, safe removal and fail-fast behaviour.
    // Important Notes:
    // 1. TreeMap iterators are fail-fast.
    // 2. iterator.remove() safely removes the current entry.
    // 3. Direct structural modification during iteration may cause CME.
    // 4. Fail-fast behaviour is best-effort, not guaranteed.

    public static void main(String[] args) {

        // 1. Create TreeMap
        TreeMap<Integer, String> map = new TreeMap<>();

        map.put(10, "Java");
        map.put(20, "Python");
        map.put(30, "C++");
        map.put(40, "JavaScript");

        System.out.println("Original Map: " + map);

        // 2. Safe Iterator Removal
        Iterator<Map.Entry<Integer, String>> iterator =
                map.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<Integer, String> entry = iterator.next();

            if (entry.getKey() == 20) {
                iterator.remove();
            }
        }

        System.out.println("After Iterator Removal: " + map);

        // 3. Fail-Fast Behaviour
        try {
            Iterator<Integer> keyIterator = map.keySet().iterator();

            while (keyIterator.hasNext()) {
                Integer key = keyIterator.next();

                if (key == 30) {
                    map.put(50, "Go");
                }
            }

        } catch (ConcurrentModificationException e) {
            System.out.println("ConcurrentModificationException occurred.");
        }

        // 4. Final Map
        System.out.println("Final Map: " + map);
    }
}

/*
Expected Output:

Original Map: {10=Java, 20=Python, 30=C++, 40=JavaScript}
After Iterator Removal: {10=Java, 30=C++, 40=JavaScript}
ConcurrentModificationException occurred.
Final Map: {10=Java, 30=C++, 40=JavaScript, 50=Go}

Time Complexity:
Iterator traversal - O(n)
iterator.remove()  - O(log n)
put()              - O(log n)

Space Complexity: O(n)
*/