package Topics.TreeSet;

/*
 * Topic: TreeSet - Null Handling
 *
 * Question:
 * 1. Check whether TreeSet allows null values.
 * 2. Handle the NullPointerException.
 * 3. Check null handling with a custom Comparator.
 *
 * Important Notes:
 * - Natural-order TreeSet does not allow null.
 * - A Comparator can define how null values are sorted.
 * - Null handling depends on the Comparator implementation.
 */

import java.util.Comparator;
import java.util.TreeSet;

public class TreeSetNullHandling {

    public static void main(String[] args) {

        // 1. Natural-order TreeSet
        TreeSet<Integer> numbers = new TreeSet<>();

        numbers.add(10);
        numbers.add(20);

        try {
            // 2. Adding null
            numbers.add(null);
        } catch (NullPointerException e) {
            System.out.println("Null not allowed in natural-order TreeSet");
        }

        System.out.println("Natural-order TreeSet: " + numbers);

        // 3. Custom Comparator
        TreeSet<Integer> customSet =
                new TreeSet<>(Comparator.nullsFirst(Comparator.naturalOrder()));

        // 4. Adding elements
        customSet.add(30);
        customSet.add(null);
        customSet.add(10);
        customSet.add(20);

        // 5. Displaying elements
        System.out.println("Custom Comparator TreeSet: " + customSet);
    }
}

/*
 * Expected Output:
 *
 * Null not allowed in natural-order TreeSet
 * Natural-order TreeSet: [10, 20]
 * Custom Comparator TreeSet: [null, 10, 20, 30]
 

 * Time Complexity:
 * add() - O(log n)
 *
 * Space Complexity:
 * O(n)
 */