package Topics.FailFast_And_FailSafe_Iterators;

// Topic: Fail-Fast vs Fail-Safe Iterators
// Question: Compare ArrayList and CopyOnWriteArrayList Iterators.

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

class FailFastVsFailSafeComparison {

    public static void main(String[] args) {

        System.out.println("Fail-Fast Iterator:");

        ArrayList<Integer> nums = new ArrayList<>();

        nums.add(10);
        nums.add(20);
        nums.add(30);

        Iterator<Integer> iterator1 = nums.iterator();

        nums.add(40);

        try {

            while (iterator1.hasNext()) {
                System.out.println(iterator1.next());
            }

        } catch (Exception e) {

            System.out.println(e.getClass().getSimpleName());
        }

        System.out.println("\nSnapshot-based Iterator:");

        CopyOnWriteArrayList<Integer> numbers =
                new CopyOnWriteArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        Iterator<Integer> iterator2 = numbers.iterator();

        numbers.add(40);

        while (iterator2.hasNext()) {
            System.out.println(iterator2.next());
        }

        System.out.println("Current List: " + numbers);
    }
}

/*
Expected Output:

Fail-Fast Iterator:
ConcurrentModificationException

Snapshot-based Iterator:
10
20
30
Current List: [10, 20, 30, 40]

Important Notes:
1. ArrayList Iterator is Fail-Fast.
2. CopyOnWriteArrayList Iterator is snapshot-based.
3. Snapshot Iterator does not see later modifications.
4. Fail-Fast detection is best-effort.

Time Complexity: O(n)
Auxiliary Space: O(1), excluding collection storage.
*/