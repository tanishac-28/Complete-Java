package Topics.TreeMap;

import java.util.TreeMap;

public class TreeMapNavigableMethods {

    // Topic: TreeMap - NavigableMap Methods
    // Question: Demonstrate lower, floor, ceiling and higher methods.
    // Important Notes:
    // 1. lower() returns strictly smaller key.
    // 2. floor() returns smaller or equal key.
    // 3. ceiling() returns greater or equal key.
    // 4. higher() returns strictly greater key.
    // 5. If no matching key exists, these methods return null.

    public static void main(String[] args) {

        // 1. Create TreeMap
        TreeMap<Integer, String> map = new TreeMap<>();

        map.put(10, "Ten");
        map.put(20, "Twenty");
        map.put(30, "Thirty");
        map.put(40, "Forty");
        map.put(50, "Fifty");

        System.out.println("TreeMap: " + map);

        // 2. Navigation Key Methods
        System.out.println("Lower Key of 30: " + map.lowerKey(30));
        System.out.println("Floor Key of 30: " + map.floorKey(30));
        System.out.println("Ceiling Key of 30: " + map.ceilingKey(30));
        System.out.println("Higher Key of 30: " + map.higherKey(30));

        // 3. Navigation Entry Methods
        System.out.println("Lower Entry: " + map.lowerEntry(30));
        System.out.println("Floor Entry: " + map.floorEntry(30));
        System.out.println("Ceiling Entry: " + map.ceilingEntry(30));
        System.out.println("Higher Entry: " + map.higherEntry(30));

        // 4. Boundary Cases
        System.out.println("Lower Key of 10: " + map.lowerKey(10));
        System.out.println("Higher Key of 50: " + map.higherKey(50));
    }
}

/*
Expected Output:

TreeMap: {10=Ten, 20=Twenty, 30=Thirty, 40=Forty, 50=Fifty}
Lower Key of 30: 20
Floor Key of 30: 30
Ceiling Key of 30: 30
Higher Key of 30: 40
Lower Entry: 20=Twenty
Floor Entry: 30=Thirty
Ceiling Entry: 30=Thirty
Higher Entry: 40=Forty
Lower Key of 10: null
Higher Key of 50: null

Time Complexity:
lowerKey()   - O(log n)
floorKey()   - O(log n)
ceilingKey() - O(log n)
higherKey()  - O(log n)

Space Complexity: O(n)
*/