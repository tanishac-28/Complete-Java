package Topics.HashSet;

import java.util.HashSet;
import java.util.Set;

/*
Topic: HashSet - Duplicate Handling

Question:
Create a HashSet and demonstrate how duplicate
elements are handled using the add() method.

Important Notes:
1. HashSet does not store duplicate elements.
2. add() returns true if the element is added.
3. add() returns false if the element already exists.
*/

public class HashSetDuplicateHandling {

    public static void main(String[] args) {

        // 1. Creating HashSet
        Set<Integer> nums = new HashSet<>();

        // 2. Adding first element
        System.out.println("Add 10: " + nums.add(10));

        // 3. Adding second element
        System.out.println("Add 20: " + nums.add(20));

        // 4. Adding duplicate element
        System.out.println("Add 10: " + nums.add(10));

        // 5. Adding another element
        System.out.println("Add 30: " + nums.add(30));

        // 6. Adding duplicate element again
        System.out.println("Add 20: " + nums.add(20));

        // 7. Displaying HashSet
        System.out.println("HashSet: " + nums);

        // 8. Checking final size
        System.out.println("Size: " + nums.size());
    }
}

/*
Output:

Add 10: true
Add 20: true
Add 10: false
Add 30: true
Add 20: false
HashSet: [20, 10, 30]
Size: 3

Note:
HashSet does not guarantee iteration order.
The displayed order may vary.

Time Complexity:
add()  - O(1) average
size() - O(1)

Space Complexity: O(n)
*/