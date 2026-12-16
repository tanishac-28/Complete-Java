package Topics.HashMap;

 // Topic: HashMap - Basic Operations
 // Question: Perform insertion, retrieval, searching, updating and deletion.
 // Important Notes: Duplicate keys replace old values.

import java.util.HashMap;

public class HashMapBasicOp {
    public static void main(String[] args) {

        // 1. Create HashMap
        HashMap<String, Integer> marks = new HashMap<>();

        // 2. Insert entries
        marks.put("Aman", 85);
        marks.put("Riya", 92);
        marks.put("Rahul", 78);

        // 3. Display map
        System.out.println("HashMap: " + marks);

        // 4. Retrieve value
        System.out.println("Riya's Marks: " + marks.get("Riya"));

        // 5. Search key
        System.out.println("Aman Exists: " + marks.containsKey("Aman"));

        // 6. Search value
        System.out.println("Marks 92 Exists: " + marks.containsValue(92));

        // 7. Update value
        marks.put("Aman", 95);
        System.out.println("After Update: " + marks);

        // 8. Remove entry
        marks.remove("Rahul");
        System.out.println("After Removal: " + marks);

        // 9. Check size
        System.out.println("Size: " + marks.size());

        // 10. Check empty
        System.out.println("Is Empty: " + marks.isEmpty());
    }
}

/*
Expected Output (map order may vary):

HashMap: {Aman=85, Riya=92, Rahul=78}
Riya's Marks: 92
Aman Exists: true
Marks 92 Exists: true
After Update: {Aman=95, Riya=92, Rahul=78}
After Removal: {Aman=95, Riya=92}
Size: 2
Is Empty: false

Time Complexity:
put(), get(), remove(), containsKey() = O(1) average
containsValue() = O(n)

Space Complexity: O(n)
*/
