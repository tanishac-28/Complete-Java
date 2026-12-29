package Topics.FailFast_And_FailSafe_Iterators;

// Topic: Fail-Fast vs Fail-Safe Iterators

// Question: Demonstrate ConcurrentModificationException using ArrayList.

import java.util.ArrayList;
import java.util.Iterator;

class ConcurrentModificationUsingArrayList {

    public static void main(String[] args) {

        ArrayList<Integer> nums = new ArrayList<>();

        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(40);

        Iterator<Integer> iterator = nums.iterator();

        while (iterator.hasNext()) {

            Integer num = iterator.next();

            System.out.println(num);

            if (num == 20) {
                nums.remove(Integer.valueOf(20));
            }
        }
    }
}

/*
Expected Output:
10
20
Exception in thread "main" java.util.ConcurrentModificationException

Important Notes:
1. ArrayList Iterator is Fail-Fast.
2. Direct remove() modifies the collection structurally.
3. Iterator's expectedModCount does not get updated.
4. The next iterator operation generally detects the modification.
5. Use iterator.remove() for safe removal during iteration.

Time Complexity: O(n)
Space Complexity: O(1) auxiliary space.
*/
