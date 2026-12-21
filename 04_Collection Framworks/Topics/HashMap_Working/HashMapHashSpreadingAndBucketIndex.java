package Topics.HashMap_Working;

// Topic: HashMap Internal Working
// Question: Demonstrate hash spreading and bucket index calculation.

import java.util.HashMap;

public class HashMapHashSpreadingAndBucketIndex {

    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();

        String key = "Java";

        // Getting original hash code
        int hashCode = key.hashCode();

        // Applying HashMap hash spreading
        int spreadHash = hashCode ^ (hashCode >>> 16);

        // Assuming HashMap capacity is 16
        int capacity = 16;

        // Calculating bucket index
        int bucketIndex = (capacity - 1) & spreadHash;

        // Inserting key-value pair
        map.put(key, 100);

        // Displaying results
        System.out.println("Key: " + key);
        System.out.println("Original HashCode: " + hashCode);
        System.out.println("Spread Hash: " + spreadHash);
        System.out.println("Bucket Index: " + bucketIndex);
        System.out.println("Stored Value: " + map.get(key));
    }
}

/*
Expected Output:

Key: Java
Original HashCode: 2301506
Spread Hash: 2301541
Bucket Index: 5
Stored Value: 100

Important Notes:
1. hashCode() generates the original hash value.
2. Hash spreading reduces the impact of higher hash bits.
3. Hash spreading formula: h ^ (h >>> 16)
4. Bucket index formula: (n - 1) & hash
5. Here, assumed capacity is 16.
6. HashMap uses this calculation to identify the bucket.
7. This practical demonstrates the calculation, not the actual
   internal bucket array of HashMap.

Time Complexity: O(1) for hash and index calculations.
Space Complexity: O(1) auxiliary space.
*/