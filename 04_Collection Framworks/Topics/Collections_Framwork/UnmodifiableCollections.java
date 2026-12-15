package Topics.Collections_Framwork;

// Topic: Unmodifiable Collections

// Question:
// Create an ArrayList and convert it into an
// unmodifiable List using Collections.unmodifiableList().
// Try to modify the unmodifiable List.

import java.util.*;

public class UnmodifiableCollections {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        // Create unmodifiable List
        List<Integer> readOnlyList =
                Collections.unmodifiableList(numbers);

        System.out.println("Original List: " + numbers);
        System.out.println("Unmodifiable List: " + readOnlyList);

        // Try to modify unmodifiable List
        try {
            readOnlyList.add(40);
        }
        catch (UnsupportedOperationException e) {
            System.out.println("Modification Not Allowed!");
        }

        // Original list can still be modified
        numbers.add(40);

        System.out.println("After modifying original List: " + readOnlyList);
    }
}

/*
Output:

Original List: [10, 20, 30]
Unmodifiable List: [10, 20, 30]
Modification Not Allowed!
After modifying original List: [10, 20, 30, 40]

Explanation:

1. unmodifiableList() prevents modification through its wrapper.
2. add(), remove() and clear() through the wrapper
   throw UnsupportedOperationException.
3. It is a view, not an independent copy.
4. Changes to the original list are visible through the wrapper.

Time Complexity:
Creating wrapper: O(1)
Reading elements: O(1) for indexed access.

Space Complexity:
O(1) additional space for the wrapper.
*/