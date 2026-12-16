package Topics.HashMap;

// Topic: HashMap - merge() and replaceAll()
// Question: Demonstrate merging values and updating all map values.
// Important Notes: merge() removes mapping if remapping function returns null.

import java.util.HashMap;

public class HashMapMergeAndReplaceAll {
    public static void main(String[] args) {

        // 1. Create HashMap
        HashMap<String, Integer> scores = new HashMap<>();

        // 2. Insert entries
        scores.put("Aman", 80);
        scores.put("Riya", 90);
        scores.put("Rahul", null);

        // 3. Merge existing key
        scores.merge("Aman", 10, Integer::sum);

        // 4. Merge absent key
        scores.merge("Neha", 75, Integer::sum);

        // 5. Merge null-valued key
        scores.merge("Rahul", 85, Integer::sum);

        // 6. Display merged map
        System.out.println("After Merge: " + scores);

        // 7. Update all values
        scores.replaceAll((key, value) -> value + 5);

        // 8. Display updated map
        System.out.println("After replaceAll: " + scores);

        // 9. Remove mapping using merge
        scores.merge("Riya", 10, (oldValue, newValue) -> null);

        // 10. Display final map
        System.out.println("After Removal: " + scores);
    }
}

/*
Expected Output (map order may vary):

After Merge: {Aman=90, Riya=90, Rahul=85, Neha=75}
After replaceAll: {Aman=95, Riya=95, Rahul=90, Neha=80}
After Removal: {Aman=95, Rahul=90, Neha=80}

Time Complexity:
merge() = O(1) average
replaceAll() = O(n)

Space Complexity: O(n)
*/