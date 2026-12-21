## Internal Working of HashMap

This document covers the internal working of HashMap in Java, including hashing, hashCode(), equals(), bucket collisions, treeification, load factor, resizing, and internal operations for technical interviews.

---

# 1. Introduction to HashMap

## 1.1 What is HashMap?

- HashMap is a class in the Java Collections Framework.
- It stores data in Key-Value pairs.
- It internally uses a Hash Table data structure.
- Keys must be unique.
- Values can be duplicated.
- It does not guarantee insertion order.
- It is not synchronized.

## 1.2 Important Features

- Stores data in Key-Value pairs.
- Allows one null key.
- Allows multiple null values.
- Duplicate keys replace their previous values.
- Provides average O(1) time complexity for basic operations.
- Does not maintain sorted order.
- Is not thread-safe by default.

## 1.3 Syntax

```java
HashMap<Integer, String> map = new HashMap<>();
```

## 1.4 Example

```java
import java.util.HashMap;

public class Main {

    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        map.put(101, "Tanisha");
        map.put(102, "Rahul");
        map.put(103, "Aman");

        System.out.println(map);
    }
}
```

### Output

```text
{101=Tanisha, 102=Rahul, 103=Aman}
```

## 1.5 Duplicate Keys

- HashMap does not allow duplicate keys.
- If an existing key is inserted again, its previous value is replaced.
- The size of HashMap does not increase when an existing key is updated.

### Example

```java
map.put(101, "Java");
map.put(101, "Python");
```

### Output

```text
{101=Python}
```

## Important Interview Points

1. HashMap stores Key-Value pairs.
2. Keys must be unique.
3. Duplicate keys replace previous values.
4. HashMap allows one null key and multiple null values.
5. HashMap does not guarantee insertion order.
6. HashMap is not synchronized.

---

# 2. Internal Structure of HashMap

## 2.1 How HashMap Stores Data

HashMap internally uses an array called the Bucket Array.

Each bucket can store one or more nodes.

A node represents a Key-Value pair.

### Internal Components

- Bucket Array
- Node
- Hash Value
- Linked List
- Red-Black Tree (Java 8+)

## 2.2 Node Structure

Conceptually, HashMap uses the following Node structure:

```java
static class Node<K,V> {

    final int hash;
    final K key;
    V value;
    Node<K,V> next;
}
```

### Explanation

- `hash`: Stores the hash value of the key.
- `key`: Stores the key.
- `value`: Stores the associated value.
- `next`: Stores the reference to the next node in case of collision.

## 2.3 Bucket Array

- HashMap uses an array to store nodes.
- Each array position is called a bucket.
- Default initial capacity is 16.
- Multiple nodes can exist in the same bucket.
- The internal table is generally allocated lazily during the first insertion.

### Bucket Array Representation

```text
Index       Bucket

  0          null
  1          Node
  2          null
  3          Node
  4          null
  5          Node
  6          null
  ...
  15         null
```

## 2.4 Internal Structure Diagram

```text
             HashMap
                |
           Bucket Array
                |
       ---------------------
       |        |          |
     Index 0  Index 1    Index 2
       |        |          |
      null    Node A      null
                 |
               Node B
                 |
               Node C
```

## Important Interview Points

1. HashMap internally uses an array of buckets.
2. Each bucket can contain multiple nodes.
3. A node stores hash, key, value, and next reference.
4. Default initial capacity is 16.
5. The internal table is generally created lazily.

---

# 3. Hashing

## 3.1 What is Hashing?

- Hashing is the process of converting a key into an integer hash value.
- HashMap uses hashing to determine the bucket in which a Key-Value pair should be stored.
- It helps retrieve elements efficiently.

## 3.2 How Hashing Works

1. HashMap receives a key.
2. It calls the key's `hashCode()` method.
3. A hash spreading function processes the hash.
4. The bucket index is calculated.
5. The entry is stored in the corresponding bucket.

### Internal Flow

```text
       Key
        |
        v
    hashCode()
        |
        v
    Hash Value
        |
        v
   Hash Spreading
        |
        v
   Bucket Index
        |
        v
   Store Entry
```

## 3.3 Why is Hashing Required?

- It helps locate the storage bucket.
- It reduces unnecessary searching.
- It improves insertion and retrieval performance.
- It allows HashMap to handle large amounts of data efficiently.

## Important Interview Points

1. Hashing converts a key into an integer hash value.
2. HashMap uses hashing to calculate bucket positions.
3. Hashing helps improve searching performance.
4. Hashing alone does not guarantee unique bucket positions.

---

# 4. hashCode() Method

## 4.1 What is hashCode()?

- `hashCode()` is a method defined in the Object class.
- It returns an integer hash code representing an object.
- HashMap uses this method to help determine the bucket for a particular key.

### Syntax

```java
public int hashCode()
```

## 4.2 Example

```java
public class Main {

    public static void main(String[] args) {

        String str = "Java";

        int hash = str.hashCode();

        System.out.println(hash);
    }
}
```

### Output

```text
2301506
```

## 4.3 Important Rules of hashCode()

1. If two objects are equal according to `equals()`, they must have the same hash code.
2. Different objects can have the same hash code.
3. Unequal objects can have the same hash code.
4. The hash code should remain consistent while the information used in equality comparisons remains unchanged.

## Important Interview Points

1. `hashCode()` belongs to the Object class.
2. It returns an integer.
3. HashMap uses it to calculate bucket positions.
4. Equal objects must have equal hash codes.
5. Same hash codes do not guarantee equal objects.

---

# 5. equals() Method

## 5.1 What is equals()?

- `equals()` is a method defined in the Object class.
- It checks whether two objects are logically equal when appropriately overridden.
- HashMap uses it to identify matching keys.

### Syntax

```java
public boolean equals(Object obj)
```

## 5.2 Example

```java
public class Main {

    public static void main(String[] args) {

        String s1 = new String("Java");
        String s2 = new String("Java");

        System.out.println(s1.equals(s2));
    }
}
```

### Output

```text
true
```

## 5.3 Difference Between == and equals()

| == | equals() |
|---|---|
| Operator | Method |
| Compares object references | Checks logical equality when overridden |
| Checks whether references point to the same object | Can compare object contents |
| Cannot be overridden | Can be overridden |

## 5.4 Role of equals() in HashMap

- HashMap uses `equals()` to identify whether two keys are logically equal.
- It helps distinguish different keys that belong to the same bucket.
- If an equal key already exists, HashMap updates its value instead of adding another mapping.

## Important Interview Points

1. `equals()` is defined in the Object class.
2. It returns a boolean value.
3. It can be overridden.
4. HashMap uses it to identify matching keys.
5. Two different objects can be logically equal.

---

# 6. hashCode() and equals() Contract

## 6.1 What is the Contract?

Java defines a relationship between `hashCode()` and `equals()`.

HashMap depends on this contract to store and retrieve keys correctly.

## 6.2 Important Rules

1. If two objects are equal according to `equals()`, they must have the same hash code.
2. If two objects have the same hash code, they do not necessarily have to be equal.
3. Unequal objects can have the same hash code.
4. If equality-related information remains unchanged, the hash code should remain consistent.

## 6.3 Example

```java
class Student {

    int id;

    Student(int id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Student)) {
            return false;
        }

        Student s = (Student) obj;

        return this.id == s.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
```

### Explanation

- Two Student objects with the same ID are logically equal.
- Their hash codes are also equal.
- HashMap can correctly identify them as the same key.

## 6.4 What Happens If Only equals() Is Overridden?

- Two logically equal objects may have different hash codes.
- HashMap may place them in different buckets.
- HashMap may fail to identify them as duplicate keys.
- This can result in unexpected duplicate logical keys.

## Important Interview Points

1. Equal objects must have equal hash codes.
2. Same hash code does not mean objects are equal.
3. Override both methods when defining custom equality.
4. Incorrect implementation can cause HashMap lookup problems.

---

# 7. Hash Spreading Function

## 7.1 What is Hash Spreading?

- Java 8+ HashMap uses a hash spreading function.
- It improves the distribution of hash values.
- It mixes higher bits of the original hash into lower bits.

## 7.2 Internal Formula

```java
h ^ (h >>> 16)
```

## 7.3 Explanation

- `h` represents the original hash code.
- `>>>` is the unsigned right shift operator.
- `16` represents the number of bit positions shifted.
- `^` performs the XOR operation.
- The resulting value is used for bucket index calculation.

## 7.4 Why is Hash Spreading Used?

1. It helps improve hash distribution.
2. It allows higher bits to influence lower bits.
3. It can reduce poor bucket distribution.
4. It improves the effectiveness of index calculation.

## Important Interview Points

1. Hash spreading is used in Java 8+ HashMap.
2. It mixes higher bits into lower bits.
3. The operation uses XOR and unsigned right shift.
4. It helps improve bucket distribution.

---

# 8. Bucket Array and Index Calculation

## 8.1 What is Bucket Index?

- A bucket index represents the position in the internal array where a Key-Value pair is stored.
- HashMap calculates this index using the spread hash.

## 8.2 Index Calculation Formula

```java
index = (n - 1) & hash;
```

Where:

- `n` represents the table capacity.
- `hash` represents the spread hash.
- `&` represents Bitwise AND.

## 8.3 Example

```text
Capacity = 16

Index = (16 - 1) & hash

Index = 15 & hash
```

The result determines the bucket position.

## 8.4 Why is Capacity a Power of Two?

- HashMap generally maintains capacity as a power of two.
- It makes index calculation efficient.
- It allows the bitwise AND operation to determine the bucket index.
- Resizing generally doubles the capacity.

## Important Interview Points

1. Default capacity is 16.
2. Capacity is generally a power of two.
3. Bucket indexing uses `(n - 1) & hash`.
4. Bucket indexes range from 0 to capacity - 1.

---

# 9. Bucket Collision

## 9.1 What is a Collision?

- A collision occurs when two different keys are assigned to the same bucket index.
- Different keys can have the same hash code.
- Different hash codes can also produce the same bucket index.

## 9.2 Collision Example

```text
Key A  --------> Bucket 3

Key B  --------> Bucket 3
```

Both keys are assigned to the same bucket.

This situation is called a collision.

## 9.3 Why Do Collisions Occur?

1. Multiple keys may produce the same hash code.
2. Different hash codes may produce the same bucket index.
3. The number of possible keys is much larger than the number of buckets.

## 9.4 Difference Between Same Bucket and Same Key

| Same Bucket | Same Key |
|---|---|
| Different keys may share a bucket | Keys are logically equal |
| Called collision | Called duplicate key |
| Both mappings can exist | Existing value gets replaced |

## Important Interview Points

1. Collision occurs when different keys map to the same bucket.
2. Collision does not mean keys are equal.
3. Different hash codes can produce the same bucket index.
4. HashMap uses collision resolution techniques.

---

# 10. Collision Resolution Using Linked List

## 10.1 What is Collision Resolution?

- Collision resolution is the process of handling multiple keys assigned to the same bucket.
- HashMap initially handles collisions using a Linked List.
- Each node points to the next node.

## 10.2 Internal Structure

```text
Bucket 3

   Node A
      |
      v
   Node B
      |
      v
   Node C
```

## 10.3 How Does HashMap Search in a Linked List?

1. Calculate the hash value.
2. Calculate the bucket index.
3. Access the corresponding bucket.
4. Compare hash values.
5. Check key equality using reference comparison or `equals()`.
6. Return the matching value if found.
7. Otherwise, continue traversing the list.

## 10.4 Insertion in a Collision Bucket

- If the key already exists, its value is updated.
- If the key is different, a new node is inserted.
- The linked list maintains the collision entries until treeification is required.

## Important Interview Points

1. HashMap initially handles collisions using Linked Lists.
2. Each node points to the next node.
3. HashMap checks hash and key equality.
4. Different keys can exist in the same bucket.
5. Java 8+ supports treeification.

---

# 11. Treeification in Java 8+

## 11.1 What is Treeification?

- Treeification is the process of converting a crowded bucket's Linked List into a Red-Black Tree.
- Java 8 introduced this mechanism to improve performance when many entries exist in one bucket.

## 11.2 Important Constants

| Constant | Value |
|---|---:|
| TREEIFY_THRESHOLD | 8 |
| UNTREEIFY_THRESHOLD | 6 |
| MIN_TREEIFY_CAPACITY | 64 |

## 11.3 Treeification Conditions

1. When a bucket reaches the treeification threshold, HashMap may attempt treeification.
2. If the table capacity is below 64, HashMap generally resizes instead.
3. If capacity is at least 64, the bucket can be converted into a Red-Black Tree.
4. When a tree bin becomes sufficiently small, it may convert back into a Linked List.

## 11.4 Linked List vs Red-Black Tree

| Linked List | Red-Black Tree |
|---|---|
| Sequential traversal | Tree-based traversal |
| Worst-case O(n) search | Generally O(log n) search |
| Simple structure | Self-balancing structure |
| Used initially | Used for crowded buckets |

## Important Interview Points

1. Treeification was introduced in Java 8.
2. HashMap uses Red-Black Trees for crowded buckets.
3. Treeification threshold is 8.
4. Minimum treeification capacity is 64.
5. Untreeification threshold is 6.
6. Resizing may occur instead of treeification when capacity is below 64.

---

# 12. Load Factor and Threshold

## 12.1 What is Load Factor?

- Load Factor determines how full the HashMap can become before resizing is triggered.
- The default load factor is 0.75.
- It controls the balance between memory usage and collision frequency.

## 12.2 What is Threshold?

Threshold represents the approximate maximum number of entries before resizing is triggered.

### Formula

```text
Threshold = Capacity × Load Factor
```

## 12.3 Example

```text
Capacity = 16

Load Factor = 0.75

Threshold = 16 × 0.75

Threshold = 12
```

## 12.4 Why is Load Factor Important?

- A lower load factor generally reduces collisions but uses more memory.
- A higher load factor can save memory but may increase collisions.
- The default value 0.75 provides a practical balance.

## Important Interview Points

1. Default load factor is 0.75.
2. Default capacity is 16.
3. Default threshold is 12.
4. Threshold is calculated using capacity multiplied by load factor.
5. Resizing is generally triggered when size exceeds threshold.

---

# 13. Rehashing and Resizing

## 13.1 What is Resizing?

- Resizing is the process of increasing the capacity of the internal bucket array.
- It happens when the HashMap exceeds its threshold.
- The capacity generally doubles.

## 13.2 Example

```text
Old Capacity = 16

New Capacity = 32
```

## 13.3 How Resizing Works

1. HashMap checks whether size exceeds the threshold.
2. A larger bucket array is created.
3. Existing entries are redistributed.
4. New bucket positions are determined.
5. The new table replaces the old table.

## 13.4 Java 8+ Resizing Optimization

During resizing, HashMap can determine whether an entry:

- Stays at its old index.
- Moves to its old index plus the old capacity.

This depends on a particular hash bit.

HashMap does not necessarily call every key's `hashCode()` method again during resizing.

## 13.5 Difference Between Hashing and Resizing

| Hashing | Resizing |
|---|---|
| Calculates hash information for a key | Increases the bucket array capacity |
| Used during insertion and searching | Used when the table needs more capacity |
| Helps identify the bucket | Redistributes existing entries |

## Important Interview Points

1. Resizing increases table capacity.
2. Capacity generally doubles.
3. Existing entries are redistributed.
4. Resizing happens when size exceeds threshold.
5. Java 8+ uses an optimization to split entries during resizing.

---

# 14. Internal Working of put()

## 14.1 What is put()?

- The `put()` method inserts a Key-Value pair into HashMap.
- If the key already exists, its previous value is replaced.
- It returns the previous value associated with the key, or null if there was no previous mapping.

### Syntax

```java
map.put(key, value);
```

## 14.2 Internal Working

1. HashMap calculates the hash of the key.
2. It calculates the bucket index.
3. It checks the corresponding bucket.
4. If the bucket is empty, a new node is inserted.
5. If the bucket is occupied, existing keys are checked.
6. If the key already exists, its value is updated.
7. If the key is different, a new node is inserted.
8. Tree-bin insertion logic is used if the bucket is treeified.
9. Resize conditions are checked.

## 14.3 Internal Flow

```text
       put(key, value)
              |
              v
        Calculate Hash
              |
              v
      Calculate Bucket Index
              |
              v
        Check Bucket
              |
         -------------
         |           |
       Empty       Occupied
         |           |
      Insert      Compare Keys
         |           |
         |       -----------
         |       |         |
         |     Same       Different
         |       |         |
         |    Update     Insert Node
         |       |         |
         -------------
              |
              v
        Check Resizing
```

## Important Interview Points

1. `put()` inserts or updates a mapping.
2. HashMap calculates the hash before locating the bucket.
3. Existing keys have their values replaced.
4. Different keys can be stored in the same bucket.
5. Resizing is checked after insertion.

---

# 15. Internal Working of get()

## 15.1 What is get()?

- The `get()` method retrieves the value associated with a given key.
- It returns null if no mapping is found.
- It uses hashing to locate the corresponding bucket.

### Syntax

```java
map.get(key);
```

## 15.2 Internal Working

1. Calculate the hash of the key.
2. Calculate the bucket index.
3. Access the corresponding bucket.
4. Check whether the first node matches.
5. Compare hash and key equality.
6. Search the Linked List or Red-Black Tree if required.
7. Return the matching value.
8. Return null if the key is not found.

## 15.3 Internal Flow

```text
        get(key)
            |
            v
       Calculate Hash
            |
            v
     Calculate Bucket Index
            |
            v
       Access Bucket
            |
            v
       Compare Key
            |
        ----------
        |        |
      Found    Not Found
        |        |
     Return    Return
      Value     null
```

## Important Interview Points

1. `get()` retrieves a value using its key.
2. HashMap calculates the bucket index.
3. It checks key equality.
4. It searches the Linked List or Tree if necessary.
5. It returns null if no mapping exists.

---

# 16. Internal Working of remove()

## 16.1 What is remove()?

- The `remove()` method removes the mapping associated with a specified key.
- It returns the removed value.
- It returns null if no mapping exists or the previous value was null.

### Syntax

```java
map.remove(key);
```

## 16.2 Internal Working

1. Calculate the hash of the key.
2. Calculate the bucket index.
3. Access the corresponding bucket.
4. Locate the matching key.
5. Remove the corresponding node.
6. Adjust Linked List or Tree links if required.
7. Return the removed value.

## 16.3 Important Cases

- If the key exists, its mapping is removed.
- If the key does not exist, no mapping is removed.
- If the bucket contains multiple nodes, the appropriate node is removed.
- Tree-bin removal follows the tree-bin implementation logic.

## Important Interview Points

1. `remove()` deletes a Key-Value mapping.
2. HashMap uses hashing to locate the bucket.
3. Key equality identifies the correct mapping.
4. The method returns the removed value or null.

---

# 17. Important HashMap Methods

## 17.1 Basic Methods

| Method | Description |
|---|---|
| `put()` | Inserts or updates a mapping |
| `get()` | Retrieves a value |
| `remove()` | Removes a mapping |
| `clear()` | Removes all mappings |
| `size()` | Returns the number of mappings |
| `isEmpty()` | Checks whether the map is empty |

## 17.2 Checking Methods

| Method | Description |
|---|---|
| `containsKey()` | Checks whether a key exists |
| `containsValue()` | Checks whether a value exists |

## 17.3 Updating Methods

| Method | Description |
|---|---|
| `putIfAbsent()` | Inserts if the key is absent or mapped to null |
| `replace()` | Replaces an existing value |
| `replaceAll()` | Replaces values using a function |
| `putAll()` | Copies mappings from another map |

## 17.4 View Methods

| Method | Description |
|---|---|
| `keySet()` | Returns a Set view of keys |
| `values()` | Returns a Collection view of values |
| `entrySet()` | Returns a Set view of mappings |

## 17.5 Default Value Method

```java
map.getOrDefault(key, defaultValue);
```

- Returns the associated value if the key is mapped.
- Otherwise, returns the default value.
- If the key is mapped to null, it returns null rather than the default value.

## Important Interview Points

1. HashMap provides methods for insertion, retrieval, deletion, and searching.
2. `keySet()`, `values()`, and `entrySet()` return backed views.
3. `containsKey()` checks key existence.
4. `containsValue()` searches for a value.
5. `putIfAbsent()` has special behavior when a key is mapped to null.

---

# 18. Time and Space Complexity

## 18.1 Time Complexity

| Operation | Average Case | Worst Case |
|---|---:|---:|
| `put()` | O(1) | O(n) |
| `get()` | O(1) | O(n) |
| `remove()` | O(1) | O(n) |
| `containsKey()` | O(1) | O(n) |
| `containsValue()` | O(n) | O(n) |
| Iteration | O(n + capacity) | O(n + capacity) |

Treeified buckets generally provide O(log n) lookup under suitable key-comparison conditions.

## 18.2 Space Complexity

HashMap uses additional memory for:

- Bucket Array
- Node objects
- Keys and values
- References between nodes

### Space Complexity

```text
O(n + capacity)
```

Where:

- `n` represents the number of stored mappings.
- `capacity` represents the size of the internal bucket array.

## Important Interview Points

1. Average basic operation complexity is O(1).
2. Linked-list collision buckets can have O(n) lookup.
3. Treeified buckets generally provide O(log n) lookup.
4. Iteration takes O(n + capacity).
5. Space complexity includes both entries and bucket array.

---

# 19. Important Edge Cases

## 19.1 Null Key

- HashMap allows only one null key.
- A second null key replaces the previous value.
- Null key is handled with hash value 0.

## 19.2 Multiple Null Values

- HashMap allows multiple null values.
- Different keys can map to null.

## 19.3 Duplicate Keys

- Keys must be unique.
- Inserting an existing key replaces its previous value.

## 19.4 Mutable Keys

- HashMap relies on `hashCode()` and `equals()` for key lookup.
- Changing equality-related fields after insertion can make a mapping difficult to retrieve.
- Immutable keys are generally safer.

## 19.5 Thread Safety

- HashMap is not synchronized.
- It is not inherently thread-safe.
- ConcurrentHashMap is generally preferred for concurrent access.

## 19.6 Fail-Fast Iterator

- HashMap iterators are fail-fast on a best-effort basis.
- Structural modification during iteration may cause `ConcurrentModificationException`.
- Iterator's own `remove()` method is the supported way to remove elements during iteration.

## 19.7 Null Value and get()

- `get()` returns null when the key is absent.
- It also returns null when the key is present but mapped to null.
- Use `containsKey()` to distinguish these cases.

### Example

```java
HashMap<Integer, String> map = new HashMap<>();

map.put(101, null);

System.out.println(map.get(101));
System.out.println(map.containsKey(101));
System.out.println(map.containsKey(102));
```

### Output

```text
null
true
false
```

## Important Interview Points

1. HashMap allows one null key.
2. HashMap allows multiple null values.
3. Mutable keys can cause lookup problems.
4. HashMap is not thread-safe.
5. Its iterators are fail-fast on a best-effort basis.
6. `containsKey()` distinguishes an absent key from a key mapped to null.

---

# 20. HashMap vs Hashtable vs ConcurrentHashMap

## 20.1 Difference Between HashMap, Hashtable and ConcurrentHashMap

| Feature | HashMap | Hashtable | ConcurrentHashMap |
|---|---|---|---|
| Thread Safety | Not synchronized | Synchronized | Thread-safe |
| Null Key | One allowed | Not allowed | Not allowed |
| Null Values | Allowed | Not allowed | Not allowed |
| Performance | Generally faster in single-threaded use | Synchronization overhead | Designed for concurrent access |
| Iterator | Fail-fast | Legacy Enumerator and fail-fast views | Weakly consistent |
| Introduced | Java 1.2 | Java 1.0 | Java 1.5 |

## 20.2 When to Use HashMap?

- When thread safety is not required.
- When working with ordinary Key-Value storage.
- When fast average insertion and retrieval are needed.

## 20.3 When to Use ConcurrentHashMap?

- When multiple threads access and modify a map.
- When concurrent operations are required.
- When better concurrent performance is needed than a single synchronized map.

## Important Interview Points

1. HashMap is not synchronized.
2. Hashtable is a legacy synchronized class.
3. ConcurrentHashMap supports concurrent access.
4. ConcurrentHashMap does not allow null keys or values.
5. Choose the implementation according to thread-safety requirements.

---

# 21. Important Interview Questions

1. How does HashMap work internally?
2. What is hashing?
3. What is the difference between `hashCode()` and `equals()`?
4. Why should we override both `hashCode()` and `equals()`?
5. What happens when two keys have the same hash code?
6. What is a bucket collision?
7. How does HashMap handle collisions?
8. What is treeification?
9. Why was Red-Black Tree introduced in HashMap?
10. What is the default capacity of HashMap?
11. What is the default load factor?
12. What is the threshold?
13. What happens when HashMap exceeds its threshold?
14. What is resizing?
15. Does HashMap call `hashCode()` again during resizing?
16. How does the `put()` method work internally?
17. How does the `get()` method work internally?
18. How does the `remove()` method work internally?
19. Can HashMap store null keys and null values?
20. Why is HashMap not thread-safe?
21. What is the difference between HashMap and Hashtable?
22. What is the difference between HashMap and ConcurrentHashMap?
23. What happens if only `equals()` is overridden?
24. What happens if a mutable object is used as a HashMap key?
25. Why is HashMap capacity maintained as a power of two?

---

# Final Day 4 Revision Checklist

- [ ] Introduction to HashMap
- [ ] Internal Structure of HashMap
- [ ] Node Structure
- [ ] Bucket Array
- [ ] Hashing
- [ ] hashCode() Method
- [ ] equals() Method
- [ ] hashCode() and equals() Contract
- [ ] Hash Spreading Function
- [ ] Bucket Index Calculation
- [ ] Bucket Collision
- [ ] Collision Resolution Using Linked List
- [ ] Treeification in Java 8+
- [ ] Red-Black Tree in HashMap
- [ ] Load Factor and Threshold
- [ ] Rehashing and Resizing
- [ ] Internal Working of put()
- [ ] Internal Working of get()
- [ ] Internal Working of remove()
- [ ] Important HashMap Methods
- [ ] Time and Space Complexity
- [ ] Important Edge Cases
- [ ] HashMap vs Hashtable vs ConcurrentHashMap
- [ ] Important Interview Questions

---

# Conclusion

Day 4 covers the internal working of HashMap in Java.

These concepts are important for:

- Java technical interviews
- Collections Framework
- Backend development
- Understanding hashing and collision handling
- Writing efficient Java applications
- Understanding HashMap performance

Understanding these concepts provides a strong foundation for working with HashMap in real-world Java applications.