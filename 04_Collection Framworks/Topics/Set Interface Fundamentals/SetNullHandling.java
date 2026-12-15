import java.util.Set;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

/*
Topic: Set Interface Fundamentals

Question:
Demonstrate how different Set implementations handle
null elements using HashSet, LinkedHashSet and TreeSet.

Important Notes:
1. HashSet allows one null element.
2. LinkedHashSet allows one null element.
3. TreeSet with natural ordering does not allow null.
*/

public class SetNullHandling {

    public static void main(String[] args) {

        // 1. Creating HashSet
        Set<Integer> hashSet = new HashSet<>();

        
        // 2. Adding null to HashSet
        hashSet.add(null);
        hashSet.add(10);
        hashSet.add(null);

        System.out.println("HashSet: " + hashSet);


        // 3. Creating LinkedHashSet
        Set<Integer> linkedSet = new LinkedHashSet<>();


        // 4. Adding null to LinkedHashSet
        linkedSet.add(null);
        linkedSet.add(20);
        linkedSet.add(null);

        System.out.println("LinkedHashSet: " + linkedSet);


        // 5. Creating TreeSet
        Set<Integer> treeSet = new TreeSet<>();


        // 6. Adding null to TreeSet
        try {
            treeSet.add(null);
        } catch (NullPointerException e) {
            System.out.println("TreeSet: Null not allowed");
        }


        // 7. Adding normal elements to TreeSet
        treeSet.add(30);
        treeSet.add(10);
        treeSet.add(20);

        System.out.println("TreeSet: " + treeSet);
    }
}

/*
Output:

HashSet: [null, 10]
LinkedHashSet: [null, 20]
TreeSet: Null not allowed
TreeSet: [10, 20, 30]

Time Complexity:
HashSet add()       - O(1) average
LinkedHashSet add() - O(1) average
TreeSet add()       - O(log n)

Space Complexity: O(n)
*/