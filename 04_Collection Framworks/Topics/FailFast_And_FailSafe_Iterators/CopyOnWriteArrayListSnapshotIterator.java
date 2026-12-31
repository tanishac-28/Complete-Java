package Topics.FailFast_And_FailSafe_Iterators;

// Topic: Fail-Fast vs Fail-Safe Iterators

// Question: Demonstrate snapshot-based Iterator of CopyOnWriteArrayList.

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

class CopyOnWriteArrayListSnapshotIterator {

    public static void main(String[] args) {

        CopyOnWriteArrayList<Integer> nums =
                new CopyOnWriteArrayList<>();

        nums.add(10);
        nums.add(20);
        nums.add(30);

        Iterator<Integer> iterator = nums.iterator();

        nums.add(40);

        System.out.println("Iterator Elements:");

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        System.out.println("Current List:");
        System.out.println(nums);
    }
}

/*
Output:
Iterator Elements:
10
20
30

Current List:
[10, 20, 30, 40]

Important Notes:
1. Iterator uses a snapshot of the array.
2. Later additions are not visible to that Iterator.
3. Iterator does not throw CME due to these modifications.
4. Snapshot Iterator does not support remove().

Time Complexity: O(n) traversal.
Auxiliary Space: O(1) for Iterator reference;
snapshot storage is maintained by the collection.
*/