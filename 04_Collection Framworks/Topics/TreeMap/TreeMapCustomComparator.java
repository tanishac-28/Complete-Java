package Topics.TreeMap;

import java.util.TreeMap;
import java.util.Comparator;

public class TreeMapCustomComparator {

    // Topic: TreeMap - Custom Comparator
    // Question: Sort TreeMap keys in descending order using Comparator.
    // Important Notes:
    // 1. Comparator defines custom ordering.
    // 2. Comparator.reverseOrder() sorts keys in descending order.
    // 3. Original natural ordering is ascending.

    public static void main(String[] args) {

        // 1. Descending Integer Order
        TreeMap<Integer, String> numbers =
                new TreeMap<>(Comparator.reverseOrder());

        numbers.put(10, "Ten");
        numbers.put(40, "Forty");
        numbers.put(20, "Twenty");
        numbers.put(30, "Thirty");

        System.out.println("Descending Order: " + numbers);

        // 2. Descending String Order
        TreeMap<String, Integer> languages =
                new TreeMap<>(Comparator.reverseOrder());

        languages.put("Java", 1);
        languages.put("Python", 2);
        languages.put("C++", 3);
        languages.put("JavaScript", 4);

        System.out.println("Descending Strings: " + languages);

        // 3. Custom Lambda Comparator
        TreeMap<Integer, String> customMap =
                new TreeMap<>((a, b) -> Integer.compare(b, a));

        customMap.put(5, "Five");
        customMap.put(15, "Fifteen");
        customMap.put(10, "Ten");

        System.out.println("Lambda Comparator: " + customMap);
    }
}

/*
Expected Output:

Descending Order: {40=Forty, 30=Thirty, 20=Twenty, 10=Ten}
Descending Strings: {Python=2, JavaScript=4, Java=1, C++=3}
Lambda Comparator: {15=Fifteen, 10=Ten, 5=Five}

Time Complexity:
put() - O(log n)

Space Complexity: O(n)
*/