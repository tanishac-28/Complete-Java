package Topics.HashMap;


// Topic: HashMap - Duplicate Keys and Null Handling
// Question: Demonstrate duplicate keys, duplicate values and null handling.
// Important Notes: HashMap allows one null key and multiple null values.

import java.util.HashMap;

public class HashMapDuplicateAndNullHandling {
    public static void main(String[] args) {

        // 1. Create HashMap
        HashMap<String, Integer> map = new HashMap<>();

        // 2. Insert entries
        map.put("Aman", 85);
        map.put("Riya", 90);
        map.put("Rahul", 85);

        // 3. Duplicate key
        map.put("Aman", 95);

        // 4. Duplicate value
        map.put("Neha", 85);

        // 5. Insert null key
        map.put(null, 70);

        // 6. Insert null values
        map.put("Karan", null);
        map.put("Priya", null);

        // 7. Display map
        System.out.println("HashMap: " + map);

        // 8. Check null key
        System.out.println("Null Key Exists: " + map.containsKey(null));

        // 9. Check null value
        System.out.println("Null Value Exists: " + map.containsValue(null));

        // 10. Retrieve null value
        System.out.println("Karan's Marks: " + map.get("Karan"));

        // 11. Check duplicate key result
        System.out.println("Aman's Marks: " + map.get("Aman"));

        // 12. Display size
        System.out.println("Size: " + map.size());
    }
}

/*
Expected Output (map order may vary):

HashMap: {null=70, Aman=95, Riya=90, Rahul=85,
Neha=85, Karan=null, Priya=null}
Null Key Exists: true
Null Value Exists: true
Karan's Marks: null
Aman's Marks: 95
Size: 7

Time Complexity:
put(), get(), containsKey() = O(1) average
containsValue() = O(n)

Space Complexity: O(n)
*/
