/*
 * Topic: NavigableSet - Navigation Methods
 *
 * Question:
 * Demonstrate lower(), floor(), ceiling() and higher()
 * to find elements around a given value.
 *
 * Important Notes:
 * - lower() returns the greatest element strictly smaller than the value.
 * - floor() returns the greatest element smaller than or equal to the value.
 * - ceiling() returns the smallest element greater than or equal to the value.
 * - higher() returns the smallest element strictly greater than the value.
 * - Returns null if no matching element exists.
 */

import java.util.NavigableSet;
import java.util.TreeSet;

public class NavigableSetNavigation {

    public static void main(String[] args) {

        // 1. Creating NavigableSet
        NavigableSet<Integer> numbers = new TreeSet<>();

        // 2. Adding elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        // 3. Navigation methods
        int value = 30;

        System.out.println("Set: " + numbers);
        System.out.println("Value: " + value);

        System.out.println("Lower: " + numbers.lower(value));
        System.out.println("Floor: " + numbers.floor(value));
        System.out.println("Ceiling: " + numbers.ceiling(value));
        System.out.println("Higher: " + numbers.higher(value));

        // 4. Boundary checks
        System.out.println("Lower of 10: " + numbers.lower(10));
        System.out.println("Higher of 50: " + numbers.higher(50));
    }
}

/*
 * Expected Output:
 *
 * Set: [10, 20, 30, 40, 50]
 * Value: 30
 * Lower: 20
 * Floor: 30
 * Ceiling: 30
 * Higher: 40
 * Lower of 10: null
 * Higher of 50: null
 *
 * Time Complexity:
 * lower(), floor(), ceiling(), higher() - O(log n)
 *
 * Space Complexity:
 * O(n)
 */