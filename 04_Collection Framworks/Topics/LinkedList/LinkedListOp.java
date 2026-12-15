package Topics.LinkedList;
// Topic: LinkedList

// Question:
// Demonstrate basic LinkedList operations in Java.

import java.util.LinkedList;

public class LinkedListOp {

    public static void main(String[] args) {

        LinkedList<Integer> numbers = new LinkedList<>();

        // 1. Add elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        System.out.println("Original List: " + numbers);


        // 2. Add at specific index
        numbers.add(2, 25);

        System.out.println("After add(index): " + numbers);


        // 3. Add at first and last
        numbers.addFirst(5);
        numbers.addLast(50);

        System.out.println("After addFirst and addLast: " + numbers);


        // 4. Access elements
        System.out.println("First Element: " + numbers.getFirst());
        System.out.println("Last Element: " + numbers.getLast());
        System.out.println("Element at Index 2: " + numbers.get(2));


        // 5. Update element
        numbers.set(2, 15);

        System.out.println("After Update: " + numbers);


        // 6. Remove elements
        numbers.removeFirst();
        numbers.removeLast();
        numbers.remove(Integer.valueOf(25));

        System.out.println("After Removal: " + numbers);


        // 7. Search
        System.out.println("Contains 30: " + numbers.contains(30));
        System.out.println("Index of 30: " + numbers.indexOf(30));


        // 8. Size
        System.out.println("Size: " + numbers.size());


        // 9. Check empty
        System.out.println("Is Empty: " + numbers.isEmpty());

        
        // 10. Clear
        numbers.clear();

        System.out.println("After Clear: " + numbers);
    }
}

/*
Output:

Original List: [10, 20, 30, 40]
After add(index): [10, 20, 25, 30, 40]
After addFirst and addLast: [5, 10, 20, 25, 30, 40, 50]
First Element: 5
Last Element: 50
Element at Index 2: 20
After Update: [5, 10, 15, 25, 30, 40, 50]
After Removal: [10, 15, 30, 40]
Contains 30: true
Index of 30: 2
Size: 4
Is Empty: false
After Clear: []

Time Complexity:

addFirst(): O(1)
addLast(): O(1)
removeFirst(): O(1)
removeLast(): O(1)
get(index): O(n)
add(index): O(n)
remove(index): O(n)
contains(): O(n)

Space Complexity: O(n)
*/