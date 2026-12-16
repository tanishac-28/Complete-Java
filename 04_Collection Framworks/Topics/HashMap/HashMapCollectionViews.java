package Topics.HashMap;
// Topic: HashMap - keySet(), values() and entrySet()
// Question: Demonstrate HashMap collection views and their operations.
// Important Notes: All three views are backed by the original HashMap.

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Collection;

public class HashMapCollectionViews {
    public static void main(String[] args) {

        // 1. Create HashMap
        HashMap<String, Integer> marks = new HashMap<>();

        // 2. Insert entries
        marks.put("Aman", 85);
        marks.put("Riya", 90);
        marks.put("Rahul", 78);

        // 3. Get keys
        Set<String> keys = marks.keySet();
        System.out.println("Keys: " + keys);

        // 4. Get values
        Collection<Integer> values = marks.values();
        System.out.println("Values: " + values);

        // 5. Get entries
        Set<Map.Entry<String, Integer>> entries = marks.entrySet();
        System.out.println("Entries: " + entries);

        // 6. Remove through keySet
        keys.remove("Aman");
        System.out.println("After Key Removal: " + marks);

        // 7. Remove through values
        values.remove(90);
        System.out.println("After Value Removal: " + marks);

        // 8. Update through entrySet
        for (Map.Entry<String, Integer> entry : entries) {
            if (entry.getKey().equals("Rahul")) {
                entry.setValue(95);
            }
        }

        // 9. Display final map
        System.out.println("Final HashMap: " + marks);
    }
}

/*
Expected Output (order may vary):

Keys: [Aman, Riya, Rahul]
Values: [85, 90, 78]
Entries: [Aman=85, Riya=90, Rahul=78]
After Key Removal: {Riya=90, Rahul=78}
After Value Removal: {Rahul=78}
Final HashMap: {Rahul=95}

Time Complexity:
keySet(), values(), entrySet() = O(1) to obtain view
Removal = O(1) average
Traversal = O(n)

Space Complexity: O(n) for map storage.
View objects are backed views, not independent copies.
*/