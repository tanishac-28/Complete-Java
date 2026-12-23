package Topics.FailFast_And_FailSafe_Iterators;

// Topic: Fail-Fast vs Fail-Safe Iterators
// Question: Demonstrate hasNext() and next() methods.

import java.util.ArrayList;
import java.util.Iterator;

class IteratorHasNextAndNextMethods {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Tanisha");
        names.add("Rahul");
        names.add("Priya");

        Iterator<String> iterator = names.iterator();

        System.out.println(iterator.hasNext());

        System.out.println(iterator.next());

        System.out.println(iterator.hasNext());

        System.out.println(iterator.next());

        System.out.println(iterator.hasNext());

        System.out.println(iterator.next());

        System.out.println(iterator.hasNext());
    }
}

/*
Output:
true
Tanisha
true
Rahul
true
Priya
false

Important Notes:
1. hasNext() checks whether another element exists.
2. next() returns the next element.
3. hasNext() does not move the Iterator.
4. Calling next() when no element exists throws NoSuchElementException.

Time Complexity: O(n)
Space Complexity: O(1) auxiliary space.
*/
