package Topics.EnumMap;

// Topic: EnumMap Basic Operations
// Question: Create an EnumMap and perform put, get, remove, containsKey and containsValue operations.
// Important Notes:
// 1. EnumMap keys must be enum constants.
// 2. Values can be duplicate.
// 3. Duplicate keys replace their previous values.

import java.util.EnumMap;

public class EnumMapBasicOperations {

    enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY
    }

    public static void main(String[] args) {

        // 1. Create EnumMap
        EnumMap<Day, String> map = new EnumMap<>(Day.class);

        // 2. Insert values
        map.put(Day.MONDAY, "Java");
        map.put(Day.TUESDAY, "DSA");
        map.put(Day.WEDNESDAY, "SQL");

        // 3. Display map
        System.out.println(map);

        // 4. Access value
        System.out.println(map.get(Day.MONDAY));

        // 5. Check key
        System.out.println(map.containsKey(Day.TUESDAY));

        // 6. Check value
        System.out.println(map.containsValue("DSA"));

        // 7. Remove entry
        map.remove(Day.WEDNESDAY);

        // 8. Final map
        System.out.println(map);
    }
}

/*
Expected Output:
{MONDAY=Java, TUESDAY=DSA, WEDNESDAY=SQL}
Java
true
true
{MONDAY=Java, TUESDAY=DSA}

Time Complexity:
- put(), get(), remove(), containsKey(): O(1) typically
- containsValue(): O(n)

Space Complexity: O(n)
*/