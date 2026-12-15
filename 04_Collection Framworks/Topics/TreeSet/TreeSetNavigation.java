package Topics.TreeSet;

import java.util.TreeSet;

/*
Topic: TreeSet - Navigation Methods

Question:
Create a TreeSet and perform navigation operations
using lower(), floor(), ceiling(), higher(), first() and last().

Important Notes:
1. lower() returns the greatest element strictly smaller than the given element.
2. floor() returns the greatest element smaller than or equal to the given element.
3. ceiling() returns the smallest element greater than or equal to the given element.
4. higher() returns the smallest element strictly greater than the given element.
*/

public class TreeSetNavigation {

    public static void main(String[] args) {

        // 1. Creating TreeSet
        TreeSet<Integer> nums = new TreeSet<>();


        // 2. Adding elements
        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(40);
        nums.add(50);


        // 3. Displaying TreeSet
        System.out.println("TreeSet: " + nums);


        // 4. Finding lower element
        System.out.println("Lower than 30: " + nums.lower(30));


        // 5. Finding floor element
        System.out.println("Floor of 30: " + nums.floor(30));


        // 6. Finding ceiling element
        System.out.println("Ceiling of 25: " + nums.ceiling(25));


        // 7. Finding higher element
        System.out.println("Higher than 30: " + nums.higher(30));


        // 8. Finding first element
        System.out.println("First: " + nums.first());


        // 9. Finding last element
        System.out.println("Last: " + nums.last());


        // 10. Finding smallest element
        System.out.println("Poll First: " + nums.pollFirst());


        // 11. Finding largest element
        System.out.println("Poll Last: " + nums.pollLast());

        
        // 12. Displaying after polling
        System.out.println("After Polling: " + nums);
    }
}

/*
Output:

TreeSet: [10, 20, 30, 40, 50]
Lower than 30: 20
Floor of 30: 30
Ceiling of 25: 30
Higher than 30: 40
First: 10
Last: 50
Poll First: 10
Poll Last: 50
After Polling: [20, 30, 40]

Time Complexity:
lower()      - O(log n)
floor()      - O(log n)
ceiling()    - O(log n)
higher()     - O(log n)
first()      - O(log n) worst-case
last()       - O(log n) worst-case
pollFirst()  - O(log n)
pollLast()   - O(log n)

Space Complexity: O(n)
*/