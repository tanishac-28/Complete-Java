package Topics.NavigableMap;

// Topic: NavigableMap - Key Navigation Methods
// Question: Demonstrate lowerKey(), floorKey(), ceilingKey() and higherKey().
// Important Notes:
// 1. lowerKey() returns strictly smaller key.
// 2. floorKey() returns smaller or equal key.
// 3. ceilingKey() returns greater or equal key.
// 4. higherKey() returns strictly greater key.

import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapKeyNavigationMethods {

    public static void main(String[] args) {

        // 1. Create map
        NavigableMap<Integer, String> map = new TreeMap<>();

        // 2. Insert elements
        map.put(10, "A");
        map.put(20, "B");
        map.put(30, "C");
        map.put(40, "D");
        map.put(50, "E");

        // 3. Navigation methods
        System.out.println("lowerKey(30): " + map.lowerKey(30));
        System.out.println("floorKey(30): " + map.floorKey(30));
        System.out.println("ceilingKey(25): " + map.ceilingKey(25));
        System.out.println("higherKey(30): " + map.higherKey(30));

        // 4. Boundary cases
        System.out.println("lowerKey(10): " + map.lowerKey(10));
        System.out.println("higherKey(50): " + map.higherKey(50));
    }
}

/*
Expected Output:
lowerKey(30): 20
floorKey(30): 30
ceilingKey(25): 30
higherKey(30): 40
lowerKey(10): null
higherKey(50): null

Time Complexity:
Each navigation operation: O(log n)

Space Complexity: O(n)
*/