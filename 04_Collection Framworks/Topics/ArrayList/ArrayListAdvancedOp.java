package Topics.ArrayList;


// Topic: ArrayList Advanced Operations

// Question:
// Demonstrate advanced ArrayList operations including
// subList, iteration, Comparator sorting and utility methods.

import java.util.*;

public class ArrayListAdvancedOp {

    public static void main(String[] args) {

        ArrayList<Integer> numbers =
                new ArrayList<>(Arrays.asList(40, 10, 30, 20, 10, 50));

        System.out.println("Original List: " + numbers);

        // 1. Normal for loop
        System.out.println("\nNormal For Loop:");

        for (int i = 0; i < numbers.size(); i++) {
            System.out.println(numbers.get(i));
        }


        // 2. Enhanced for loop
        System.out.println("\nEnhanced For Loop:");

        for (int value : numbers) {
            System.out.println(value);
        }


        // 3. Iterator
        System.out.println("\nIterator:");

        Iterator<Integer> itr = numbers.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }


        // 4. ListIterator
        System.out.println("\nListIterator:");

        ListIterator<Integer> listItr = numbers.listIterator();

        while (listItr.hasNext()) {
            System.out.println(listItr.next());
        }


        // 5. forEach()
        System.out.println("\nforEach():");

        numbers.forEach(value -> System.out.println(value));


        // 6. subList()
        List<Integer> sub = numbers.subList(1, 4);


        System.out.println("\nSubList: " + sub);


        // 7. Comparator - Ascending order
        numbers.sort(Comparator.naturalOrder());

        System.out.println("Ascending: " + numbers);


        // 8. Comparator - Descending order
        numbers.sort(Comparator.reverseOrder());

        System.out.println("Descending: " + numbers);


        // 9. Typed toArray()
        Integer[] array = numbers.toArray(new Integer[0]);

        System.out.println("Typed Array: " + Arrays.toString(array));


        // 10. Collections.frequency()
        System.out.println("Frequency of 10: "
                + Collections.frequency(numbers, 10));

                
        // 11. Minimum and Maximum
        System.out.println("Minimum: " + Collections.min(numbers));
        System.out.println("Maximum: " + Collections.max(numbers));
    }
}

/*
Output:

Original List: [40, 10, 30, 20, 10, 50]

Normal For Loop:
40
10
30
20
10
50

Enhanced For Loop:
40
10
30
20
10
50

Iterator:
40
10
30
20
10
50

ListIterator:
40
10
30
20
10
50

forEach():
40
10
30
20
10
50

SubList: [10, 30, 20]
Ascending: [10, 10, 20, 30, 40, 50]
Descending: [50, 40, 30, 20, 10, 10]
Typed Array: [50, 40, 30, 20, 10, 10]
Frequency of 10: 2
Minimum: 10
Maximum: 50
*/