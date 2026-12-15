package Topics.TreeSet;

import java.util.Set;
import java.util.TreeSet;

/*
Topic: TreeSet - Basic Operations

Question:
Create a TreeSet and perform basic operations like
adding, removing, searching, checking size and clearing.

Important Notes:
1. TreeSet stores unique elements.
2. Elements are stored in sorted order.
3. TreeSet uses natural ordering by default.
4. TreeSet does not allow null with natural ordering.
*/

public class TreeSetOp {

    public static void main(String[] args) {

        // 1. Creating TreeSet
        Set<Integer> nums = new TreeSet<>();

        // 2. Adding elements
        nums.add(40);
        nums.add(10);
        nums.add(30);
        nums.add(20);


        // 3. Displaying sorted elements
        System.out.println("TreeSet: " + nums);


        // 4. Adding duplicate element
        nums.add(20);
        System.out.println("After Duplicate: " + nums);


        // 5. Checking element
        System.out.println("Contains 30: " + nums.contains(30));

        
        // 6. Removing element
        nums.remove(10);
        System.out.println("After Removal: " + nums);


        // 7. Checking size
        System.out.println("Size: " + nums.size());


        // 8. Checking empty Set
        System.out.println("Is Empty: " + nums.isEmpty());

        
        // 9. Clearing all elements
        nums.clear();
        System.out.println("After Clear: " + nums);
    }
}

/*
Output:

TreeSet: [10, 20, 30, 40]
After Duplicate: [10, 20, 30, 40]
Contains 30: true
After Removal: [20, 30, 40]
Size: 3
Is Empty: false
After Clear: []

Time Complexity:
add()       - O(log n)
remove()    - O(log n)
contains()  - O(log n)
size()      - O(1)
clear()     - O(n)

Space Complexity: O(n)
*/