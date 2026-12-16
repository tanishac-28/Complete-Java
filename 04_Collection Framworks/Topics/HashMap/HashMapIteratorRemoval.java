package Topics.HashMap;
// Topic: HashMap - Iterator Removal and Fail-Fast
// Question: Demonstrate safe removal and ConcurrentModificationException.
// Important Notes: Use iterator.remove() for safe removal during traversal.

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ConcurrentModificationException;

public class HashMapIteratorRemoval {
    public static void main(String[] args) {

        // 1. Create HashMap
        HashMap<String, Integer> marks = new HashMap<>();

        // 2. Insert entries
        marks.put("Aman", 85);
        marks.put("Riya", 90);
        marks.put("Rahul", 78);
        marks.put("Neha", 65);

        // 3. Safe removal
        Iterator<Map.Entry<String, Integer>> iterator =
                marks.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<String, Integer> entry = iterator.next();

            if (entry.getValue() < 80) {
                iterator.remove();
            }
        }

        // 4. Display remaining entries
        System.out.println("After Safe Removal: " + marks);

        // 5. Create new iterator
        Iterator<String> iterator2 = marks.keySet().iterator();

        try {
            // 6. Direct structural modification
            while (iterator2.hasNext()) {
                String key = iterator2.next();

                if (key.equals("Aman")) {
                    marks.remove(key);
                }
            }
        } catch (ConcurrentModificationException e) {
            // 7. Handle exception
            System.out.println("ConcurrentModificationException occurred");
        }
    }
}

/*
Expected Output (map order may vary):

After Safe Removal: {Aman=85, Riya=90}
ConcurrentModificationException occurred

Time Complexity:
Traversal = O(n)
Iterator removal = O(1) average

Space Complexity: O(n) for map storage.
*/