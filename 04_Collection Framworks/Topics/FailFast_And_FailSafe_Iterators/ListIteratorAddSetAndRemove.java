package Topics.FailFast_And_FailSafe_Iterators;

// Topic: Fail-Fast vs Fail-Safe Iterators

// Question: Demonstrate add(), set() and remove() using ListIterator.

import java.util.ArrayList;
import java.util.ListIterator;

class ListIteratorAddSetAndRemove {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Amit");
        names.add("Rahul");
        names.add("Priya");

        ListIterator<String> iterator = names.listIterator();

        while (iterator.hasNext()) {

            String name = iterator.next();

            if (name.equals("Rahul")) {

                iterator.set("Rohan");

                iterator.add("Tanisha");

                iterator.next();

                iterator.remove();
            }
        }

        System.out.println(names);
    }
}

/*
Output:
[Amit, Rohan]

Important Notes:
1. set() replaces the last returned element.
2. add() inserts an element at the current cursor position.
3. remove() removes the last returned element.
4. ListIterator maintains its own cursor position.

Time Complexity: O(n) traversal.
Auxiliary Space: O(1), excluding collection storage.
*/