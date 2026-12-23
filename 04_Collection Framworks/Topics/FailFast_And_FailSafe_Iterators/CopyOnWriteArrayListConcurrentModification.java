package Topics.FailFast_And_FailSafe_Iterators;

// Topic: Fail-Fast vs Fail-Safe Iterators
// Question: Demonstrate modification during CopyOnWriteArrayList iteration.

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

class CopyOnWriteArrayListConcurrentModification {

    public static void main(String[] args) {

        CopyOnWriteArrayList<String> names =
                new CopyOnWriteArrayList<>();

        names.add("Amit");
        names.add("Rahul");
        names.add("Priya");

        Iterator<String> iterator = names.iterator();

        while (iterator.hasNext()) {

            String name = iterator.next();

            System.out.println(name);

            if (name.equals("Rahul")) {
                names.add("Tanisha");
            }
        }

        System.out.println("Updated List:");
        System.out.println(names);
    }
}

/*
Output:
Amit
Rahul
Priya

Updated List:
[Amit, Rahul, Priya, Tanisha]

Important Notes:
1. Adding an element creates a new backing array.
2. Existing Iterator continues using its old snapshot.
3. No CME is thrown for this modification.
4. CopyOnWriteArrayList is suitable for read-heavy workloads.

Time Complexity: O(n) traversal.
Write operation: O(n) due to array copying.
*/