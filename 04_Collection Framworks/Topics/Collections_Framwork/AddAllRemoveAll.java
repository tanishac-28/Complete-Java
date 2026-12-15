package Topics.Collections_Framwork;

// Topic: addAll() and removeAll()

// Question:
// Create two ArrayLists.
// Perform addAll() to add all elements of one list
// into another list.
// Then perform removeAll() to remove matching elements.

import java.util.*;

public class AddAllRemoveAll {

    public static void main(String[] args) {

        ArrayList<Integer> list1 = new ArrayList<>();

        list1.add(10);
        list1.add(20);
        list1.add(30);

        ArrayList<Integer> list2 = new ArrayList<>();

        list2.add(30);
        list2.add(40);
        list2.add(50);

        // addAll()
        list1.addAll(list2);

        System.out.println("After addAll: " + list1);

        // removeAll()
        list1.removeAll(list2);

        System.out.println("After removeAll: " + list1);
    }
}

/*
Output:

After addAll: [10, 20, 30, 30, 40, 50]
After removeAll: [10, 20]

Explanation:

1. addAll() adds all elements of another collection.
2. Duplicate elements are allowed in ArrayList.
3. removeAll() removes every element that
   is also present in the specified collection.

Time Complexity:
addAll(): O(m + n) approximately.
removeAll(): Depends on collection sizes;
             commonly O(n * m) for ArrayList
             with another ArrayList.

Space Complexity:
O(m) additional space for the added elements.
*/