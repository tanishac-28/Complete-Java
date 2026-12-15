package Topics.Collections_Framwork;

// Topic: retainAll()

// Question:
// Create two ArrayLists.
// Use retainAll() to keep only the common elements
// present in both collections.

import java.util.*;

public class RetainAllOperation {

    public static void main(String[] args) {

        ArrayList<Integer> list1 = new ArrayList<>();

        list1.add(10);
        list1.add(20);
        list1.add(30);
        list1.add(40);
        list1.add(50);

        ArrayList<Integer> list2 = new ArrayList<>();

        list2.add(20);
        list2.add(40);
        list2.add(60);

        System.out.println("List 1: " + list1);
        System.out.println("List 2: " + list2);

        // retainAll()
        list1.retainAll(list2);

        System.out.println("After retainAll: " + list1);
    }
}

/*
Output:

List 1: [10, 20, 30, 40, 50]
List 2: [20, 40, 60]
After retainAll: [20, 40]

Explanation:
1. retainAll() keeps only common elements.
2. Elements not present in list2 are removed.
3. Original list1 gets modified.
4. list2 remains unchanged.

Time Complexity:
O(n * m) in the general case when both
collections are ArrayLists.

Space Complexity:
O(1) auxiliary space, excluding internal
implementation details.
*/
