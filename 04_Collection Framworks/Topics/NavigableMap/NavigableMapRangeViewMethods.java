package Topics.NavigableMap;

// Topic: NavigableMap - Range View Methods
// Question: Demonstrate headMap(), tailMap() and subMap()
// with inclusive and exclusive boundaries.
// Important Notes:
// 1. headMap(to, inclusive) controls upper boundary.
// 2. tailMap(from, inclusive) controls lower boundary.
// 3. subMap() controls both boundaries.
// 4. Returned maps are backed views.

import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapRangeViewMethods {

    public static void main(String[] args) {

        // 1. Create map
        NavigableMap<Integer, String> map = new TreeMap<>();

        // 2. Insert elements
        map.put(10, "A");
        map.put(20, "B");
        map.put(30, "C");
        map.put(40, "D");
        map.put(50, "E");

        // 3. Head map
        System.out.println("Head exclusive: " + map.headMap(30, false));
        System.out.println("Head inclusive: " + map.headMap(30, true));

        // 4. Tail map
        System.out.println("Tail exclusive: " + map.tailMap(30, false));
        System.out.println("Tail inclusive: " + map.tailMap(30, true));

        // 5. Sub map
        System.out.println("Sub exclusive: " + map.subMap(20, false, 40, false));
        System.out.println("Sub inclusive: " + map.subMap(20, true, 40, true));

        // 6. Modify backed view
        NavigableMap<Integer, String> view = map.subMap(20, true, 40, true);
        view.remove(30);

        // 7. Check original
        System.out.println("Original map: " + map);
    }
}

/*
Expected Output:
Head exclusive: {10=A, 20=B}
Head inclusive: {10=A, 20=B, 30=C}
Tail exclusive: {40=D, 50=E}
Tail inclusive: {30=C, 40=D, 50=E}
Sub exclusive: {30=C}
Sub inclusive: {20=B, 30=C, 40=D}
Original map: {10=A, 20=B, 40=D, 50=E}

Time Complexity:
Creating range views: O(log n)
Removing an entry: O(log n)

Space Complexity: O(n)
*/