package Topics.EnumMap;

// Topic: EnumMap Iteration and Ordering
// Question: Traverse an EnumMap using forEach, entrySet, keySet and Iterator.
// Important Notes:
// 1. Iteration follows enum declaration order.
// 2. Insertion order is not followed.
// 3. Iterator supports removal.
// 4. EnumMap iterators are weakly consistent.

import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;

public class EnumMapIterationAndOrdering {

    enum Priority {
        LOW, MEDIUM, HIGH, CRITICAL
    }

    public static void main(String[] args) {

        // 1. Create map
        EnumMap<Priority, Integer> map = new EnumMap<>(Priority.class);

        // 2. Insert unordered entries
        map.put(Priority.HIGH, 3);
        map.put(Priority.LOW, 1);
        map.put(Priority.CRITICAL, 4);
        map.put(Priority.MEDIUM, 2);

        // 3. Traverse entries
        System.out.println("Entry Set:");

        for (Map.Entry<Priority, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // 4. Traverse keys
        System.out.println("Keys:");

        for (Priority key : map.keySet()) {
            System.out.println(key);
        }

        // 5. Traverse values
        System.out.println("Values:");

        for (Integer value : map.values()) {
            System.out.println(value);
        }

        // 6. Iterator removal
        Iterator<Priority> iterator = map.keySet().iterator();

        while (iterator.hasNext()) {
            Priority key = iterator.next();

            if (key == Priority.MEDIUM) {
                iterator.remove();
            }
        }

        // 7. Final map
        System.out.println("After Removal: " + map);
    }
}

/*
Expected Output:
Entry Set:
LOW = 1
MEDIUM = 2
HIGH = 3
CRITICAL = 4
Keys:
LOW
MEDIUM
HIGH
CRITICAL
Values:
1
2
3
4
After Removal: {LOW=1, HIGH=3, CRITICAL=4}

Time Complexity:
- Full traversal: O(n)
- Iterator removal: O(1) typically

Space Complexity: O(n)
*/