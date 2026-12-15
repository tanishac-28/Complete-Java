package Topics.LinkedHashSet;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/*
Topic: LinkedHashSet - Comparison with HashSet

Question:
Create HashSet and LinkedHashSet and compare their
duplicate handling and iteration order.

Important Notes:
1. Both Sets do not allow duplicates.
2. HashSet does not guarantee insertion order.
3. LinkedHashSet maintains insertion order.
*/

public class LinkedHashSetComparison {

    public static void main(String[] args) {

        // 1. Creating HashSet
        Set<Integer> hashSet = new HashSet<>();

        // 2. Adding elements to HashSet
        hashSet.add(30);
        hashSet.add(10);
        hashSet.add(20);
        hashSet.add(10);

        // 3. Displaying HashSet
        System.out.println("HashSet: " + hashSet);

        // 4. Creating LinkedHashSet
        Set<Integer> linkedSet = new LinkedHashSet<>();

        // 5. Adding elements to LinkedHashSet
        linkedSet.add(30);
        linkedSet.add(10);
        linkedSet.add(20);
        linkedSet.add(10);

        // 6. Displaying LinkedHashSet
        System.out.println("LinkedHashSet: " + linkedSet);

        // 7. Checking HashSet size
        System.out.println("HashSet Size: " + hashSet.size());

        // 8. Checking LinkedHashSet size
        System.out.println("LinkedHashSet Size: " + linkedSet.size());
    }
}

/*
Possible Output:

HashSet: [20, 10, 30]
LinkedHashSet: [30, 10, 20]
HashSet Size: 3
LinkedHashSet Size: 3

Note:
HashSet output order may vary.
LinkedHashSet preserves insertion order.

Time Complexity:
add() - O(1) average
size() - O(1)

Space Complexity: O(n)
*/