/*
 * Topic: NavigableSet - Empty Set and Boundary Cases
 *
 * Question:
 * Demonstrate empty-set operations, duplicate handling,
 * missing elements and navigation boundary cases.
 *
 * Important Notes:
 * - first() and last() throw NoSuchElementException on an empty set.
 * - pollFirst() and pollLast() return null on an empty set.
 * - Navigation methods return null if no matching element exists.
 * - Duplicate elements are not stored.
 */

import java.util.NavigableSet;
import java.util.TreeSet;
import java.util.NoSuchElementException;

public class NavigableSetBoundaryCases {

    public static void main(String[] args) {

        // 1. Creating Empty Set
        NavigableSet<Integer> numbers = new TreeSet<>();

        // 2. Empty set checks
        System.out.println("Is Empty: " + numbers.isEmpty());
        System.out.println("Poll First: " + numbers.pollFirst());
        System.out.println("Poll Last: " + numbers.pollLast());

        // 3. Handling first()
        try {
            System.out.println(numbers.first());
        } catch (NoSuchElementException e) {
            System.out.println("First element not available");
        }

        // 4. Adding elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        // 5. Duplicate handling
        System.out.println("Duplicate Added: " + numbers.add(20));

        // 6. Missing element checks
        System.out.println("Contains 50: " + numbers.contains(50));
        System.out.println("Remove 50: " + numbers.remove(50));

        // 7. Boundary navigation
        System.out.println("Lower of 10: " + numbers.lower(10));
        System.out.println("Floor of 5: " + numbers.floor(5));
        System.out.println("Ceiling of 35: " + numbers.ceiling(35));
        System.out.println("Higher of 30: " + numbers.higher(30));

        // 8. Final set
        System.out.println("Final Set: " + numbers);
    }
}

/*
 * Expected Output:
 *
 * Is Empty: true
 * Poll First: null
 * Poll Last: null
 * First element not available
 * Duplicate Added: false
 * Contains 50: false
 * Remove 50: false
 * Lower of 10: null
 * Floor of 5: null
 * Ceiling of 35: null
 * Higher of 30: null
 * Final Set: [10, 20, 30]
 *
 * Time Complexity:
 * add(), remove(), contains() - O(log n)
 * Navigation methods - O(log n)
 * pollFirst(), pollLast() - O(log n)
 * first(), last() - O(log n)
 *
 * Space Complexity:
 * O(n)
 */