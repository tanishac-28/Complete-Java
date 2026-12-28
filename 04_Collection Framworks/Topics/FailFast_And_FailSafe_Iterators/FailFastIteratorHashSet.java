package Topics.FailFast_And_FailSafe_Iterators;
// Topic: Fail-Fast vs Fail-Safe Iterators

// Question: Demonstrate Fail-Fast behaviour of HashSet Iterator.

import java.util.HashSet;
import java.util.Iterator;

class FailFastIteratorHashSet {

    public static void main(String[] args) {

        HashSet<Integer> nums = new HashSet<>();

        nums.add(10);
        nums.add(20);
        nums.add(30);

        Iterator<Integer> iterator = nums.iterator();

        System.out.println(iterator.next());

        nums.add(40);

        System.out.println(iterator.next());
    }
}

/*
Expected Output:
First element may be printed.
Then ConcurrentModificationException may occur.

Important Notes:
1. HashSet Iterator is Fail-Fast.
2. Adding a new element modifies the collection structurally.
3. HashSet does not guarantee iteration order.

Time Complexity: O(n)
Auxiliary Space: O(1)
*/