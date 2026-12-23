package Topics.FailFast_And_FailSafe_Iterators;

// Topic: Fail-Fast vs Fail-Safe Iterators
// Question: Remove elements safely using Iterator.remove().

import java.util.ArrayList;
import java.util.Iterator;

class SafeRemovalUsingIterator {

    public static void main(String[] args) {

        ArrayList<Integer> nums = new ArrayList<>();

        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(40);

        Iterator<Integer> iterator = nums.iterator();

        while (iterator.hasNext()) {

            Integer num = iterator.next();

            if (num == 20) {
                iterator.remove();
            }
        }

        System.out.println(nums);
    }
}

/*
Output:
[10, 30, 40]

Important Notes:
1. Iterator.remove() safely removes the last returned element.
2. It updates the Iterator's expected modification count.
3. Calling remove() twice without next() is illegal.

Time Complexity: O(n)
Auxiliary Space: O(1)
*/