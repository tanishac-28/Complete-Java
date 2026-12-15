package Topics.LinkedHashSet;

import java.util.LinkedHashSet;
import java.util.Set;

/*
Topic: LinkedHashSet - Insertion Order

Question:
Create a LinkedHashSet and demonstrate that it
maintains the insertion order of elements.

Important Notes:
1. LinkedHashSet maintains insertion order.
2. Duplicate elements are ignored.
3. Removing an element does not change the order of remaining elements.
*/

public class LinkedHashSetInsertionOrder {

    public static void main(String[] args) {

        // 1. Creating LinkedHashSet
        Set<Integer> nums = new LinkedHashSet<>();

        // 2. Adding elements in a specific order
        nums.add(40);
        nums.add(10);
        nums.add(30);
        nums.add(20);

        // 3. Displaying insertion order
        System.out.println("Insertion Order: " + nums);

        // 4. Adding duplicate element
        nums.add(10);

        // 5. Displaying after duplicate addition
        System.out.println("After Duplicate: " + nums);

        // 6. Removing an element
        nums.remove(30);

        // 7. Displaying after removal
        System.out.println("After Removal: " + nums);

        // 8. Adding a new element
        nums.add(50);

        // 9. Displaying final order
        System.out.println("Final Order: " + nums);
    }
}

/*
Output:

Insertion Order: [40, 10, 30, 20]
After Duplicate: [40, 10, 30, 20]
After Removal: [40, 10, 20]
Final Order: [40, 10, 20, 50]

Time Complexity:
add()    - O(1) average
remove() - O(1) average

Space Complexity: O(n)
*/