package Topics.SortedMap;

// Topic: SortedMap Iteration and Backed Views
// Question: Demonstrate entrySet(), keySet(), values(), forEach() and backed view behaviour.
// Important Notes:
// 1. All views reflect changes in the original map.
// 2. Removing through a view updates the original map.
// 3. Adding entries through keySet() or entrySet() is generally unsupported.
// 4. TreeMap iterators are fail-fast on a best-effort basis.

import java.util.Iterator;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapIterationAndBackedViews {

    public static void main(String[] args) {

        // 1. Create map
        SortedMap<Integer, String> map = new TreeMap<>();

        map.put(10, "Java");
        map.put(20, "Python");
        map.put(30, "SQL");

        // 2. Entry traversal
        System.out.println("Entry Set:");

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // 3. Key traversal
        System.out.println("Keys: " + map.keySet());

        // 4. Value traversal
        System.out.println("Values: " + map.values());

        // 5. forEach traversal
        System.out.println("ForEach:");

        map.forEach((key, value) ->
                System.out.println(key + " : " + value));

        // 6. Iterator removal
        Iterator<Integer> iterator = map.keySet().iterator();

        while (iterator.hasNext()) {
            Integer key = iterator.next();

            if (key == 20) {
                iterator.remove();
            }
        }

        System.out.println("After Iterator Removal: " + map);

        // 7. Backed values view
        map.values().remove("SQL");

        System.out.println("After Values Removal: " + map);
    }
}

/*
Expected Output:
Entry Set:
10 = Java
20 = Python
30 = SQL
Keys: [10, 20, 30]
Values: [Java, Python, SQL]
ForEach:
10 : Java
20 : Python
30 : SQL
After Iterator Removal: {10=Java, 30=SQL}
After Values Removal: {10=Java}

Time Complexity:
Full traversal: O(n)
Iterator removal: O(log n) in typical TreeMap implementation
Space Complexity: O(n) for stored entries
*/