import java.util.Set;
import java.util.LinkedHashSet;

/*
Topic: Set Interface Fundamentals

Question:
Create a Set and demonstrate how it handles duplicate
elements. Check the return value of add() when adding
both unique and duplicate elements.

Important Notes:
1. Set does not allow duplicate elements.
2. add() returns true when an element is added.
3. add() returns false when an element already exists.
*/

public class SetDuplicateElements {

    public static void main(String[] args) {

        Set<Integer> nums = new LinkedHashSet<>();

        // 1. Adding first element
        System.out.println("Add 10: " + nums.add(10));

        // 2. Adding another unique element
        System.out.println("Add 20: " + nums.add(20));

        // 3. Adding duplicate element
        System.out.println("Add 10: " + nums.add(10));

        // 4. Adding another unique element
        System.out.println("Add 30: " + nums.add(30));

        // 5. Displaying Set
        System.out.println("Set: " + nums);

        // 6. Checking final size
        System.out.println("Size: " + nums.size());
    }
}

/*
Output:

Add 10: true
Add 20: true
Add 10: false
Add 30: true
Set: [10, 20, 30]
Size: 3

Time Complexity:
add()  - O(1) average
size() - O(1)

Space Complexity: O(n)
*/