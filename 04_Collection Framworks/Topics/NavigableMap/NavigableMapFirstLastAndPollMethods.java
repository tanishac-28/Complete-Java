package Topics.NavigableMap;

// Topic: NavigableMap - First, Last and Poll Methods
// Question: Demonstrate firstKey(), lastKey(), firstEntry(), lastEntry(),
// pollFirstEntry() and pollLastEntry().
// Important Notes:
// 1. firstKey() and lastKey() throw NoSuchElementException on empty maps.
// 2. Entry methods return null on empty maps.
// 3. poll methods return and remove entries.

import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapFirstLastAndPollMethods {

    public static void main(String[] args) {

        // 1. Create map
        NavigableMap<Integer, String> map = new TreeMap<>();

        // 2. Insert elements
        map.put(10, "Java");
        map.put(20, "Python");
        map.put(30, "SQL");
        map.put(40, "C++");

        // 3. First and last keys
        System.out.println("First key: " + map.firstKey());
        System.out.println("Last key: " + map.lastKey());

        // 4. First and last entries
        System.out.println("First entry: " + map.firstEntry());
        System.out.println("Last entry: " + map.lastEntry());

        // 5. Remove first entry
        Map.Entry<Integer, String> first = map.pollFirstEntry();
        System.out.println("Removed first: " + first);

        // 6. Remove last entry
        Map.Entry<Integer, String> last = map.pollLastEntry();
        System.out.println("Removed last: " + last);

        // 7. Final map
        System.out.println("Remaining map: " + map);

        // 8. Empty map case
        map.clear();
        System.out.println("Empty first entry: " + map.firstEntry());
        System.out.println("Empty poll: " + map.pollFirstEntry());
    }
}

/*
Expected Output:
First key: 10
Last key: 40
First entry: 10=Java
Last entry: 40=C++
Removed first: 10=Java
Removed last: 40=C++
Remaining map: {20=Python, 30=SQL}
Empty first entry: null
Empty poll: null

Time Complexity:
firstKey/lastKey: O(log n) worst case
firstEntry/lastEntry: O(log n) worst case
pollFirstEntry/pollLastEntry: O(log n)

Space Complexity: O(n)
*/