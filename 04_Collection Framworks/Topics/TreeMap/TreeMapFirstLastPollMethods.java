package Topics.TreeMap;

import java.util.TreeMap;

public class TreeMapFirstLastPollMethods {

    // Topic: TreeMap - First, Last and Poll Methods
    // Question: Demonstrate firstKey, lastKey, firstEntry, lastEntry,
    // pollFirstEntry and pollLastEntry methods.
    // Important Notes:
    // 1. firstKey() returns the smallest key.
    // 2. lastKey() returns the largest key.
    // 3. firstEntry() and lastEntry() do not remove entries.
    // 4. pollFirstEntry() and pollLastEntry() remove entries.
    // 5. Key methods throw NoSuchElementException on an empty map.
    // 6. Entry and poll methods return null on an empty map.

    public static void main(String[] args) {

        // 1. Create TreeMap
        TreeMap<Integer, String> map = new TreeMap<>();

        map.put(10, "Java");
        map.put(20, "Python");
        map.put(30, "C++");
        map.put(40, "JavaScript");

        System.out.println("Original Map: " + map);

        // 2. First and Last Keys
        System.out.println("First Key: " + map.firstKey());
        System.out.println("Last Key: " + map.lastKey());

        // 3. First and Last Entries
        System.out.println("First Entry: " + map.firstEntry());
        System.out.println("Last Entry: " + map.lastEntry());

        // 4. Remove First Entry
        System.out.println("Removed First: " + map.pollFirstEntry());
        System.out.println("After pollFirstEntry: " + map);

        // 5. Remove Last Entry
        System.out.println("Removed Last: " + map.pollLastEntry());
        System.out.println("After pollLastEntry: " + map);

        // 6. Empty Map Behaviour
        map.clear();

        System.out.println("Empty First Entry: " + map.firstEntry());
        System.out.println("Empty Poll First: " + map.pollFirstEntry());
    }
}

/*
Expected Output:

Original Map: {10=Java, 20=Python, 30=C++, 40=JavaScript}
First Key: 10
Last Key: 40
First Entry: 10=Java
Last Entry: 40=JavaScript
Removed First: 10=Java
After pollFirstEntry: {20=Python, 30=C++, 40=JavaScript}
Removed Last: 40=JavaScript
After pollLastEntry: {20=Python, 30=C++}
Empty First Entry: null
Empty Poll First: null

Time Complexity:
firstKey()       - O(log n)
lastKey()        - O(log n)
firstEntry()     - O(log n)
lastEntry()      - O(log n)
pollFirstEntry() - O(log n)
pollLastEntry()  - O(log n)

Space Complexity: O(n)
*/