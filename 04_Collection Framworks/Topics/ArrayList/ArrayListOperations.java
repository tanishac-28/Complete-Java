package Topics.ArrayList;

// Topic: ArrayList Important Operations

// Question:
// Create an ArrayList and demonstrate its important
// methods and operations.

import java.util.*;

public class ArrayListOperations {

    public static void main(String[] args) {

        // 1. Creation and Initialization
        ArrayList<Integer> numbers =
                new ArrayList<>(Arrays.asList(10, 20, 30, 20, 40));

        System.out.println("Original List: " + numbers);


        // 2. add()
        numbers.add(50);
        System.out.println("After add(): " + numbers);


        // 3. add(index, element)
        numbers.add(1, 15);
        System.out.println("After indexed add(): " + numbers);


        // 4. get()
        System.out.println("Element at index 2: " + numbers.get(2));


        // 5. set()
        numbers.set(2, 25);
        System.out.println("After set(): " + numbers);


        // 6. remove(index)
        numbers.remove(0);
        System.out.println("After remove(index): " + numbers);


        // 7. remove(object)
        numbers.remove(Integer.valueOf(20));
        System.out.println("After remove(object): " + numbers);


        // 8. contains()
        System.out.println("Contains 30: " + numbers.contains(30));


        // 9. indexOf() and lastIndexOf()
        System.out.println("Index of 20: " + numbers.indexOf(20));
        System.out.println("Last index of 20: " + numbers.lastIndexOf(20));


        // 10. size() and isEmpty()
        System.out.println("Size: " + numbers.size());
        System.out.println("Is Empty: " + numbers.isEmpty());


        // 11. addAll()
        ArrayList<Integer> extra = new ArrayList<>(
                Arrays.asList(60, 70));

        numbers.addAll(extra);
        System.out.println("After addAll(): " + numbers);


        // 12. removeAll()
        numbers.removeAll(Arrays.asList(30, 40));
        System.out.println("After removeAll(): " + numbers);


        // 13. retainAll()
        numbers.retainAll(Arrays.asList(15, 25, 50, 70));
        System.out.println("After retainAll(): " + numbers);


        // 14. replaceAll()
        numbers.replaceAll(n -> n * 2);
        System.out.println("After replaceAll(): " + numbers);


        // 15. removeIf()
        numbers.removeIf(n -> n > 90);
        System.out.println("After removeIf(): " + numbers);


        // 16. sort()
        Collections.sort(numbers);
        System.out.println("After sort(): " + numbers);


        // 17. reverse()
        Collections.reverse(numbers);
        System.out.println("After reverse(): " + numbers);


        // 18. toArray()
        Object[] array = numbers.toArray();
        System.out.println("Array: " + Arrays.toString(array));

        
        // 19. clear()
        numbers.clear();
        System.out.println("After clear(): " + numbers);
        System.out.println("Is Empty: " + numbers.isEmpty());
    }
}

/*
Output:

Original List: [10, 20, 30, 20, 40]
After add(): [10, 20, 30, 20, 40, 50]
After indexed add(): [10, 15, 20, 30, 20, 40, 50]
Element at index 2: 20
After set(): [10, 15, 25, 30, 20, 40, 50]
After remove(index): [15, 25, 30, 20, 40, 50]
After remove(object): [15, 25, 30, 40, 50]
Contains 30: true
Index of 20: -1
Last index of 20: -1
Size: 5
Is Empty: false
After addAll(): [15, 25, 30, 40, 50, 60, 70]
After removeAll(): [15, 25, 50, 60, 70]
After retainAll(): [15, 25, 50, 70]
After replaceAll(): [30, 50, 100, 140]
After removeIf(): [30, 50]
After sort(): [30, 50]
After reverse(): [50, 30]
Array: [50, 30]
After clear(): []
Is Empty: true
*/