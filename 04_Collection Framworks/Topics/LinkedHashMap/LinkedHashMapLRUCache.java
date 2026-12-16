package Topics.LinkedHashMap;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapLRUCache {

    // Topic: LinkedHashMap - LRU Cache

    // Question:
    // Implement an LRU Cache with a maximum capacity of 3.
    // Remove the least recently used entry when capacity exceeds 3.

    // Important Notes:
    // 1. Access order must be true.
    // 2. Recently accessed entries move to the end.
    // 3. Eldest entry is removed when capacity exceeds 3.

    public static void main(String[] args) {

        // 1. Create LRU Cache
        LinkedHashMap<Integer, String> cache =
                new LinkedHashMap<Integer, String>(16, 0.75f, true) {

                    @Override
                    protected boolean removeEldestEntry(
                            Map.Entry<Integer, String> eldest) {

                        return size() > 3;
                    }
                };

        // 2. Insert Entries
        cache.put(1, "Java");
        cache.put(2, "Python");
        cache.put(3, "C++");

        System.out.println("Initial Cache: " + cache);

        // 3. Access Entry
        cache.get(1);

        System.out.println("After Accessing 1: " + cache);

        // 4. Insert New Entry
        cache.put(4, "SQL");

        System.out.println("After Inserting 4: " + cache);

        // 5. Access Another Entry
        cache.get(3);

        System.out.println("After Accessing 3: " + cache);

        // 6. Insert Another Entry
        cache.put(5, "JavaScript");

        System.out.println("Final Cache: " + cache);
    }
}

/*
Expected Output:

Initial Cache: {1=Java, 2=Python, 3=C++}
After Accessing 1: {2=Python, 3=C++, 1=Java}
After Inserting 4: {3=C++, 1=Java, 4=SQL}
After Accessing 3: {1=Java, 4=SQL, 3=C++}
Final Cache: {4=SQL, 3=C++, 5=JavaScript}

Time Complexity:
get() - O(1) average
put() - O(1) average

Space Complexity: O(3) = O(1)
*/