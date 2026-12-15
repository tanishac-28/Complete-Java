package Topics.LinkedHashSet;


import java.util.LinkedHashSet;
import java.util.Set;

/*
Topic: LinkedHashSet - Duplicate Handling

Question:
Create a LinkedHashSet and demonstrate how it handles
duplicate elements using the add() method.

Important Notes:
1. LinkedHashSet does not allow duplicates.
2. add() returns true for a new element.
3. add() returns false for a duplicate element.
4. Insertion order remains unchanged.
*/

public class LinkedHashSetDuplicateHandling {

    public static void main(String[] args) {

        // 1. Creating LinkedHashSet
        Set<String> names = new LinkedHashSet<>();

        // 2. Adding first element
        System.out.println("Add Java: " + names.add("Java"));

        // 3. Adding second element
        System.out.println("Add Python: " + names.add("Python"));

        // 4. Adding duplicate element
        System.out.println("Add Java: " + names.add("Java"));

        // 5. Adding another element
        System.out.println("Add C++: " + names.add("C++"));

        // 6. Adding duplicate element again
        System.out.println("Add Python: " + names.add("Python"));

        // 7. Displaying LinkedHashSet
        System.out.println("LinkedHashSet: " + names);

        // 8. Checking size
        System.out.println("Size: " + names.size());
    }
}

/*
Output:

Add Java: true
Add Python: true
Add Java: false
Add C++: true
Add Python: false
LinkedHashSet: [Java, Python, C++]
Size: 3

Time Complexity:
add()  - O(1) average
size() - O(1)

Space Complexity: O(n)
*/