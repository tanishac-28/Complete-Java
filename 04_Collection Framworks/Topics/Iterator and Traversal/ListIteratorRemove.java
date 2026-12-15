// Topic: ListIterator Remove Operation

// Question:
// Create an ArrayList containing 10, 20, 30, 40, 50.
// Use ListIterator to remove all elements greater than 25.

import java.util.*;

public class ListIteratorRemove {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        ListIterator<Integer> itr = numbers.listIterator();

        while (itr.hasNext()) {

            int value = itr.next();

            if (value > 25) {
                itr.remove();
            }
        }

        System.out.println("Updated List: " + numbers);
    }
}

/*
Output:

Updated List: [10, 20]

Explanation:

1. hasNext() checks for the next element.
2. next() returns the current element.
3. remove() removes the last element returned.
4. ListIterator safely updates its cursor.

Important:
remove() can be called only once after a valid
next() or previous() call, unless another
next() or previous() call happens.

Time Complexity: O(n) for ArrayList.
Space Complexity: O(1) auxiliary space.
*/