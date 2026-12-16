package Topics.LinkedHashMap;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapRemoveEldestEntry {

    // Topic: LinkedHashMap - removeEldestEntry()

    // Question:
    // Create a LinkedHashMap that automatically removes
    // the eldest entry when its size exceeds 3.

    // Important Notes:
    // 1. Override removeEldestEntry().
    // 2. Return true to remove the eldest entry.
    // 3. Return false to retain all entries.

    public static void main(String[] args) {

        // 1. Create Custom Map
        LinkedHashMap<Integer, String> map =
                new LinkedHashMap<Integer, String>() {

                    @Override
                    protected boolean removeEldestEntry(
                            Map.Entry<Integer, String> eldest) {

                        return size() > 3;
                    }
                };

        // 2. Insert First Entry
        map.put(1, "Java");
        System.out.println(map);

        // 3. Insert Second Entry
        map.put(2, "Python");
        System.out.println(map);

        // 4. Insert Third Entry
        map.put(3, "C++");
        System.out.println(map);

        // 5. Insert Fourth Entry
        map.put(4, "SQL");
        System.out.println(map);

        // 6. Insert Fifth Entry
        map.put(5, "JavaScript");
        System.out.println(map);
    }
}

/*
Expected Output:

{1=Java}
{1=Java, 2=Python}
{1=Java, 2=Python, 3=C++}
{2=Python, 3=C++, 4=SQL}
{3=C++, 4=SQL, 5=JavaScript}

Time Complexity:
put() - O(1) average

Space Complexity: O(3) = O(1)
*/