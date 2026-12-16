package Topics.TreeMap;

import java.util.TreeMap;
import java.util.Map;

public class TreeMapRangeViewMethods {

    // Topic: TreeMap - Range View Methods
    // Question: Demonstrate subMap(), headMap() and tailMap().
    // Important Notes:
    // 1. subMap() returns a range between two keys.
    // 2. headMap() returns keys smaller than the given key.
    // 3. tailMap() returns keys greater than or equal to the given key.
    // 4. Default subMap includes start and excludes end.
    // 5. Range views are backed by the original TreeMap.
    // 6. Adding an out-of-range key through a view throws IllegalArgumentException.

    public static void main(String[] args) {

        // 1. Create TreeMap
        TreeMap<Integer, String> map = new TreeMap<>();

        map.put(10, "Ten");
        map.put(20, "Twenty");
        map.put(30, "Thirty");
        map.put(40, "Forty");
        map.put(50, "Fifty");

        System.out.println("Original Map: " + map);

        // 2. SubMap Default
        System.out.println("SubMap: " + map.subMap(20, 40));

        // 3. SubMap Inclusive
        System.out.println(
                "SubMap Inclusive: " + map.subMap(20, true, 40, true)
        );

        // 4. HeadMap
        System.out.println("HeadMap: " + map.headMap(30));

        // 5. HeadMap Inclusive
        System.out.println("HeadMap Inclusive: " + map.headMap(30, true));

        // 6. TailMap
        System.out.println("TailMap: " + map.tailMap(30));

        // 7. TailMap Exclusive
        System.out.println("TailMap Exclusive: " + map.tailMap(30, false));

        // 8. Backed View
        Map<Integer, String> range = map.subMap(20, 40);
        range.put(25, "Twenty Five");

        System.out.println("After View Update: " + map);

        // 9. Original Map Update
        map.put(35, "Thirty Five");

        System.out.println("Updated Range View: " + range);
    }
}

/*
Expected Output:

Original Map: {10=Ten, 20=Twenty, 30=Thirty, 40=Forty, 50=Fifty}
SubMap: {20=Twenty, 30=Thirty}
SubMap Inclusive: {20=Twenty, 30=Thirty, 40=Forty}
HeadMap: {10=Ten, 20=Twenty}
HeadMap Inclusive: {10=Ten, 20=Twenty, 30=Thirty}
TailMap: {30=Thirty, 40=Forty, 50=Fifty}
TailMap Exclusive: {40=Forty, 50=Fifty}
After View Update: {10=Ten, 20=Twenty, 25=Twenty Five, 30=Thirty, 40=Forty, 50=Fifty}
Updated Range View: {20=Twenty, 25=Twenty Five, 30=Thirty, 35=Thirty Five}

Time Complexity:
subMap()  - O(log n) to create the view
headMap() - O(log n) to create the view
tailMap() - O(log n) to create the view
put()     - O(log n)

Space Complexity:
Range view creation - O(1) auxiliary space
TreeMap storage     - O(n)
*/