package Topics.EnumMap;

// Topic: EnumMap Constructors and Initialization
// Question: Demonstrate different ways to create and initialize an EnumMap.
// Important Notes:
// 1. EnumMap(Class<K> keyType) creates an empty EnumMap.
// 2. EnumMap(EnumMap<K, ? extends V> m) copies another EnumMap.
// 3. EnumMap(Map<K, ? extends V> m) requires a non-empty Map to identify its enum key type.

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class EnumMapConstructorAndInitialization {

    enum Level {
        LOW, MEDIUM, HIGH
    }

    public static void main(String[] args) {

        // 1. Class constructor
        EnumMap<Level, Integer> map1 = new EnumMap<>(Level.class);

        map1.put(Level.LOW, 10);
        map1.put(Level.HIGH, 90);

        System.out.println("Map 1: " + map1);

        // 2. Copy constructor
        EnumMap<Level, Integer> map2 = new EnumMap<>(map1);

        map2.put(Level.MEDIUM, 50);

        System.out.println("Map 2: " + map2);

        // 3. Map constructor
        Map<Level, Integer> normalMap = new HashMap<>();

        normalMap.put(Level.LOW, 20);
        normalMap.put(Level.HIGH, 80);

        EnumMap<Level, Integer> map3 = new EnumMap<>(normalMap);

        System.out.println("Map 3: " + map3);

        // 4. Check independence
        map2.remove(Level.LOW);

        System.out.println("Original: " + map1);
        System.out.println("Copied: " + map2);
    }
}

/*
Expected Output:
Map 1: {LOW=10, HIGH=90}
Map 2: {LOW=10, MEDIUM=50, HIGH=90}
Map 3: {LOW=20, HIGH=80}
Original: {LOW=10, HIGH=90}
Copied: {MEDIUM=50, HIGH=90}

Time Complexity:
- Copy constructor: O(n)
- Basic insertion: O(1) typically

Space Complexity: O(n)
*/