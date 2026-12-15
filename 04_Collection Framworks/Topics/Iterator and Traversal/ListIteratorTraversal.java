// Topic: ListIterator Forward and Backward Traversal

// Question:
// Create an ArrayList containing 10, 20, 30, 40.
// Use ListIterator to traverse the list in both
// forward and backward directions.

import java.util.*;

public class ListIteratorTraversal {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        ListIterator<Integer> itr = numbers.listIterator();

        // Forward Traversal
        System.out.println("Forward Traversal:");

        while (itr.hasNext()) {

            System.out.println(itr.next());
        }

        // Backward Traversal
        System.out.println("Backward Traversal:");

        while (itr.hasPrevious()) {

            System.out.println(itr.previous());
        }
    }
}

/*
Output:

Forward Traversal:
10
20
30
40

Backward Traversal:
40
30
20
10

Explanation:

1. listIterator() creates a ListIterator.
2. hasNext() checks for the next element.
3. next() moves forward.
4. hasPrevious() checks for the previous element.
5. previous() moves backward.

Important:
Iterator supports only forward traversal.
ListIterator supports both forward and backward
traversal.

Time Complexity: O(n)
Space Complexity: O(1) auxiliary space.
*/