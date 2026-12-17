package Topics.NavigableMap;

// Topic: NavigableMap - Entry Navigation Methods
// Question: Demonstrate lowerEntry(), floorEntry(), ceilingEntry() and higherEntry().
// Important Notes:
// 1. Entry methods return key-value pairs.
// 2. Missing entries return null.
// 3. Map.Entry stores one key-value pair.

import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapEntryNavigationMethods {

    public static void main(String[] args) {

        // 1. Create map
        NavigableMap<Integer, String> map = new TreeMap<>();

        // 2. Insert elements
        map.put(10, "Java");
        map.put(20, "Python");
        map.put(30, "SQL");
        map.put(40, "C++");

        // 3. Lower entry
        Map.Entry<Integer, String> lower = map.lowerEntry(30);
        System.out.println("lowerEntry: " + lower);

        // 4. Floor entry
        Map.Entry<Integer, String> floor = map.floorEntry(30);
        System.out.println("floorEntry: " + floor);

        // 5. Ceiling entry
        Map.Entry<Integer, String> ceiling = map.ceilingEntry(25);
        System.out.println("ceilingEntry: " + ceiling);

        // 6. Higher entry
        Map.Entry<Integer, String> higher = map.higherEntry(30);
        System.out.println("higherEntry: " + higher);

        // 7. Missing entry
        System.out.println("Missing entry: " + map.lowerEntry(10));
    }
}

/*
Expected Output:
lowerEntry: 20=Python
floorEntry: 30=SQL
ceilingEntry: 30=SQL
higherEntry: 40=C++
Missing entry: null

Time Complexity:
Each entry navigation operation: O(log n)

Space Complexity: O(n)
*/