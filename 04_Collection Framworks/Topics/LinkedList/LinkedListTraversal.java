package Topics.LinkedList;

// Topic: LinkedList

// Question:
// Demonstrate different ways to traverse a LinkedList.

import java.util.LinkedList;
import java.util.Iterator;
import java.util.ListIterator;

public class LinkedListTraversal {

    public static void main(String[] args) {

        LinkedList<Integer> numbers = new LinkedList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        // 1. Normal for loop
        System.out.println("Normal For Loop:");

        for (int i = 0; i < numbers.size(); i++) {
            System.out.println(numbers.get(i));
        }


        // 2. Enhanced for loop
        System.out.println("Enhanced For Loop:");

        for (int number : numbers) {
            System.out.println(number);
        }


        // 3. Iterator
        System.out.println("Iterator:");

        Iterator<Integer> iterator = numbers.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }


        // 4. ListIterator - Forward
        System.out.println("ListIterator Forward:");

        ListIterator<Integer> listIterator = numbers.listIterator();

        while (listIterator.hasNext()) {
            System.out.println(listIterator.next());
        }


        // 5. ListIterator - Backward
        System.out.println("ListIterator Backward:");

        while (listIterator.hasPrevious()) {
            System.out.println(listIterator.previous());
        }

        
        // 6. forEach()
        System.out.println("forEach:");

        numbers.forEach(number -> System.out.println(number));
    }
}

/*
Output:

Normal For Loop:
10
20
30
40

Enhanced For Loop:
10
20
30
40

Iterator:
10
20
30
40

ListIterator Forward:
10
20
30
40

ListIterator Backward:
40
30
20
10

forEach:
10
20
30
40

Time Complexity:

Normal for loop using get(index): O(n²)
Enhanced for loop: O(n)
Iterator: O(n)
ListIterator: O(n)
forEach: O(n)

Space Complexity:
O(1) auxiliary space (excluding iterator objects).
*/