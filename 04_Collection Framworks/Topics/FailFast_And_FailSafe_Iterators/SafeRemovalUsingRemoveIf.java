package Topics.FailFast_And_FailSafe_Iterators;

// Topic: Fail-Fast vs Fail-Safe Iterators
// Question: Remove elements using removeIf().

import java.util.ArrayList;

class SafeRemovalUsingRemoveIf {

    public static void main(String[] args) {

        ArrayList<Integer> nums = new ArrayList<>();

        nums.add(10);
        nums.add(15);
        nums.add(20);
        nums.add(25);
        nums.add(30);

        nums.removeIf(num -> num % 2 == 0);

        System.out.println(nums);
    }
}

/*
Output:
[15, 25]

Important Notes:
1. removeIf() removes elements satisfying a condition.
2. Introduced in Java 8.
3. It is useful for conditional removal.
4. It should not be confused with concurrent thread safety.

Time Complexity: O(n) for ArrayList's typical implementation.
Auxiliary Space: Implementation dependent.
*/