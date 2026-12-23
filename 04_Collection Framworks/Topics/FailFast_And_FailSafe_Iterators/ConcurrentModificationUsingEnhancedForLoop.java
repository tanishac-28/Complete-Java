package Topics.FailFast_And_FailSafe_Iterators;

// Topic: Fail-Fast vs Fail-Safe Iterators
// Question: Demonstrate ConcurrentModificationException using enhanced for-loop.

import java.util.ArrayList;

class ConcurrentModificationUsingEnhancedForLoop {

    public static void main(String[] args) {

        ArrayList<Integer> nums = new ArrayList<>();

        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(40);

        for (Integer num : nums) {

            System.out.println(num);

            if (num == 20) {
                nums.remove(num);
            }
        }
    }
}

/*
Expected Output:
10
20
ConcurrentModificationException

Important Notes:
1. Enhanced for-loop internally uses an Iterator.
2. Direct structural modification can cause CME.
3. Use Iterator.remove() or removeIf() for safe removal.

Time Complexity: O(n)
Auxiliary Space: O(1)
*/