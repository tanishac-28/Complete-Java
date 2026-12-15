// Topic: Vector

// Question:
// Demonstrate basic Vector operations including
// insertion, deletion, searching, updating and capacity.

import java.util.Vector;

public class VectorOp {

    public static void main(String[] args) {

        // 1. Create Vector
        Vector<Integer> numbers = new Vector<>();

        // 2. Add elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        System.out.println("Original Vector: " + numbers);

        
        // 3. Add at specific index
        numbers.add(2, 25);

        System.out.println("After Insertion: " + numbers);


        // 4. Access elements
        System.out.println("Element at index 1: " + numbers.get(1));
        System.out.println("First Element: " + numbers.firstElement());
        System.out.println("Last Element: " + numbers.lastElement());


        // 5. Update element
        numbers.set(1, 15);

        System.out.println("After Update: " + numbers);


        // 6. Remove elements
        numbers.remove(2);
        numbers.remove(Integer.valueOf(40));

        System.out.println("After Removal: " + numbers);

        
        // 7. Search
        System.out.println("Contains 30: " + numbers.contains(30));
        System.out.println("Index of 30: " + numbers.indexOf(30));

        
        // 8. Capacity and Size
        System.out.println("Size: " + numbers.size());
        System.out.println("Capacity: " + numbers.capacity());


        // 9. Ensure capacity
        numbers.ensureCapacity(50);

        System.out.println("After ensureCapacity: " + numbers.capacity());


        // 10. Traversal
        System.out.println("Vector Elements:");

        for (int i = 0; i < numbers.size(); i++) {
            System.out.println(numbers.get(i));
        }

        
        // 11. Clear
        numbers.clear();

        System.out.println("After Clear: " + numbers);
        System.out.println("Is Empty: " + numbers.isEmpty());
    }
}

/*
Output:

Original Vector: [10, 20, 30, 40]
After Insertion: [10, 20, 25, 30, 40]
Element at index 1: 20
First Element: 10
Last Element: 40
After Update: [10, 15, 25, 30, 40]
After Removal: [10, 15, 30]
Contains 30: true
Index of 30: 2
Size: 3
Capacity: 10
After ensureCapacity: 50
Vector Elements:
10
15
30
After Clear: []
Is Empty: true

Time Complexity:
get(): O(1)
set(): O(1)
add(element): Amortized O(1)
add(index, element): O(n)
remove(index): O(n)
contains(): O(n)

Space Complexity: O(n)
*/