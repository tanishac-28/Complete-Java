import java.util.Set;
import java.util.LinkedHashSet;

/*
Topic: Set Interface Fundamentals

Question:
Create a Set and perform basic operations like
adding, removing, searching, checking size and clearing.

Important Notes:
1. Set does not allow duplicate elements.
2. Set is an interface.
3. LinkedHashSet maintains insertion order.
*/

class SetInterfaceOp {

    public static void main(String[] args) {

        Set<Integer> nums = new LinkedHashSet<>();

        // Adding elements
        nums.add(10);
        nums.add(20);
        nums.add(30);

        // Adding duplicate element
        nums.add(10);


        // Displaying elements
        System.out.println("Set: " + nums);


        // Checking element
        System.out.println("Contains 20: " + nums.contains(20));


        // Removing element
        nums.remove(30);

        System.out.println("After Removal: " + nums);


        // Checking size
        System.out.println("Size: " + nums.size());


        // Checking empty Set
        System.out.println("Is Empty: " + nums.isEmpty());


        // Clearing all elements
        nums.clear();

        System.out.println("After Clear: " + nums);

        
        // Checking empty Set
        System.out.println("Is Empty: " + nums.isEmpty());
    }
}

/*
Output:

Set: [10, 20, 30]
Contains 20: true
After Removal: [10, 20]
Size: 2
Is Empty: false
After Clear: []
Is Empty: true

Time Complexity:
add()       - O(1) average
remove()    - O(1) average
contains()  - O(1) average
size()      - O(1)
clear()     - O(n)

Space Complexity: O(n)
*/