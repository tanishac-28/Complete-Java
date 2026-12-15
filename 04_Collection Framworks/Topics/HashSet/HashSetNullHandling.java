package Topics.HashSet;

import java.util.HashSet;
import java.util.Set;

/*
Topic: HashSet - Null Handling

Question:
Create a HashSet and demonstrate how it handles
null elements along with normal elements.

Important Notes:
1. HashSet allows one null element.
2. Multiple null values are treated as duplicates.
3. HashSet does not maintain insertion order.
*/

public class HashSetNullHandling {

    public static void main(String[] args) {

        // 1. Creating HashSet
        Set<Integer> nums = new HashSet<>();

        // 2. Adding normal elements
        nums.add(10);
        nums.add(20);

        // 3. Adding null element
        System.out.println("Add null: " + nums.add(null));

        // 4. Adding duplicate null element
        System.out.println("Add null again: " + nums.add(null));

        // 5. Displaying HashSet
        System.out.println("HashSet: " + nums);

        // 6. Checking null element
        System.out.println("Contains null: " + nums.contains(null));

        // 7. Removing null element
        nums.remove(null);

        // 8. Displaying HashSet after removal
        System.out.println("After Removal: " + nums);
    }
}

/*
Possible Output:

Add null: true
Add null again: false
HashSet: [null, 20, 10]
Contains null: true
After Removal: [20, 10]

Note:
HashSet does not guarantee iteration order.

Time Complexity:
add()       - O(1) average
contains()  - O(1) average
remove()    - O(1) average

Space Complexity: O(n)
*/