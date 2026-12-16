package Topics.HashMap;

// Topic: HashMap - getOrDefault()
// Question: Retrieve existing values and return default values for missing keys.
// Important Notes: getOrDefault() does not insert missing keys into the map.

import java.util.HashMap;

public class HashMapGetOrDefault {
    public static void main(String[] args) {

        // 1. Create HashMap
        HashMap<String, Integer> marks = new HashMap<>();

        // 2. Insert entries
        marks.put("Aman", 85);
        marks.put("Riya", 92);
        marks.put("Rahul", 78);

        // 3. Existing key
        System.out.println("Aman's Marks: " +
                marks.getOrDefault("Aman", 0));

        // 4. Missing key
        System.out.println("Neha's Marks: " +
                marks.getOrDefault("Neha", 0));

        // 5. Custom default
        System.out.println("Priya's Marks: " +
                marks.getOrDefault("Priya", -1));

        // 6. Check original map
        System.out.println("HashMap: " + marks);

        // 7. Check missing key
        System.out.println("Neha Exists: " +
                marks.containsKey("Neha"));
    }
}

/*
Expected Output (map order may vary):

Aman's Marks: 85
Neha's Marks: 0
Priya's Marks: -1
HashMap: {Aman=85, Riya=92, Rahul=78}
Neha Exists: false

Time Complexity:
getOrDefault() = O(1) average

Space Complexity: O(n)
*/