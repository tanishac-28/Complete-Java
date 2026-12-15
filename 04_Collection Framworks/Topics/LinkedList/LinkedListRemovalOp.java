package Topics.LinkedList;

// Topic: LinkedList

// Question:
// Demonstrate different removal operations in LinkedList
// when duplicate elements are present.

import java.util.LinkedList;

public class LinkedListRemovalOp {

    public static void main(String[] args) {

        LinkedList<Integer> numbers = new LinkedList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(20);
        numbers.add(40);
        numbers.add(20);

        System.out.println("Original List: " + numbers);

        // 1. Remove first element
        numbers.remove();

        System.out.println("After remove(): " + numbers);


        // 2. Remove first occurrence of 20
        numbers.removeFirstOccurrence(20);


        System.out.println("After removeFirstOccurrence(20): " + numbers);


        // 3. Remove last occurrence of 20
        numbers.removeLastOccurrence(20);

        System.out.println("After removeLastOccurrence(20): " + numbers);


        // 4. Remove element by index
        numbers.remove(1);

        System.out.println("After remove(1): " + numbers);

        
        // 5. Remove element by value
        numbers.remove(Integer.valueOf(40));

        System.out.println("After remove(40): " + numbers);
    }
}

/*
Output:

Original List: [10, 20, 30, 20, 40, 20]
After remove(): [20, 30, 20, 40, 20]
After removeFirstOccurrence(20): [30, 20, 40, 20]
After removeLastOccurrence(20): [30, 20, 40]
After remove(1): [30, 40]
After remove(40): [30]

Important:

remove()                  -> Removes first element.
removeFirstOccurrence(x)  -> Removes first matching element.
removeLastOccurrence(x)   -> Removes last matching element.
remove(index)             -> Removes element at given index.
remove(Object)            -> Removes first matching value.

Time Complexity:
removeFirstOccurrence(): O(n)
removeLastOccurrence(): O(n)
removeFirst(): O(1)
removeLast(): O(1)
remove(index): O(n)

Space Complexity: O(n)
*/