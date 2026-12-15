/*
 * Topic: SortedSet - Comparator and Custom Sorting
 *
 * Question:
 * Create SortedSets using natural order, reverse order
 * and a custom Comparator.
 *
 * Important Notes:
 * - Natural ordering sorts elements in ascending order.
 * - Comparator defines a custom sorting order.
 * - Comparator returning 0 treats elements as duplicates.
 */

import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetComparator {

    public static void main(String[] args) {

        // 1. Natural ordering
        SortedSet<Integer> numbers = new TreeSet<>();

        numbers.add(40);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);

        System.out.println("Natural Order: " + numbers);

        // 2. Reverse ordering
        SortedSet<Integer> reverseNumbers =
                new TreeSet<>(Comparator.reverseOrder());

        reverseNumbers.addAll(numbers);

        System.out.println("Reverse Order: " + reverseNumbers);

        // 3. Custom Comparator
        SortedSet<String> names = new TreeSet<>(
                Comparator.comparingInt(String::length)
                          .thenComparing(Comparator.naturalOrder())
        );

        // 4. Adding names
        names.add("Riya");
        names.add("Aman");
        names.add("Neha");
        names.add("Tanisha");
        names.add("Raj");

        System.out.println("Sorted Names: " + names);

        // 5. Checking Comparator
        System.out.println(
                "Natural Set Comparator: " + numbers.comparator()
        );

        System.out.println(
                "Reverse Set Comparator: " + reverseNumbers.comparator()
        );
    }
}

/*
 * Expected Output:
 *
 * Natural Order: [10, 20, 30, 40]
 * Reverse Order: [40, 30, 20, 10]
 * Sorted Names: [Raj, Aman, Neha, Riya, Tanisha]
 * Natural Set Comparator: null
 * Reverse Set Comparator: java.util.Collections$ReverseComparator...
 *
 * Note:
 * Comparator object ka exact printed representation JVM-dependent ho sakta hai.
 *
 * Time Complexity:
 * add() - O(log n)
 * addAll() - O(n log n) for this TreeSet-to-TreeSet example
 *
 * Space Complexity:
 * O(n)
 */