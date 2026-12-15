// Topic: IllegalStateException in Iterator

// Question:
// Demonstrate IllegalStateException when remove()
// is called before next(), and show the correct usage.

import java.util.*;

public class IteratorIllegalStateException {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        Iterator<Integer> itr = numbers.iterator();

        // Incorrect usage
        try {
            itr.remove();
        }
        catch (IllegalStateException e) {
            System.out.println("IllegalStateException occurred!");
        }

        // Correct usage
        itr = numbers.iterator();

        int value = itr.next();

        System.out.println("Removed Element: " + value);

        itr.remove();

        System.out.println("Updated List: " + numbers);
    }
}

/*
Output:

IllegalStateException occurred!
Removed Element: 10
Updated List: [20, 30]

Explanation:

1. Iterator.remove() requires a valid preceding next().
2. Calling remove() before next() throws IllegalStateException.
3. Calling remove() twice without another next()
   also throws IllegalStateException.
4. After a successful remove(), another next() is
   required before calling remove() again.

Time Complexity: O(n) overall for ArrayList traversal/removal.
Space Complexity: O(1) auxiliary space.
*/