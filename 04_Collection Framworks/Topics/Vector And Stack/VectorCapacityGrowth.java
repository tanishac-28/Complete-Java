// Topic: Vector Capacity Growth

// Question:
// Demonstrate how Vector manages its internal capacity
// using default and custom capacityIncrement.

import java.util.Vector;

public class VectorCapacityGrowth {

    public static void main(String[] args) {

        // 1. Default Vector
        Vector<Integer> numbers = new Vector<>();

        System.out.println("Initial Capacity: " + numbers.capacity());

        // Add 11 elements
        for (int i = 1; i <= 11; i++) {

            numbers.add(i);

            System.out.println(
                "Added: " + i +
                " | Size: " + numbers.size() +
                " | Capacity: " + numbers.capacity()
            );
        }

        
        // 2. Custom capacity and increment
        Vector<Integer> customVector = new Vector<>(3, 2);

        System.out.println("\nCustom Vector:");

        for (int i = 1; i <= 8; i++) {

            customVector.add(i);

            System.out.println(
                "Added: " + i +
                " | Size: " + customVector.size() +
                " | Capacity: " + customVector.capacity()
            );
        }


        // 3. Ensure capacity
        customVector.ensureCapacity(20);

        System.out.println(
            "\nAfter ensureCapacity(20): " +
            customVector.capacity()
        );


        // 4. Trim capacity
        customVector.trimToSize();

        System.out.println(
            "After trimToSize(): " +
            customVector.capacity()
        );
    }
}

/*
Output:

Initial Capacity: 10
Added: 1 | Size: 1 | Capacity: 10
Added: 2 | Size: 2 | Capacity: 10
Added: 3 | Size: 3 | Capacity: 10
Added: 4 | Size: 4 | Capacity: 10
Added: 5 | Size: 5 | Capacity: 10
Added: 6 | Size: 6 | Capacity: 10
Added: 7 | Size: 7 | Capacity: 10
Added: 8 | Size: 8 | Capacity: 10
Added: 9 | Size: 9 | Capacity: 10
Added: 10 | Size: 10 | Capacity: 10
Added: 11 | Size: 11 | Capacity: 20

Custom Vector:
Added: 1 | Size: 1 | Capacity: 3
Added: 2 | Size: 2 | Capacity: 3
Added: 3 | Size: 3 | Capacity: 3
Added: 4 | Size: 4 | Capacity: 5
Added: 5 | Size: 5 | Capacity: 5
Added: 6 | Size: 6 | Capacity: 7
Added: 7 | Size: 7 | Capacity: 7
Added: 8 | Size: 8 | Capacity: 9

After ensureCapacity(20): 20
After trimToSize(): 8

Important:

1. Default Vector capacity = 10.
2. Default growth generally doubles the capacity.
3. Vector(initialCapacity, capacityIncrement)
   allows custom growth increments.
4. ensureCapacity() increases capacity when required.
5. trimToSize() reduces capacity to current size.

Time Complexity:
add(): Amortized O(1)
Resizing: O(n)
trimToSize(): O(n)

Space Complexity: O(n)
*/