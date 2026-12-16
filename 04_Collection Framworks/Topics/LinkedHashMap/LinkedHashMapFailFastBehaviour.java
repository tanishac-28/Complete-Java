package Topics.LinkedHashMap;

import java.util.LinkedHashMap;
import java.util.Iterator;
import java.util.ConcurrentModificationException;

public class LinkedHashMapFailFastBehaviour {

    // Topic: LinkedHashMap - Fail-Fast Behaviour

    // Question:
    // Demonstrate ConcurrentModificationException when
    // the map is structurally modified during iteration.

    // Important Notes:
    // 1. LinkedHashMap iterators are fail-fast.
    // 2. Iterator.remove() is the safe removal method.
    // 3. Fail-fast behaviour is best-effort, not guaranteed.

    public static void main(String[] args) {

        // 1. Create Map
        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");

        // 2. Create Iterator
        Iterator<Integer> iterator = map.keySet().iterator();

        try {

            // 3. Modify During Iteration
            while (iterator.hasNext()) {

                Integer key = iterator.next();

                System.out.println("Key: " + key);

                if (key == 2) {
                    map.put(4, "SQL");
                }
            }

        } catch (ConcurrentModificationException e) {

            // 4. Handle Exception
            System.out.println("ConcurrentModificationException occurred!");
        }

        // 5. Print Final Map
        System.out.println("Final Map: " + map);
    }
}

/*
Expected Output:

Key: 1
Key: 2
ConcurrentModificationException occurred!
Final Map: {1=Java, 2=Python, 3=C++, 4=SQL}

Time Complexity: O(n)
Space Complexity: O(n) for the map
*/