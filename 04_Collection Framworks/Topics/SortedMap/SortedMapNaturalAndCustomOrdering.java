package Topics.SortedMap;

// Topic: SortedMap Natural and Custom Ordering
// Question: Demonstrate natural ordering and reverse ordering using TreeMap.
// Important Notes:
// 1. Natural ordering sorts keys in ascending order.
// 2. Comparator allows custom ordering.
// 3. Comparator returning zero treats keys as equivalent.

import java.util.Comparator;
import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapNaturalAndCustomOrdering {

    public static void main(String[] args) {

        // 1. Natural ordering
        SortedMap<Integer, String> ascending = new TreeMap<>();

        ascending.put(40, "Java");
        ascending.put(10, "Python");
        ascending.put(30, "SQL");
        ascending.put(20, "HTML");

        System.out.println("Ascending: " + ascending);

        // 2. Reverse ordering
        SortedMap<Integer, String> descending =
                new TreeMap<>(Comparator.reverseOrder());

        descending.putAll(ascending);

        System.out.println("Descending: " + descending);

        // 3. Custom ordering
        SortedMap<String, Integer> custom = new TreeMap<>(
                Comparator.comparingInt(String::length)
                          .thenComparing(Comparator.naturalOrder())
        );

        custom.put("Java", 1);
        custom.put("C", 2);
        custom.put("Python", 3);
        custom.put("SQL", 4);

        System.out.println("Custom: " + custom);
    }
}

/*
Expected Output:
Ascending: {10=Python, 20=HTML, 30=SQL, 40=Java}
Descending: {40=Java, 30=SQL, 20=HTML, 10=Python}
Custom: {C=2, SQL=4, Java=1, Python=3}

Time Complexity:
Insertion: O(log n) per entry
Space Complexity: O(n)
*/