package Topics.TreeSet;


import java.util.TreeSet;
import java.util.NavigableSet;

/*
Topic: TreeSet - Range Operations

Question:
Create a TreeSet and perform range operations using
subSet(), headSet(), tailSet(), descendingSet() and
descendingIterator().

Important Notes:
1. subSet() returns elements within a specified range.
2. headSet() returns elements smaller than a given element.
3. tailSet() returns elements greater than or equal to a given element.
4. Range views are backed by the original TreeSet.
*/

public class TreeSetRangeOp {

    public static void main(String[] args) {

        // 1. Creating TreeSet
        TreeSet<Integer> nums = new TreeSet<>();

        // 2. Adding elements
        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(40);
        nums.add(50);
        nums.add(60);


        // 3. Displaying original TreeSet
        System.out.println("Original: " + nums);


        // 4. Finding elements within a range (20 inclusive, 50 exclusive)
        NavigableSet<Integer> sub = nums.subSet(20, true, 50, false);
        System.out.println("SubSet: " + sub);


        // 5. Finding elements smaller than 40
        NavigableSet<Integer> head = nums.headSet(40, false);
        System.out.println("HeadSet: " + head);


        // 6. Finding elements greater than or equal to 30
        NavigableSet<Integer> tail = nums.tailSet(30, true);
        System.out.println("TailSet: " + tail);


        // 7. Displaying elements in descending order
        System.out.println("Descending Set: " + nums.descendingSet());


        // 8. Iterating in descending order
        System.out.print("Descending Iterator: ");

        var itr = nums.descendingIterator();

        while (itr.hasNext()) {
            System.out.print(itr.next() + " ");
        }

        System.out.println();


        // 9. Removing element through range view
        sub.remove(30);

        
        // 10. Displaying original Set after range-view removal
        System.out.println("After SubSet Removal: " + nums);
    }
}

/*
Output:

Original: [10, 20, 30, 40, 50, 60]
SubSet: [20, 30, 40]
HeadSet: [10, 20, 30]
TailSet: [30, 40, 50, 60]
Descending Set: [60, 50, 40, 30, 20, 10]
Descending Iterator: 60 50 40 30 20 10
After SubSet Removal: [10, 20, 40, 50, 60]

Time Complexity:
subSet()             - O(log n)
headSet()            - O(log n)
tailSet()            - O(log n)
descendingSet()      - O(1)
descendingIterator() - O(1) to create iterator
remove()             - O(log n)

Space Complexity: O(n)
*/