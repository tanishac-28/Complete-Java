// Topic: Iterator vs ListIterator

// Question:
// Demonstrate the differences between Iterator
// and ListIterator using an ArrayList.

import java.util.*;

public class IteratorVsListIterator {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        // Iterator
        Iterator<Integer> itr = numbers.iterator();

        System.out.println("Iterator Forward Traversal:");

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // ListIterator
        ListIterator<Integer> listItr = numbers.listIterator();

        System.out.println("\nListIterator Forward Traversal:");

        while (listItr.hasNext()) {
            System.out.println(listItr.next());
        }

        System.out.println("\nListIterator Backward Traversal:");

        while (listItr.hasPrevious()) {
            System.out.println(listItr.previous());
        }

        // ListIterator can insert elements
        listItr.add(99);

        System.out.println("\nAfter ListIterator add(): " + numbers);
    }
}

/*
Output:

Iterator Forward Traversal:
10
20
30

ListIterator Forward Traversal:
10
20
30

ListIterator Backward Traversal:
30
20
10

After ListIterator add(): [99, 10, 20, 30]

Explanation:

1. Iterator supports forward traversal only.
2. ListIterator supports forward and backward traversal.
3. Iterator supports remove().
4. ListIterator supports add(), set() and remove().
5. ListIterator is available only for List implementations.

Time Complexity: O(n) for traversal.
Space Complexity: O(1) auxiliary space.
*/