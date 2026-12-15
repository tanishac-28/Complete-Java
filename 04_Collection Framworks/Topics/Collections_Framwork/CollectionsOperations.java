package Topics.Collections_Framwork;


// Topic: Collection Interface Operations

// Question:
// Perform add(), remove(), contains(), size(),
// isEmpty() and clear() operations.

import java.util.*;

public class CollectionsOperations {

    public static void main(String[] args) {

        Collection<Integer> numbers = new ArrayList<>();

        // add()
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        System.out.println("Collection: " + numbers);

        // remove()
        numbers.remove(20);
        System.out.println("After remove: " + numbers);

        // contains()
        System.out.println("Contains 30: " + numbers.contains(30));
        System.out.println("Contains 20: " + numbers.contains(20));

        // size()
        System.out.println("Size: " + numbers.size());

        // isEmpty()
        System.out.println("Is Empty: " + numbers.isEmpty());

        // clear()
        numbers.clear();
        System.out.println("After clear: " + numbers);

        // isEmpty() after clear
        System.out.println("Is Empty: " + numbers.isEmpty());
    }
}

/*
Output:

Collection: [10, 20, 30, 40]
After remove: [10, 30, 40]
Contains 30: true
Contains 20: false
Size: 3
Is Empty: false
After clear: []
Is Empty: true
*/