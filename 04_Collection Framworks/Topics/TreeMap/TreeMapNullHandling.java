package Topics.TreeMap;

import java.util.TreeMap;
import java.util.Comparator;

public class TreeMapNullHandling {

    // Topic: TreeMap - Null Key and Null Values
    // Question: Demonstrate null key and null value handling.
    // Important Notes:
    // 1. Natural ordering TreeMap does not allow null keys.
    // 2. Null values are allowed.
    // 3. Comparator.nullsFirst() can support null keys.

    public static void main(String[] args) {

        // 1. Create TreeMap
        TreeMap<Integer, String> map = new TreeMap<>();

        // 2. Insert Null Value
        map.put(10, "Java");
        map.put(20, null);
        map.put(30, "Python");

        System.out.println("TreeMap: " + map);

        // 3. Access Null Value
        System.out.println("Value at 20: " + map.get(20));

        // 4. Check Null Value
        System.out.println("Contains key 20: " + map.containsKey(20));

        // 5. Insert Null Key
        try {
            map.put(null, "C++");
        } catch (NullPointerException e) {
            System.out.println("Null key not allowed in natural ordering.");
        }

        // 6. Custom Comparator
        TreeMap<Integer, String> customMap =
                new TreeMap<>(Comparator.nullsFirst(Comparator.naturalOrder()));

        // 7. Insert Null Key
        customMap.put(null, "Unknown");
        customMap.put(10, "Java");
        customMap.put(20, null);

        System.out.println("Custom TreeMap: " + customMap);
    }
}

/*
Expected Output:

TreeMap: {10=Java, 20=null, 30=Python}
Value at 20: null
Contains key 20: true
Null key not allowed in natural ordering.
Custom TreeMap: {null=Unknown, 10=Java, 20=null}

Time Complexity:
put()        - O(log n)
get()        - O(log n)
containsKey()- O(log n)

Space Complexity: O(n)
*/