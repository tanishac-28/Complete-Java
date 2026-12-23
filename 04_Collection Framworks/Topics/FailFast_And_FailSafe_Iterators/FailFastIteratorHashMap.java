package Topics.FailFast_And_FailSafe_Iterators;

// Topic: Fail-Fast vs Fail-Safe Iterators
// Question: Demonstrate Fail-Fast behaviour of HashMap Iterator.

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

class FailFastIteratorHashMap {

    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(1, "Amit");
        students.put(2, "Rahul");
        students.put(3, "Priya");

        Iterator<Map.Entry<Integer, String>> iterator =
                students.entrySet().iterator();

        System.out.println(iterator.next());

        students.put(4, "Tanisha");

        System.out.println(iterator.next());
    }
}

/*
Expected Output:
First entry may be printed.
Then ConcurrentModificationException may occur.

Important Notes:
1. HashMap Iterator is Fail-Fast.
2. Adding a new key is a structural modification.
3. Replacing the value of an existing key is not structural.

Time Complexity: O(n)
Auxiliary Space: O(1)
*/