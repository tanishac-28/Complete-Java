package Topics.TreeSet;

import java.util.TreeSet;
import java.util.Comparator;

/*
Topic: TreeSet - Sorting

Question:
Create a TreeSet and demonstrate natural ascending
order and descending order using Comparator.reverseOrder().

Important Notes:
1. TreeSet uses ascending natural order by default.
2. Comparator.reverseOrder() provides descending order.
3. TreeSet automatically maintains sorted order.
*/

public class TreeSetSorting {

    public static void main(String[] args) {

        // 1. Creating TreeSet with natural ordering
        TreeSet<Integer> ascending = new TreeSet<>();

        // 2. Adding elements
        ascending.add(50);
        ascending.add(10);
        ascending.add(40);
        ascending.add(20);
        ascending.add(30);

        // 3. Displaying ascending order
        System.out.println("Ascending Order: " + ascending);

        // 4. Creating TreeSet with reverse ordering
        TreeSet<Integer> descending =
                new TreeSet<>(Comparator.reverseOrder());

        // 5. Adding elements
        descending.add(50);
        descending.add(10);
        descending.add(40);
        descending.add(20);
        descending.add(30);

        // 6. Displaying descending order
        System.out.println("Descending Order: " + descending);

        // 7. Finding first element
        System.out.println("First Element: " + descending.first());

        // 8. Finding last element
        System.out.println("Last Element: " + descending.last());
    }
}

/*
Output:

Ascending Order: [10, 20, 30, 40, 50]
Descending Order: [50, 40, 30, 20, 10]
First Element: 50
Last Element: 10

Time Complexity:
add()   - O(log n)
first() - O(log n) worst-case traversal
last()  - O(log n) worst-case traversal

Space Complexity: O(n)
*/