package Topics.FailFast_And_FailSafe_Iterators;

// Topic: Fail-Fast vs Fail-Safe Iterators
// Question: Traverse an ArrayList using Iterator.

import java.util.ArrayList;
import java.util.Iterator;

class BasicIteratorTraversal {

    public static void main(String[] args) {

        ArrayList<Integer> nums = new ArrayList<>();

        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(40);
        nums.add(50);

        Iterator<Integer> iterator = nums.iterator();

        while (iterator.hasNext()) {

            Integer num = iterator.next();

            System.out.println(num);
        }
    }
}

/*
Output:
10
20
30
40
50

Important Notes:
1. iterator() creates an Iterator for the collection.
2. hasNext() checks whether another element exists.
3. next() returns the next element.
4. Iterator traverses elements in forward direction.

Time Complexity: O(n)
Space Complexity: O(1) auxiliary space.
*/