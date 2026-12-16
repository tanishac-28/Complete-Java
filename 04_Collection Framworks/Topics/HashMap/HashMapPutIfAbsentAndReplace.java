package Topics.HashMap;

// Topic: HashMap - putIfAbsent() and replace()
// Question: Demonstrate conditional insertion and replacement.
// Important Notes: putIfAbsent() also replaces a null-valued mapping.

import java.util.HashMap;

public class HashMapPutIfAbsentAndReplace {
    public static void main(String[] args) {

        // 1. Create HashMap
        HashMap<String, Integer> marks = new HashMap<>();

        // 2. Insert entries
        marks.put("Aman", 85);
        marks.put("Riya", 90);
        marks.put("Rahul", null);

        // 3. Existing key
        marks.putIfAbsent("Aman", 95);

        // 4. Missing key
        marks.putIfAbsent("Neha", 88);

        // 5. Null-valued key
        marks.putIfAbsent("Rahul", 75);

        // 6. Display map
        System.out.println("After putIfAbsent: " + marks);

        // 7. Replace existing value
        marks.replace("Aman", 98);

        // 8. Conditional replacement
        boolean result = marks.replace("Riya", 90, 95);

        // 9. Failed replacement
        boolean failed = marks.replace("Neha", 50, 99);

        // 10. Display results
        System.out.println("After replace: " + marks);
        System.out.println("Riya Updated: " + result);
        System.out.println("Neha Updated: " + failed);
    }
}

/*
Expected Output (map order may vary):

After putIfAbsent: {Aman=85, Riya=90, Rahul=75, Neha=88}
After replace: {Aman=98, Riya=95, Rahul=75, Neha=88}
Riya Updated: true
Neha Updated: false

Time Complexity:
putIfAbsent() = O(1) average
replace() = O(1) average

Space Complexity: O(n)
*/