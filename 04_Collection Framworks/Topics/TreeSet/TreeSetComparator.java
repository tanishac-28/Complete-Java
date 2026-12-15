package Topics.TreeSet;

import java.util.TreeSet;

/*
Topic: TreeSet - Custom Comparator

Question:
Create TreeSets using custom Comparator logic
to sort integers in ascending and descending order.

Important Notes:
1. Comparator defines custom sorting logic.
2. compare(a, b) returns negative, zero or positive.
3. Returning zero treats elements as equivalent in TreeSet.
*/

public class TreeSetComparator {

    public static void main(String[] args) {

        // 1. Creating TreeSet with custom ascending Comparator
        TreeSet<Integer> ascending = new TreeSet<>(
            (a, b) -> Integer.compare(a, b)
        );

        
        // 2. Adding elements
        ascending.add(40);
        ascending.add(10);
        ascending.add(30);
        ascending.add(20);


        // 3. Displaying ascending order
        System.out.println("Ascending: " + ascending);


        // 4. Creating TreeSet with custom descending Comparator
        TreeSet<Integer> descending = new TreeSet<>(
            (a, b) -> Integer.compare(b, a)
        );


        // 5. Adding elements
        descending.add(40);
        descending.add(10);
        descending.add(30);
        descending.add(20);


        // 6. Displaying descending order
        System.out.println("Descending: " + descending);


        // 7. Checking Comparator
        System.out.println(
            "Comparator Available: " + (ascending.comparator() != null)
        );


        // 8. Checking natural ordering
        TreeSet<Integer> natural = new TreeSet<>();

        System.out.println(
            "Natural Comparator: " + natural.comparator()
        );
    }
}

/*
Output:

Ascending: [10, 20, 30, 40]
Descending: [40, 30, 20, 10]
Comparator Available: true
Natural Comparator: null

Time Complexity:
add() - O(log n)
comparator() - O(1)

Space Complexity: O(n)
*/