package Topics.FailFast_And_FailSafe_Iterators;

// Topic: Fail-Fast vs Fail-Safe Iterators

// Question: Understand modCount and expectedModCount conceptually.

import java.util.ArrayList;
import java.util.Iterator;

class ModCountAndExpectedModCountConcept {

    public static void main(String[] args) {

        ArrayList<Integer> nums = new ArrayList<>();

        nums.add(10);
        nums.add(20);
        nums.add(30);

        Iterator<Integer> iterator = nums.iterator();

        /*
         Conceptual internal state:

         After adding 3 elements:
         modCount = 3

         Iterator creation:
         expectedModCount = 3
        */

        System.out.println(iterator.next());

        nums.add(40);

        /*
         After structural modification:

         modCount = 4
         expectedModCount = 3

         Mismatch can cause CME during
         the next relevant Iterator operation.
        */

        System.out.println(iterator.next());
    }
}

/*
Expected Output:
10
ConcurrentModificationException

Important Notes:
1. modCount belongs to the collection implementation.
2. expectedModCount belongs to the Iterator implementation.
3. These are internal implementation details.
4. This program demonstrates the concept;
   it does not directly access either field.

Time Complexity: O(n)
Auxiliary Space: O(1)
*/