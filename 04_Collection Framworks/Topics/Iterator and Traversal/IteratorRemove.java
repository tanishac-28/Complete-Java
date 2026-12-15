// Topic: Iterator Remove Operation

// Question:
// Create an ArrayList containing 10, 20, 30, 40, 50.
// Use Iterator to remove all even numbers safely.

import java.util.*;

public class IteratorRemove {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        Iterator<Integer> itr = numbers.iterator();

        while (itr.hasNext()) {

            int value = itr.next();

            if (value % 2 == 0) {
                itr.remove();
            }
        }

        System.out.println("Updated List: " + numbers);
    }
}

/*
Output:

Updated List: []

Explanation:

1. next() returns the current element.
2. itr.remove() removes the last element
   returned by next().
3. Iterator updates its internal traversal state.
4. This is the safe way to remove elements
   during Iterator traversal.

Important:
Calling numbers.remove(value) directly while
using this iterator can cause
ConcurrentModificationException.

Time Complexity: O(n)
Space Complexity: O(1) auxiliary space.
*/