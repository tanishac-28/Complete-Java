package Topics.ArrayList;

// Topic: ArrayList Internal Resizing

// Question:
// Demonstrate ArrayList size, capacity management,
// ensureCapacity() and trimToSize().

import java.util.*;

public class ArrayListInternalResizing {

    public static void main(String[] args) {

        // 1. Default ArrayList
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("Initial Size: " + numbers.size());


        // 2. Add elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        System.out.println("After Adding Elements: " + numbers);
        System.out.println("Current Size: " + numbers.size());


        // 3. ensureCapacity()
        numbers.ensureCapacity(100);

        System.out.println("After ensureCapacity(100): " + numbers.size());


        // 4. trimToSize()
        numbers.trimToSize();

        System.out.println("After trimToSize(): " + numbers.size());


        // 5. Pre-sized ArrayList
        ArrayList<Integer> preSizedList = new ArrayList<>(100);

        preSizedList.add(50);
        preSizedList.add(60);

        System.out.println("Pre-sized List: " + preSizedList);
        System.out.println("Pre-sized List Size: " + preSizedList.size());
    }
}

/*
Output:

Initial Size: 0
After Adding Elements: [10, 20, 30]
Current Size: 3
After ensureCapacity(100): 3
After trimToSize(): 3
Pre-sized List: [50, 60]
Pre-sized List Size: 2

Important Explanation:

1. Size = Number of elements currently stored.
2. Capacity = Internal storage space available.
3. Capacity is not directly exposed by ArrayList's public API.
4. ensureCapacity(100) requests enough internal capacity
   for at least 100 elements.
5. trimToSize() requests that internal capacity be
   reduced to the current size.
6. new ArrayList<>(100) creates an ArrayList with
   an initial capacity of 100, not 100 elements.

Time Complexity:
add(): Amortized O(1)
ensureCapacity(): Depends on whether resizing is needed.
trimToSize(): O(n) if copying is required.

Space Complexity: O(n) for stored elements.
*/