package Topics.HashSet;

import java.util.HashSet;
import java.util.Set;

/*
Topic: HashSet - Internal Working

Question:
Demonstrate how HashSet uses hashCode() and equals()
to identify duplicate elements.

Important Notes:
1. hashCode() helps identify the bucket.
2. equals() checks whether objects are equal.
3. Equal objects must have the same hash code.
4. Different objects can have the same hash code.
*/

public class HashSetInternalWorking {

    public static void main(String[] args) {

        // 1. Creating HashSet
        Set<String> names = new HashSet<>();

        // 2. Adding first element
        names.add("Java");

        // 3. Adding another element
        names.add("Python");

        // 4. Adding duplicate element
        names.add("Java");

        // 5. Displaying HashSet
        System.out.println("HashSet: " + names);

        // 6. Checking hash code
        System.out.println("HashCode of Java: " + "Java".hashCode());

        // 7. Checking hash code of duplicate value
        System.out.println("HashCode of Java: " + new String("Java").hashCode());

        // 8. Checking equality
        System.out.println("Are equal: " + "Java".equals(new String("Java")));

        // 9. Checking final size
        System.out.println("Size: " + names.size());
    }
}

/*
Possible Output:

HashSet: [Java, Python]
HashCode of Java: 2301506
HashCode of Java: 2301506
Are equal: true
Size: 2

Note:
HashSet first uses hashCode() to locate a bucket.
Then equals() helps identify duplicate objects.

Time Complexity:
add() - O(1) average
size() - O(1)

Space Complexity: O(n)
*/