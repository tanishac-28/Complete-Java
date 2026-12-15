// Topic: Iterator Traversal

// Question:
// Create an ArrayList containing 10, 20, 30, 40, 50.
// Use Iterator, hasNext() and next() to traverse
// and print all elements.

import java.util.*;

public class IteratorTraversal {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        // Create Iterator
        Iterator<Integer> itr = numbers.iterator();

        // Traverse using Iterator
        while (itr.hasNext()) {

            int value = itr.next();

            System.out.println(value);
        }
    }
}

/*
Output:

10
20
30
40
50

Explanation:

1. iterator() creates an Iterator object.
2. hasNext() checks whether another element exists.
3. next() returns the next element.
4. Iterator moves forward only.

Time Complexity: O(n)
Space Complexity: O(1) auxiliary space.
*/