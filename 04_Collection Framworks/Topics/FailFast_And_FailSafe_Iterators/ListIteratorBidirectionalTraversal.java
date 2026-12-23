package Topics.FailFast_And_FailSafe_Iterators;

// Topic: Fail-Fast vs Fail-Safe Iterators
// Question: Traverse an ArrayList in forward and backward directions.

import java.util.ArrayList;
import java.util.ListIterator;

class ListIteratorBidirectionalTraversal {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Amit");
        names.add("Rahul");
        names.add("Priya");

        ListIterator<String> iterator = names.listIterator();

        System.out.println("Forward Traversal:");

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        System.out.println("Backward Traversal:");

        while (iterator.hasPrevious()) {
            System.out.println(iterator.previous());
        }
    }
}

/*
Output:
Forward Traversal:
Amit
Rahul
Priya

Backward Traversal:
Priya
Rahul
Amit

Important Notes:
1. ListIterator supports bidirectional traversal.
2. hasNext() checks forward availability.
3. hasPrevious() checks backward availability.
4. ListIterator works with List implementations.

Time Complexity: O(n)
Auxiliary Space: O(1)
*/