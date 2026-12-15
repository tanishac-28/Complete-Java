package Topics.Collections_Framwork;

// Topic: Collections Utility Methods

// Question:
// Create an ArrayList and perform:
// 1. Collections.sort()
// 2. Collections.reverse()
// 3. Collections.shuffle()

import java.util.*;

public class CollectionsUtilityMethods {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(50);
        numbers.add(10);
        numbers.add(40);
        numbers.add(20);
        numbers.add(30);

        System.out.println("Original List: " + numbers);

        // sort()
        Collections.sort(numbers);
        System.out.println("After Sorting: " + numbers);

        // reverse()
        Collections.reverse(numbers);
        System.out.println("After Reverse: " + numbers);

        // shuffle()
        Collections.shuffle(numbers);
        System.out.println("After Shuffle: " + numbers);
    }
}

/*
Output (one possible output):

Original List: [50, 10, 40, 20, 30]
After Sorting: [10, 20, 30, 40, 50]
After Reverse: [50, 40, 30, 20, 10]
After Shuffle: [30, 10, 50, 20, 40]

Explanation:

1. sort() sorts elements in ascending order.
2. reverse() reverses the current order.
3. shuffle() randomly rearranges elements.

Time Complexity:
sort(): O(n log n)
reverse(): O(n)
shuffle(): O(n)

Space Complexity:
These operations use O(1) auxiliary
space in the standard implementation.
Shuffle output is not fixed.
*/