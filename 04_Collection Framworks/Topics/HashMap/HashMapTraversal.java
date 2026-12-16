package Topics.HashMap;

// Topic: HashMap - Traversal Operations
// Question: Traverse HashMap using keySet(), values(), entrySet(), forEach() and Iterator.
// Important Notes: HashMap does not guarantee iteration order.

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class HashMapTraversal {
    public static void main(String[] args) {

        // 1. Create HashMap
        HashMap<String, Integer> marks = new HashMap<>();

        // 2. Insert entries
        marks.put("Aman", 85);
        marks.put("Riya", 90);
        marks.put("Rahul", 78);

        // 3. Traverse keys
        System.out.println("Using keySet():");
        for (String key : marks.keySet()) {
            System.out.println(key);
        }

        // 4. Traverse values
        System.out.println("\nUsing values():");
        for (Integer value : marks.values()) {
            System.out.println(value);
        }

        // 5. Traverse entries
        System.out.println("\nUsing entrySet():");
        for (Map.Entry<String, Integer> entry : marks.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // 6. Traverse using forEach
        System.out.println("\nUsing forEach():");
        marks.forEach((key, value) ->
                System.out.println(key + " = " + value));

        // 7. Traverse using Iterator
        System.out.println("\nUsing Iterator:");
        Iterator<Map.Entry<String, Integer>> iterator =
                marks.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<String, Integer> entry = iterator.next();
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}

/*
Expected Output (order may vary):

Using keySet():
Aman
Riya
Rahul

Using values():
85
90
78

Using entrySet():
Aman = 85
Riya = 90
Rahul = 78

Using forEach():
Aman = 85
Riya = 90
Rahul = 78

Using Iterator:
Aman = 85
Riya = 90
Rahul = 78

Time Complexity:
Each complete traversal = O(n)

Space Complexity:
O(n) for HashMap storage.
Iterator requires O(1) auxiliary space.
*/
