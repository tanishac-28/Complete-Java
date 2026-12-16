package Topics.HashMap;

// Topic: HashMap - Compute Methods
// Question: Demonstrate compute(), computeIfAbsent() and computeIfPresent().
// Important Notes: Returning null from compute() or computeIfPresent() removes the mapping.

import java.util.HashMap;

public class HashMapComputeMethods {
    public static void main(String[] args) {

        // 1. Create HashMap
        HashMap<String, Integer> marks = new HashMap<>();

        // 2. Insert entries
        marks.put("Aman", 80);
        marks.put("Riya", 90);
        marks.put("Rahul", null);

        // 3. Compute existing key
        marks.compute("Aman", (key, value) -> value + 10);

        // 4. Compute absent key
        marks.compute("Neha", (key, value) -> 75);

        // 5. Compute if absent
        marks.computeIfAbsent("Priya", key -> 85);

        // 6. Compute null-valued key
        marks.computeIfAbsent("Rahul", key -> 70);

        // 7. Compute if present
        marks.computeIfPresent("Riya", (key, value) -> value + 5);

        // 8. Display map
        System.out.println("Updated HashMap: " + marks);

        // 9. Remove using compute
        marks.compute("Neha", (key, value) -> null);

        // 10. Display final map
        System.out.println("After Removal: " + marks);
    }
}

/*
Expected Output (map order may vary):

Updated HashMap: {Aman=90, Riya=95, Rahul=70, Neha=75, Priya=85}
After Removal: {Aman=90, Riya=95, Rahul=70, Priya=85}

Time Complexity:
compute() = O(1) average
computeIfAbsent() = O(1) average
computeIfPresent() = O(1) average

Space Complexity: O(n)
*/