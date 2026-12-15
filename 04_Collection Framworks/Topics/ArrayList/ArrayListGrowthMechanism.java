package Topics.ArrayList;


// Topic: ArrayList Internal Resizing

// Question:
// Add multiple elements to an ArrayList and understand
// its internal resizing and amortized time complexity.

import java.util.ArrayList;

public class ArrayListGrowthMechanism {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        // Adding elements one by one
        for (int i = 1; i <= 15; i++) {

            numbers.add(i);

            System.out.println(
                "Added: " + i +
                " | Size: " + numbers.size()
            );
        }

        System.out.println("Final ArrayList: " + numbers);
    }
}

/*
Output:

Added: 1 | Size: 1
Added: 2 | Size: 2
Added: 3 | Size: 3
Added: 4 | Size: 4
Added: 5 | Size: 5
Added: 6 | Size: 6
Added: 7 | Size: 7
Added: 8 | Size: 8
Added: 9 | Size: 9
Added: 10 | Size: 10
Added: 11 | Size: 11
Added: 12 | Size: 12
Added: 13 | Size: 13
Added: 14 | Size: 14
Added: 15 | Size: 15

Final ArrayList: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15]

Important:

1. ArrayList internally uses a resizable array.
2. When the internal array becomes full, a larger array
   is allocated and existing elements are copied.
3. In commonly used OpenJDK implementations, growth is
   typically around 1.5 times the old capacity.
4. This growth factor is an implementation detail,
   not a Java API guarantee.

Time Complexity:

Normal insertion at the end: Amortized O(1)
Insertion that triggers resizing: O(n)
Total n insertions: O(n)

Space Complexity: O(n)
*/