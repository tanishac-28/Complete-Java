package Topics.SortedMap;

// Topic: SortedMap Range View Methods
// Question: Demonstrate headMap(), tailMap() and subMap() methods.
// Important Notes:
// 1. headMap(toKey) excludes toKey.
// 2. tailMap(fromKey) includes fromKey.
// 3. subMap(fromKey, toKey) includes fromKey and excludes toKey.
// 4. These methods return backed views.

import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapRangeViewMethods {

    public static void main(String[] args) {

        // 1. Create map
        SortedMap<Integer, String> map = new TreeMap<>();

        map.put(10, "Java");
        map.put(20, "Python");
        map.put(30, "SQL");
        map.put(40, "HTML");
        map.put(50, "CSS");

        System.out.println("Original: " + map);

        // 2. Head map
        System.out.println("Head Map: " + map.headMap(30));

        // 3. Tail map
        System.out.println("Tail Map: " + map.tailMap(30));

        // 4. Sub map
        System.out.println("Sub Map: " + map.subMap(20, 50));

        // 5. Modify range view
        SortedMap<Integer, String> view = map.headMap(30);

        view.put(15, "Spring");

        System.out.println("After View Update: " + map);

        // 6. Remove through view
        view.remove(10);

        System.out.println("After View Removal: " + map);
    }
}

/*
Expected Output:
Original: {10=Java, 20=Python, 30=SQL, 40=HTML, 50=CSS}
Head Map: {10=Java, 20=Python}
Tail Map: {30=SQL, 40=HTML, 50=CSS}
Sub Map: {20=Python, 30=SQL, 40=HTML}
After View Update: {10=Java, 15=Spring, 20=Python, 30=SQL, 40=HTML, 50=CSS}
After View Removal: {15=Spring, 20=Python, 30=SQL, 40=HTML, 50=CSS}

Time Complexity:
Range view creation: O(log n) typical TreeMap implementation
View traversal: O(k) for k returned entries

Space Complexity: O(1) auxiliary space for view creation
*/