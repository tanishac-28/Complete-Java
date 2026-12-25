package Topics.FailFast_And_FailSafe_Iterators;

// Topic: Fail-Fast vs Fail-Safe Iterators

// Question: Demonstrate weakly consistent Iterator of ConcurrentHashMap.

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

class ConcurrentHashMapWeaklyConsistentIterator {

    public static void main(String[] args) {

        ConcurrentHashMap<Integer, String> students =
                new ConcurrentHashMap<>();

        students.put(1, "Amit");
        students.put(2, "Rahul");
        students.put(3, "Priya");

        Iterator<Map.Entry<Integer, String>> iterator =
                students.entrySet().iterator();

        students.put(4, "Tanisha");

        System.out.println("Iterator Elements:");

        while (iterator.hasNext()) {

            Map.Entry<Integer, String> entry = iterator.next();

            System.out.println(entry.getKey() + " " + entry.getValue());
        }

        System.out.println("Current Map:");
        System.out.println(students);
    }
}

/*
Important Notes:
1. ConcurrentHashMap Iterator is weakly consistent.
2. It does not throw CME for concurrent modifications.
3. It may reflect some modifications made after Iterator creation.
4. It is not a snapshot Iterator.
5. Iteration order is not guaranteed.

Time Complexity: O(n) traversal.
Auxiliary Space: O(1) for Iterator reference.
*/