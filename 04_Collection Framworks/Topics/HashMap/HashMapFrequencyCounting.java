package Topics.HashMap;

// Topic: HashMap - Frequency Counting
// Question: Count the frequency of each element in an integer array.
// Important Notes: getOrDefault() simplifies frequency counting.

import java.util.HashMap;
import java.util.Map;

public class HashMapFrequencyCounting {
    public static void main(String[] args) {

        // 1. Declare array
        int[] nums = {1, 2, 2, 3, 1, 2, 4};

        // 2. Create HashMap
        HashMap<Integer, Integer> frequency = new HashMap<>();

        // 3. Count frequency
        for (int num : nums) {
            frequency.put(num,
                    frequency.getOrDefault(num, 0) + 1);
        }

        // 4. Display frequency
        System.out.println("Element Frequencies:");

        for (Map.Entry<Integer, Integer> entry
                : frequency.entrySet()) {

            System.out.println(
                    entry.getKey() + " -> " + entry.getValue());
        }
    }
}

/*
Expected Output (order may vary):

Element Frequencies:
1 -> 2
2 -> 3
3 -> 1
4 -> 1

Time Complexity: O(n) average
Space Complexity: O(k)

n = Total array elements
k = Number of distinct elements
*/