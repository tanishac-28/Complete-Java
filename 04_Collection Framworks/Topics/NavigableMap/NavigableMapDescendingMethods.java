package Topics.NavigableMap;

// Topic: NavigableMap - Descending Methods
// Question: Demonstrate descendingMap(), descendingKeySet()
// and navigableKeySet().
// Important Notes:
// 1. descendingMap() returns reverse-order view.
// 2. descendingKeySet() returns keys in reverse order.
// 3. navigableKeySet() returns keys in ascending order.
// 4. These views are backed by the original map.

import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.TreeMap;

public class NavigableMapDescendingMethods {

    public static void main(String[] args) {

        // 1. Create map
        NavigableMap<Integer, String> map = new TreeMap<>();

        // 2. Insert elements
        map.put(10, "Java");
        map.put(20, "Python");
        map.put(30, "SQL");
        map.put(40, "C++");

        // 3. Descending map
        NavigableMap<Integer, String> descending = map.descendingMap();
        System.out.println("Descending map: " + descending);

        // 4. Descending keys
        NavigableSet<Integer> descendingKeys = map.descendingKeySet();
        System.out.println("Descending keys: " + descendingKeys);

        // 5. Navigable keys
        NavigableSet<Integer> keys = map.navigableKeySet();
        System.out.println("Ascending keys: " + keys);

        // 6. Modify backed view
        descending.remove(40);

        // 7. Check original map
        System.out.println("Original map: " + map);
    }
}

/*
Expected Output:
Descending map: {40=C++, 30=SQL, 20=Python, 10=Java}
Descending keys: [40, 30, 20, 10]
Ascending keys: [10, 20, 30, 40]
Original map: {10=Java, 20=Python, 30=SQL}

Time Complexity:
Creating views: O(1)
Removing an entry: O(log n)

Space Complexity:
Map: O(n)
Views: O(1) additional view object space
*/