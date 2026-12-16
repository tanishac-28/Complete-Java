package Topics.LinkedHashMap;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapSequencedMapMethods {

    // Topic: LinkedHashMap - SequencedMap Methods

    // Question:
    // Demonstrate Java 21+ SequencedMap methods
    // available through LinkedHashMap.

    // Important Notes:
    // 1. LinkedHashMap implements SequencedMap.
    // 2. putFirst() inserts at the beginning.
    // 3. putLast() inserts at the end.
    // 4. reversed() returns a reverse-ordered view.

    public static void main(String[] args) {

        // 1. Create Map
        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        map.put(2, "Python");
        map.put(3, "C++");
        map.put(4, "SQL");

        System.out.println("Original Map: " + map);

        // 2. Insert At Beginning
        map.putFirst(1, "Java");

        System.out.println("After putFirst(): " + map);

        // 3. Insert At End
        map.putLast(5, "JavaScript");

        System.out.println("After putLast(): " + map);

        // 4. Get First Entry
        System.out.println("First Entry: " + map.firstEntry());

        // 5. Get Last Entry
        System.out.println("Last Entry: " + map.lastEntry());

        // 6. Reverse View
        System.out.println("Reversed Map: " + map.reversed());

        // 7. Remove First Entry
        Map.Entry<Integer, String> first = map.pollFirstEntry();

        System.out.println("Removed First: " + first);
        System.out.println("After pollFirstEntry(): " + map);

        // 8. Remove Last Entry
        Map.Entry<Integer, String> last = map.pollLastEntry();

        System.out.println("Removed Last: " + last);
        System.out.println("After pollLastEntry(): " + map);
    }
}

/*
Expected Output:

Original Map: {2=Python, 3=C++, 4=SQL}
After putFirst(): {1=Java, 2=Python, 3=C++, 4=SQL}
After putLast(): {1=Java, 2=Python, 3=C++, 4=SQL, 5=JavaScript}
First Entry: 1=Java
Last Entry: 5=JavaScript
Reversed Map: {5=JavaScript, 4=SQL, 3=C++, 2=Python, 1=Java}
Removed First: 1=Java
After pollFirstEntry(): {2=Python, 3=C++, 4=SQL, 5=JavaScript}
Removed Last: 5=JavaScript
After pollLastEntry(): {2=Python, 3=C++, 4=SQL}

Time Complexity:
putFirst()       - O(1) average
putLast()        - O(1) average
firstEntry()     - O(1)
lastEntry()      - O(1)
pollFirstEntry() - O(1) average
pollLastEntry()  - O(1) average
reversed()       - O(1) view creation

Space Complexity: O(n)
*/