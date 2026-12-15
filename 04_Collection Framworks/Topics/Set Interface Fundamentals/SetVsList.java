import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.LinkedHashSet;

/*
Topic: Set Interface Fundamentals

Question:
Create a List and a Set and demonstrate the difference
between them by adding duplicate elements.

Important Notes:
1. List allows duplicate elements.
2. Set does not allow duplicate elements.
3. LinkedHashSet maintains insertion order.
*/

public class SetVsList {

    public static void main(String[] args) {

        // 1. Creating a List
        List<Integer> list = new ArrayList<>();

        
        // 2. Adding elements to List
        list.add(10);
        list.add(20);
        list.add(10);
        list.add(30);

        
        // 3. Displaying List
        System.out.println("List: " + list);


        // 4. Creating a Set
        Set<Integer> set = new LinkedHashSet<>();


        // 5. Adding elements to Set
        set.add(10);
        set.add(20);
        set.add(10);
        set.add(30);


        // 6. Displaying Set
        System.out.println("Set: " + set);


        // 7. Checking List size
        System.out.println("List Size: " + list.size());


        // 8. Checking Set size
        System.out.println("Set Size: " + set.size());
    }
}

/*
Output:

List: [10, 20, 10, 30]
Set: [10, 20, 30]
List Size: 4
Set Size: 3

Time Complexity:
List add()       - O(1) amortized
Set add()        - O(1) average
List size()      - O(1)
Set size()       - O(1)

Space Complexity:
List - O(n)
Set  - O(n)
*/