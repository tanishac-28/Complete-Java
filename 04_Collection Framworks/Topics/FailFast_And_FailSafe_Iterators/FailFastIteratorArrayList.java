package Topics.FailFast_And_FailSafe_Iterators;

// Topic: Fail-Fast vs Fail-Safe Iterators
// Question: Demonstrate Fail-Fast behaviour of ArrayList Iterator.

import java.util.ArrayList;
import java.util.Iterator;

class FailFastIteratorArrayList {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Amit");
        names.add("Rahul");
        names.add("Priya");

        Iterator<String> iterator = names.iterator();

        System.out.println(iterator.next());

        names.add("Tanisha");

        System.out.println(iterator.next());
    }
}

/*
Expected Output:
Amit
ConcurrentModificationException

Important Notes:
1. ArrayList Iterator is Fail-Fast.
2. Structural modification changes modCount.
3. Iterator's expectedModCount remains unchanged.
4. Mismatch may cause ConcurrentModificationException.

Time Complexity: O(n)
Auxiliary Space: O(1)
*/