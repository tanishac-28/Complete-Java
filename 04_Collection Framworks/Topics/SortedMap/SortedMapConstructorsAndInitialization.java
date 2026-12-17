package Topics.SortedMap;

// Topic: SortedMap Constructors and Initialization
// Question: Demonstrate different ways to create and initialize SortedMap.
// Important Notes:
// 1. SortedMap is an interface.
// 2. TreeMap implements SortedMap.
// 3. TreeMap can be created using another Map or SortedMap.

import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapConstructorsAndInitialization {

    public static void main(String[] args) {

        // 1. Default constructor
        SortedMap<Integer, String> map1 = new TreeMap<>();

        map1.put(30, "Java");
        map1.put(10, "Python");
        map1.put(20, "SQL");

        System.out.println("Map 1: " + map1);

        // 2. Copy constructor
        SortedMap<Integer, String> map2 = new TreeMap<>(map1);

        map2.put(40, "HTML");

        System.out.println("Map 2: " + map2);

        // 3. Map constructor
        Map<Integer, String> normalMap = Map.of(
                5, "C",
                3, "Java",
                8, "Python"
        );

        SortedMap<Integer, String> map3 = new TreeMap<>(normalMap);

        System.out.println("Map 3: " + map3);

        // 4. Independent copy
        map2.remove(10);

        System.out.println("Original: " + map1);
        System.out.println("Copied: " + map2);
    }
}

/*
Expected Output:
Map 1: {10=Python, 20=SQL, 30=Java}
Map 2: {10=Python, 20=SQL, 30=Java, 40=HTML}
Map 3: {3=Java, 5=C, 8=Python}
Original: {10=Python, 20=SQL, 30=Java}
Copied: {20=SQL, 30=Java, 40=HTML}

Time Complexity:
Copying n entries: O(n log n) in general
Space Complexity: O(n)
*/