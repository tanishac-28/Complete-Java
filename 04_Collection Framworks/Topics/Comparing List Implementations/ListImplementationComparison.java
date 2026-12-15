// Topic: Comparing List Implementations

// Question:
// Demonstrate common operations of ArrayList, LinkedList,
// Vector and Stack.

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;
import java.util.Stack;

public class ListImplementationComparison {

    public static void main(String[] args) {

        // 1. ArrayList
        ArrayList<Integer> arrayList = new ArrayList<>();

        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(30);

        System.out.println("ArrayList: " + arrayList);
        System.out.println("ArrayList get(1): " + arrayList.get(1));


        // 2. LinkedList
        LinkedList<Integer> linkedList = new LinkedList<>();

        linkedList.add(10);
        linkedList.add(20);
        linkedList.add(30);

        linkedList.addFirst(5);
        linkedList.addLast(40);

        System.out.println("LinkedList: " + linkedList);
        System.out.println("LinkedList get(1): " + linkedList.get(1));


        // 3. Vector
        Vector<Integer> vector = new Vector<>();

        vector.add(10);
        vector.add(20);
        vector.add(30);

        System.out.println("Vector: " + vector);
        System.out.println("Vector Capacity: " + vector.capacity());


        // 4. Stack
        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Stack: " + stack);
        System.out.println("Stack Top: " + stack.peek());
        System.out.println("Stack Pop: " + stack.pop());


        // 5. Common operation: contains()
        System.out.println(
            "ArrayList contains 20: " + arrayList.contains(20)
        );

        System.out.println(
            "LinkedList contains 20: " + linkedList.contains(20)
        );

        System.out.println(
            "Vector contains 20: " + vector.contains(20)
        );

        System.out.println(
            "Stack contains 20: " + stack.contains(20)
        );
    }
}

/*
Output:

ArrayList: [10, 20, 30]
ArrayList get(1): 20
LinkedList: [5, 10, 20, 30, 40]
LinkedList get(1): 10
Vector: [10, 20, 30]
Vector Capacity: 10
Stack: [10, 20, 30]
Stack Top: 30
Stack Pop: 30
ArrayList contains 20: true
LinkedList contains 20: true
Vector contains 20: true
Stack contains 20: true

Time Complexity:

                    ArrayList   LinkedList   Vector
get(index)             O(1)        O(n)        O(1)
add(end)             Amortized     O(1)      Amortized
remove(end)             O(1)        O(1)        O(1)
contains()              O(n)        O(n)        O(n)

Note:
Stack push(), pop() and peek() are O(1).
Vector and Stack methods are synchronized.
LinkedList insertion/removal at either end is O(1).
*/