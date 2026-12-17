package Topics.SortedMap;

// Topic: SortedMap First, Last and Comparator Methods
// Question: Demonstrate firstKey(), lastKey() and comparator() methods.
// Important Notes:
// 1. firstKey() returns the smallest key according to ordering.
// 2. lastKey() returns the largest key according to ordering.
// 3. comparator() returns the custom Comparator.
// 4. comparator() returns null for natural ordering.

import java.util.Comparator;
import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapFirstLastAndComparatorMethods {

    public static void main(String[] args) {

        // 1. Natural ordering
        SortedMap<Integer, String> map = new TreeMap<>();

        map.put(30, "Java");
        map.put(10, "Python");
        map.put(20, "SQL");

        // 2. First key
        System.out.println("First Key: " + map.firstKey());

        // 3. Last key
        System.out.println("Last Key: " + map.lastKey());

        // 4. Natural comparator
        System.out.println("Comparator: " + map.comparator());

        // 5. Custom comparator
        SortedMap<Integer, String> reverseMap =
                new TreeMap<>(Comparator.reverseOrder());

        reverseMap.putAll(map);

        System.out.println("Reverse Map: " + reverseMap);
        System.out.println("Reverse First: " + reverseMap.firstKey());
        System.out.println("Reverse Last: " + reverseMap.lastKey());
        System.out.println("Reverse Comparator: " +
        reverseMap.comparator());
    }
}

/*
Expected Output:
First Key: 10
Last Key: 30
Comparator: null
Reverse Map: {30=Java, 20=SQL, 10=Python}
Reverse First: 30
Reverse Last: 10
Reverse Comparator: java.util.Collections$ReverseComparator@...

Note:
The exact Comparator object's printed identity/hash text may vary.

Time Complexity:
firstKey(), lastKey(): O(log n) in typical TreeMap implementation
comparator(): O(1)

Space Complexity: O(n)
*/