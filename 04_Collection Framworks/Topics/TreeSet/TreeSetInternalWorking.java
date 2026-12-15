package Topics.TreeSet;

/*
 * Topic: TreeSet - Internal Working
 *
 * Question:
 * Demonstrate TreeSet's sorted storage, duplicate handling,
 * searching and removal using its Red-Black Tree implementation.
 *
 * Important Notes:
 * - TreeSet internally uses a TreeMap.
 * - TreeMap uses a Red-Black Tree.
 * - Elements remain sorted automatically.
 * - add(), remove() and contains() take O(log n) time.
 * - Comparator result 0 means duplicate for TreeSet.
 */

import java.util.TreeSet;

public class TreeSetInternalWorking {

    public static void main(String[] args) {

        // 1. Creating TreeSet
        TreeSet<Integer> numbers = new TreeSet<>();

        // 2. Adding elements
        numbers.add(50);
        numbers.add(30);
        numbers.add(70);
        numbers.add(20);
        numbers.add(40);
        numbers.add(60);
        numbers.add(80);

        // 3. Displaying sorted elements
        System.out.println("TreeSet: " + numbers);

        // 4. Checking elements
        System.out.println("Contains 40: " + numbers.contains(40));
        System.out.println("Contains 90: " + numbers.contains(90));

        // 5. Adding duplicate
        boolean result = numbers.add(40);
        System.out.println("Duplicate added: " + result);

        // 6. Removing element
        numbers.remove(30);
        System.out.println("After removal: " + numbers);

        // 7. Displaying size
        System.out.println("Size: " + numbers.size());
    }
}

/*
 * Expected Output:
 *
 * TreeSet: [20, 30, 40, 50, 60, 70, 80]
 * Contains 40: true
 * Contains 90: false
 * Duplicate added: false
 * After removal: [20, 40, 50, 60, 70, 80]
 * Size: 6
 *
 * Time Complexity:
 * add()      - O(log n)
 * remove()   - O(log n)
 * contains() - O(log n)
 * size()     - O(1)
 *
 * Space Complexity:
 * O(n)
 */