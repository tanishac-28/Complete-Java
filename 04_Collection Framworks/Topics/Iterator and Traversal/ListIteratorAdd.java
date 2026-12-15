// Topic: ListIterator Add Operation

// Question:
// Create an ArrayList containing 10, 20, 30.
// Use ListIterator to insert 99 after 10.

import java.util.*;

public class ListIteratorAdd {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        ListIterator<Integer> itr = numbers.listIterator();

        // Move cursor after 10
        itr.next();

        // Insert 99 at cursor position
        itr.add(99);

        System.out.println("Updated List: " + numbers);
    }
}

/*
Output:

Updated List: [10, 99, 20, 30]

Explanation:

1. listIterator() creates a ListIterator.
2. next() returns 10 and moves cursor after 10.
3. add(99) inserts 99 at the cursor position.
4. The cursor moves after the newly inserted element.

Important:
ListIterator.add() inserts an element.
It does not replace the existing element.

Time Complexity: O(n) overall, including
ArrayList insertion and traversal setup.
Space Complexity: O(1) auxiliary space.
*/