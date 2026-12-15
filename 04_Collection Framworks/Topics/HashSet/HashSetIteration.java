package Topics.HashSet;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/*
Topic: HashSet - Iteration

Question:
Create a HashSet and iterate through its elements
using different methods.

Important Notes:
1. HashSet does not maintain insertion order.
2. Iterator is used to traverse elements.
3. forEach() can also be used for iteration.
*/

public class HashSetIteration {

    public static void main(String[] args) {

        // 1. Creating HashSet
        Set<Integer> nums = new HashSet<>();

        // 2. Adding elements
        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(40);

        // 3. Iterating using for-each loop
        System.out.println("Using for-each:");

        for (int num : nums) {
            System.out.println(num);
        }

        // 4. Iterating using Iterator
        System.out.println("Using Iterator:");

        Iterator<Integer> itr = nums.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // 5. Iterating using forEach()
        System.out.println("Using forEach():");

        nums.forEach(num -> System.out.println(num));
    }
}

/*
Possible Output:

Using for-each:
10
20
30
40

Using Iterator:
10
20
30
40

Using forEach():
10
20
30
40

Note:
The order shown above is only illustrative.
HashSet does not guarantee iteration order.

Time Complexity:
Each iteration - O(n)

Space Complexity:
O(n) for storing elements.
Iteration auxiliary space - O(1)
*/