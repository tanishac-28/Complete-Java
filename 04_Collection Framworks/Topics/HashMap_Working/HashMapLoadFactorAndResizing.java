package Topics.HashMap_Working;

// Topic: HashMap Internal Working
// Question: Demonstrate HashMap load factor, threshold and resizing concept.

import java.util.HashMap;

public class HashMapLoadFactorAndResizing {

    public static void main(String[] args) {

        // Creating HashMap with initial capacity 16 and load factor 0.75
        HashMap<Integer, String> map = new HashMap<>(16, 0.75f);

        // Inserting 20 entries
        for (int i = 1; i <= 20; i++) {

            map.put(i, "Value" + i);

            System.out.println(
                "Inserted Key: " + i +
                " | Map Size: " + map.size()
            );
        }

        // Displaying final size
        System.out.println("Final Map Size: " + map.size());
    }
}

/*
Expected Output:

Inserted Key: 1 | Map Size: 1
Inserted Key: 2 | Map Size: 2
Inserted Key: 3 | Map Size: 3
...
Inserted Key: 20 | Map Size: 20
Final Map Size: 20

Important Notes:
1. Default HashMap initial capacity is 16.
2. Default load factor is 0.75.
3. Threshold = Capacity * Load Factor.
4. Initial threshold = 16 * 0.75 = 12.
5. When the threshold is exceeded, HashMap resizes.
6. Capacity generally doubles during resizing.
7. Resizing helps maintain efficient lookup and insertion.

Time Complexity: Average O(1) for put().
Space Complexity: O(n)
*/