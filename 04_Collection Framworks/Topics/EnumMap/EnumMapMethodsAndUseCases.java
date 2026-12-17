package Topics.EnumMap;

// Topic: EnumMap Compute, Merge and Replace Methods
// Question: Use EnumMap to maintain daily task counts and demonstrate compute, merge and replace.
// Important Notes:
// 1. computeIfAbsent() inserts a value when the key is absent.
// 2. computeIfPresent() updates an existing non-null mapping.
// 3. merge() combines an existing value with a new value.
// 4. replace() updates an existing mapping.

import java.util.EnumMap;

public class EnumMapMethodsAndUseCases {

    enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY
    }

    public static void main(String[] args) {

        // 1. Create map
        EnumMap<Day, Integer> tasks = new EnumMap<>(Day.class);

        tasks.put(Day.MONDAY, 3);
        tasks.put(Day.TUESDAY, 5);

        System.out.println("Initial: " + tasks);

        // 2. Compute if absent
        tasks.computeIfAbsent(Day.WEDNESDAY, key -> 4);

        // 3. Compute if present
        tasks.computeIfPresent(Day.MONDAY, (key, value) -> value + 2);

        // 4. Merge values
        tasks.merge(Day.TUESDAY, 3, Integer::sum);

        // 5. Replace value
        tasks.replace(Day.WEDNESDAY, 10);

        // 6. Compute value
        tasks.compute(Day.THURSDAY, (key, value) -> 6);

        // 7. Display final result
        System.out.println("Updated: " + tasks);

        // 8. Display total tasks
        int total = 0;

        for (Integer count : tasks.values()) {
            total += count;
        }

        System.out.println("Total Tasks: " + total);
    }
}

/*
Expected Output:
Initial: {MONDAY=3, TUESDAY=5}
Updated: {MONDAY=5, TUESDAY=8, WEDNESDAY=10, THURSDAY=6}
Total Tasks: 29

Time Complexity:
- compute(), merge(), replace(): O(1) typically
- Total calculation: O(n)

Space Complexity: O(n)
*/