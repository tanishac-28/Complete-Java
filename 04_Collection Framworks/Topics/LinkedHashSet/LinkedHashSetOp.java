package Topics.LinkedHashSet;

import java.util.LinkedHashSet;
import java.util.Set;

/*
Topic: LinkedHashSet - Basic Operations

Question:
Create a LinkedHashSet and perform basic operations
like adding, removing, searching, checking size and clearing.

Important Notes:
1. LinkedHashSet does not allow duplicates.
2. It maintains insertion order.
3. It allows one null element.
*/

public class LinkedHashSetOp {

    public static void main(String[] args) {

        // 1. Creating LinkedHashSet
        Set<Integer> nums = new LinkedHashSet<>();

        // 2. Adding elements
        nums.add(10);
        nums.add(20);
        nums.add(30);

        // 3. Adding duplicate element
        nums.add(10);

        // 4. Displaying elements
        System.out.println("LinkedHashSet: " + nums);

        // 5. Checking element
        System.out.println("Contains 20: " + nums.contains(20));

        // 6. Removing element
        nums.remove(20);
        System.out.println("After Removal: " + nums);

        // 7. Checking size
        System.out.println("Size: " + nums.size());

        // 8. Checking empty Set
        System.out.println("Is Empty: " + nums.isEmpty());

        // 9. Clearing all elements
        nums.clear();

        // 10. Displaying after clear
        System.out.println("After Clear: " + nums);
    }
}

/*
Output:

LinkedHashSet: [10, 20, 30]
Contains 20: true
After Removal: [10, 30]
Size: 2
Is Empty: false
After Clear: []

Time Complexity:
add()       - O(1) average
remove()    - O(1) average
contains()  - O(1) average
size()      - O(1)
clear()     - O(n)

Space Complexity: O(n)
*/