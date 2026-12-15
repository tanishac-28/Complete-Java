package Topics.HashSet;

import java.util.HashSet;
import java.util.Set;
/*
Topic: HashSet

Question:
Create a HashSet and perform basic operations like
adding, removing, searching, checking size and clearing.

Important Notes:
1. HashSet does not allow duplicates.
2. HashSet does not maintain insertion order.
3. HashSet allows one null element.
*/

public class HashSetOp {

    public static void main(String[] args) {

        // 1. Creating HashSet
        Set<Integer> nums = new HashSet<>();

        // 2. Adding elements
        nums.add(10);
        nums.add(20);
        nums.add(30);

        // 3. Adding duplicate element
        nums.add(10);

        // 4. Displaying elements
        System.out.println("HashSet: " + nums);

        // 5. Checking element
        System.out.println("Contains 20: " + nums.contains(20));

        // 6. Removing element
        nums.remove(30);
        System.out.println("After Removal: " + nums);

        // 7. Checking size
        System.out.println("Size: " + nums.size());

        // 8. Checking empty HashSet
        System.out.println("Is Empty: " + nums.isEmpty());

        // 9. Clearing all elements
        nums.clear();

        System.out.println("After Clear: " + nums);
    }
}

/*
Possible Output:

HashSet: [20, 10, 30]
Contains 20: true
After Removal: [20, 10]
Size: 2
Is Empty: false
After Clear: []

Note:
HashSet does not guarantee element order.
The displayed order may vary.

Time Complexity:
add()       - O(1) average
remove()    - O(1) average
contains()  - O(1) average
size()      - O(1)
clear()     - O(n)

Space Complexity: O(n)
*/