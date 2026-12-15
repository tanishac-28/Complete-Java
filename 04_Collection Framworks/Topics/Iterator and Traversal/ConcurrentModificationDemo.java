
// Topic: ConcurrentModificationException

// Question:
// Demonstrate ConcurrentModificationException by
// modifying an ArrayList directly while iterating.
// Then show the correct way using Iterator.remove().

import java.util.*;

public class ConcurrentModificationDemo {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        // Incorrect approach
        System.out.println("Direct Modification:");

        try {
            for (Integer value : numbers) {

                if (value == 20) {
                    numbers.remove(value);
                }
            }
        }
        catch (ConcurrentModificationException e) {
            System.out.println("ConcurrentModificationException occurred!");
        }

        // Correct approach
        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        Iterator<Integer> itr = list.iterator();

        while (itr.hasNext()) {

            int value = itr.next();

            if (value == 20) {
                itr.remove();
            }
        }

        System.out.println("After Safe Removal: " + list);
    }
}

/*
Output:

Direct Modification:
ConcurrentModificationException occurred!
After Safe Removal: [10, 30, 40]

Explanation:

1. Structural modification of a collection directly
   during fail-fast iteration can trigger this exception.
2. Iterator.remove() safely removes the current element.
3. Fail-fast behaviour is best-effort, not guaranteed
   in every concurrent modification situation.

Time Complexity: O(n)
Space Complexity: O(1) auxiliary space.
*/