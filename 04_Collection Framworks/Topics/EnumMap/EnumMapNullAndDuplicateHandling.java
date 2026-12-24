package Topics.EnumMap;

// Topic: EnumMap Null and Duplicate Handling

// Question: Demonstrate duplicate keys, duplicate values, null keys and null values.

// Important Notes:
// 1. Null keys are not allowed.
// 2. Null values are allowed.
// 3. Duplicate keys replace old values.
// 4. Duplicate values are allowed.

import java.util.EnumMap;

public class EnumMapNullAndDuplicateHandling {

    enum Status {
        ACTIVE, INACTIVE, PENDING
    }

    public static void main(String[] args) {

        // 1. Create map
        EnumMap<Status, String> map = new EnumMap<>(Status.class);

        // 2. Insert entries
        map.put(Status.ACTIVE, "Available");
        map.put(Status.INACTIVE, "Unavailable");

        // 3. Duplicate key
        map.put(Status.ACTIVE, "Online");

        // 4. Duplicate value
        map.put(Status.PENDING, "Online");

        System.out.println(map);

        // 5. Insert null value
        map.put(Status.INACTIVE, null);

        System.out.println(map);

        // 6. Check null value
        System.out.println(map.containsValue(null));

        // 7. Insert null key
        try {
            map.put(null, "Unknown");
        } catch (NullPointerException e) {
            System.out.println("Null key is not allowed");
        }

        // 8. Final map
        System.out.println(map);
    }
}

/*
Expected Output:
{ACTIVE=Online, INACTIVE=Unavailable, PENDING=Online}
{ACTIVE=Online, INACTIVE=null, PENDING=Online}
true
Null key is not allowed
{ACTIVE=Online, INACTIVE=null, PENDING=Online}

Time Complexity:
- put(): O(1) typically
- containsValue(): O(n)

Space Complexity: O(n)
*/