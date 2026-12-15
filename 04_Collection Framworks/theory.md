# Java Collections Framework – Collection Fundamentals

---

# 1. Collection Framework Architecture

## What is Collection Framework?

The Java Collections Framework (JCF) provides a standard architecture to store, manage, retrieve, and manipulate groups of objects.

It contains:
- Interfaces
- Implementation classes
- Utility methods
- Algorithms

## Collection Framework Hierarchy

```text
Iterable
   |
Collection
   |
   |------ List
   |         |------ ArrayList
   |         |------ LinkedList
   |         |------ Vector
   |                    |------ Stack
   |
   |------ Set
   |         |------ HashSet
   |         |------ LinkedHashSet
   |         |------ SortedSet
   |                    |------ NavigableSet
   |                               |------ TreeSet
   |
   |------ Queue
              |------ PriorityQueue
              |------ Deque
                         |------ ArrayDeque

Map (Separate from Collection)
   |
   |------ HashMap
   |------ LinkedHashMap
   |------ TreeMap
```

## Collection vs Collections

| Collection | Collections |
|---|---|
| Interface | Utility class |
| Represents a group of objects | Provides utility methods |
| Parent of List, Set and Queue | Provides sort(), reverse(), min() etc. |

## Main Interfaces

| Interface | Purpose |
|---|---|
| List | Ordered elements, duplicates allowed |
| Set | Unique elements |
| Queue | Queue-based processing |
| Deque | Insertion and removal from both ends |
| Map | Key-value pairs |

**Important:** Map is not a child of Collection.

---

# 2. Iterable vs Iterator vs ListIterator

## Iterable

- Root interface of the Collection hierarchy.
- Allows enhanced for-loop traversal.
- Provides the `iterator()` method.

## Iterator

Used to traverse collection elements in the forward direction.

### Important Methods

| Method | Description |
|---|---|
| hasNext() | Checks next element |
| next() | Returns next element |
| remove() | Removes current element |

## ListIterator

Used specifically with List implementations.

Supports forward and backward traversal.

### Important Methods

| Method | Description |
|---|---|
| hasNext() | Checks next element |
| next() | Returns next element |
| hasPrevious() | Checks previous element |
| previous() | Returns previous element |
| add() | Adds element |
| set() | Replaces element |
| remove() | Removes element |

## Difference

| Feature | Iterator | ListIterator |
|---|---|---|
| Direction | Forward | Both directions |
| add() | No | Yes |
| set() | No | Yes |
| remove() | Yes | Yes |
| Applicable to | Collections | Lists |

---

# 3. ArrayList

## What is ArrayList?

ArrayList is a resizable-array implementation of the List interface.

### Features

- Maintains insertion order.
- Allows duplicates.
- Allows multiple null values.
- Supports index-based access.
- Not synchronized.
- Dynamic in size.

## Internal Working

ArrayList internally uses a dynamic array.

Two important concepts:

- **Size:** Number of elements currently stored.
- **Capacity:** Total elements the internal array can hold.

When the internal array becomes full, ArrayList creates a larger array and copies the existing elements.

In common OpenJDK implementations, capacity grows approximately 1.5 times. This is an implementation detail, not an API guarantee.

## Important Methods

| Method | Description |
|---|---|
| add() | Adds an element |
| get() | Retrieves an element |
| set() | Replaces an element |
| remove() | Removes an element |
| contains() | Checks existence |
| size() | Returns size |
| clear() | Removes all elements |
| indexOf() | Returns first matching index |
| ensureCapacity() | Requests sufficient capacity |
| trimToSize() | Reduces capacity to current size |

## Time Complexity

| Operation | Complexity |
|---|---|
| get(index) | O(1) |
| set(index, value) | O(1) |
| add(element) at end | Amortized O(1) |
| add(index, element) | O(n) |
| remove(index) | O(n) |
| contains() | O(n) |

**Important Points**

- Best suited for frequent random access.
- Insertion or deletion in the middle requires shifting.
- Resizing requires copying elements.
- Default empty ArrayList commonly allocates its backing array lazily.

---

# 4. LinkedList

## What is LinkedList?

LinkedList is a doubly linked list implementation of the List and Deque interfaces.

Each node contains:
1. Data
2. Previous node reference
3. Next node reference

## Internal Structure

```text
null <- [10] <-> [20] <-> [30] -> null
```

## Features

- Maintains insertion order.
- Allows duplicates.
- Allows null values.
- Implements List and Deque.
- Not synchronized.
- Does not provide constant-time indexed access.

## Important Methods

| Method | Description |
|---|---|
| addFirst() | Adds at beginning |
| addLast() | Adds at end |
| removeFirst() | Removes first element |
| removeLast() | Removes last element |
| getFirst() | Returns first element |
| getLast() | Returns last element |

## Time Complexity

| Operation | Complexity |
|---|---|
| addFirst() | O(1) |
| addLast() | O(1) |
| removeFirst() | O(1) |
| removeLast() | O(1) |
| get(index) | O(n) |
| Search | O(n) |

**Important Points**

- No shifting of elements is needed during insertion or deletion.
- Indexed access requires traversal.
- Uses extra memory for node references.
- Useful for operations at both ends.

---

# 5. Vector and Stack

## Vector

Vector is a dynamic-array implementation of List.

### Features

- Maintains insertion order.
- Allows duplicates and null values.
- Methods are synchronized.
- Automatically increases capacity.

### Capacity

- Default capacity is generally 10.
- By default, capacity commonly doubles when full.
- Custom capacity increment can change growth behavior.

## Stack

Stack is a legacy class that extends Vector.

It follows **LIFO (Last In, First Out)**.

### Stack Operations

| Method | Description |
|---|---|
| push() | Inserts an element |
| pop() | Removes and returns top element |
| peek() | Returns top element |
| empty() | Checks whether stack is empty |
| search() | Searches element from top |

### Example

```java
Stack<Integer> stack = new Stack<>();

stack.push(10);
stack.push(20);
stack.push(30);

System.out.println(stack.peek());
System.out.println(stack.pop());
```

### Output

```text
30
30
```

## Time Complexity

| Operation | Complexity |
|---|---|
| push() | O(1) amortized |
| pop() | O(1) |
| peek() | O(1) |
| search() | O(n) |

**Important Points**

- Stack extends Vector.
- Stack follows LIFO.
- search() returns a 1-based position from the top.
- ArrayDeque is generally preferred for modern stack operations.
- Synchronized individual methods do not make a multi-operation sequence automatically atomic.

---

# 6. Comparing List Implementations

Java provides different List implementations. Each has different internal structures and performance characteristics.

## Comparison

| Feature | ArrayList | LinkedList | Vector | Stack |
|---|---|---|---|---|
| Internal Structure | Dynamic Array | Doubly Linked List | Dynamic Array | Vector |
| Insertion Order | Yes | Yes | Yes | Yes |
| Duplicates | Yes | Yes | Yes | Yes |
| Null | Yes | Yes | Yes | Yes |
| Random Access | Fast | Slow | Fast | Fast |
| Synchronization | No | No | Yes | Yes |

## Choosing the Right List

- **ArrayList:** Frequent indexed access.
- **LinkedList:** Frequent operations at both ends.
- **Vector:** Legacy synchronized List requirements.
- **Stack:** Legacy LIFO operations. Prefer ArrayDeque in modern code.

## Important Time Complexities

| Operation | ArrayList | LinkedList |
|---|---|---|
| get(index) | O(1) | O(n) |
| Add at end | Amortized O(1) | O(1) |
| Add at beginning | O(n) | O(1) |
| Remove first | O(n) | O(1) |
| Search | O(n) | O(n) |

**Important:** LinkedList is not automatically faster for insertions. Finding the insertion position by index still takes O(n).

---

# 7. Set Interface Fundamentals

## What is Set?

Set is an interface in the Collection Framework that stores unique elements.

It does not allow duplicate elements.

## Set Hierarchy

```text
Collection
   |
   Set
   |
   |------ HashSet
   |------ LinkedHashSet
   |------ SortedSet
              |
           NavigableSet
              |
            TreeSet
```

## Set Implementations

| Implementation | Ordering | Average Performance |
|---|---|---|
| HashSet | No guaranteed order | O(1) |
| LinkedHashSet | Insertion order | O(1) |
| TreeSet | Sorted order | O(log n) |

## Important Methods

| Method | Description |
|---|---|
| add() | Adds an element |
| remove() | Removes an element |
| contains() | Checks existence |
| size() | Returns size |
| isEmpty() | Checks emptiness |
| clear() | Removes all elements |

## Example

```java
Set<Integer> nums = new HashSet<>();

System.out.println(nums.add(10));
System.out.println(nums.add(20));
System.out.println(nums.add(10));
```

### Output

```text
true
true
false
```

## Important Points

- Set does not support index-based access.
- HashSet and LinkedHashSet allow one null.
- TreeSet generally does not allow null with natural ordering.
- HashSet and LinkedHashSet use hashCode() and equals().
- TreeSet uses comparison to determine ordering and uniqueness.

---

# 8. HashSet

## What is HashSet?

HashSet is a class that implements the Set interface.

It stores unique elements and does not guarantee insertion or sorted order.

## Features

- Does not allow duplicates.
- Allows one null element.
- Does not maintain insertion order.
- Average O(1) add(), remove() and contains().
- Not synchronized.

## Internal Working

HashSet internally uses a HashMap.

When an element is added:

1. Its hashCode() is calculated.
2. The hash helps identify a bucket.
3. The element is stored internally as a HashMap key.
4. A common dummy object is stored as the associated value.
5. If a collision occurs, equality is checked.

## Example

```java
HashSet<Integer> nums = new HashSet<>();

nums.add(10);
nums.add(20);
nums.add(10);

System.out.println(nums);
```

### Output

```text
[20, 10]
```

The exact order is not guaranteed.

## hashCode() and equals()

- hashCode() helps identify the bucket.
- equals() checks logical equality.
- Equal objects must have equal hash codes.
- Different objects can have the same hash code.

**Important:** Incorrectly overriding hashCode() and equals() can cause unexpected behavior in HashSet.

---

# 9. LinkedHashSet

## What is LinkedHashSet?

LinkedHashSet is a Set implementation that maintains insertion order.

## Features

- Does not allow duplicates.
- Maintains insertion order.
- Allows one null.
- Average O(1) basic operations.
- Requires more memory than HashSet.

## Internal Working

LinkedHashSet uses a hash table along with linked ordering information to maintain insertion order.

## Example

```java
LinkedHashSet<Integer> nums = new LinkedHashSet<>();

nums.add(30);
nums.add(10);
nums.add(20);
nums.add(10);

System.out.println(nums);
```

### Output

```text
[30, 10, 20]
```

## HashSet vs LinkedHashSet

| Feature | HashSet | LinkedHashSet |
|---|---|---|
| Ordering | No guarantee | Insertion order |
| Duplicates | Not allowed | Not allowed |
| Null | One allowed | One allowed |
| Average Operations | O(1) | O(1) |
| Memory | Generally less | Generally more |

**Important:** Choose LinkedHashSet when uniqueness and predictable insertion order are both required.

---

# 10. TreeSet

## What is TreeSet?

TreeSet is a sorted Set implementation that implements NavigableSet.

## Features

- Stores unique elements.
- Maintains sorted order.
- Basic operations take O(log n).
- Uses natural ordering or Comparator.
- Natural ordering generally does not allow null.

## Internal Working

TreeSet internally uses a TreeMap.

TreeMap is based on a Red-Black Tree.

## Example

```java
TreeSet<Integer> nums = new TreeSet<>();

nums.add(30);
nums.add(10);
nums.add(20);
nums.add(10);

System.out.println(nums);
```

### Output

```text
[10, 20, 30]
```

## Important Methods

| Method | Description |
|---|---|
| first() | Returns smallest element |
| last() | Returns largest element |
| lower() | Returns strictly smaller element |
| floor() | Returns smaller or equal element |
| ceiling() | Returns greater or equal element |
| higher() | Returns strictly greater element |
| descendingSet() | Returns reverse-order view |

## Important Points

- TreeSet uses natural ordering or a Comparator.
- Elements must be mutually comparable when natural ordering is used.
- TreeSet determines uniqueness through comparison.
- If compareTo() or Comparator returns zero, elements are treated as equivalent for the Set.

---

# 11. SortedSet and NavigableSet

## SortedSet

SortedSet is an interface that extends Set.

It stores unique elements in sorted order.

### Important Methods

| Method | Description |
|---|---|
| first() | Returns the smallest element |
| last() | Returns the largest element |
| headSet(toElement) | Returns elements smaller than the given element |
| tailSet(fromElement) | Returns elements greater than or equal to the given element |
| subSet(from, to) | Returns elements from the starting element (inclusive) to the ending element (exclusive) |
| comparator() | Returns the Comparator or null for natural ordering |

## Example

```java
TreeSet<Integer> nums = new TreeSet<>();

nums.add(10);
nums.add(20);
nums.add(30);
nums.add(40);
nums.add(50);

System.out.println(nums.headSet(30));
System.out.println(nums.tailSet(30));
System.out.println(nums.subSet(20, 40));
```

### Output

```text
[10, 20]
[30, 40, 50]
[20, 30]
```

## NavigableSet

NavigableSet extends SortedSet and provides navigation methods to find elements relative to a given value.

### Important Methods

| Method | Description |
|---|---|
| lower(e) | Greatest element strictly less than e |
| floor(e) | Greatest element less than or equal to e |
| ceiling(e) | Smallest element greater than or equal to e |
| higher(e) | Smallest element strictly greater than e |
| pollFirst() | Retrieves and removes the first element |
| pollLast() | Retrieves and removes the last element |
| descendingSet() | Returns a reverse-order view |

## Example

```java
TreeSet<Integer> nums = new TreeSet<>();

nums.add(10);
nums.add(20);
nums.add(30);
nums.add(40);
nums.add(50);

System.out.println(nums.lower(30));
System.out.println(nums.floor(30));
System.out.println(nums.ceiling(30));
System.out.println(nums.higher(30));
```

### Output

```text
20
30
30
40
```

**Important:** Range methods generally return backed views. Changes to the view can affect the original set.

---

# 12. Queue Interface

## What is Queue?

Queue is an interface in the Java Collection Framework that generally follows the FIFO (First In, First Out) principle.

The element inserted first is generally removed first.

## Queue Hierarchy

```text
Collection
    |
   Queue
    |
    |------ PriorityQueue
    |
    |------ Deque
               |
           ArrayDeque
```

## Important Queue Methods

Queue provides two groups of methods for insertion, removal and examination.

| Operation | Throws Exception | Returns Special Value |
|---|---|---|
| Insert | add(e) | offer(e) |
| Remove | remove() | poll() |
| Examine | element() | peek() |

### Method Explanation

- add(): Inserts an element. Throws an exception if insertion fails.
- offer(): Inserts an element. Returns false if insertion fails.
- remove(): Removes and returns the head. Throws an exception if empty.
- poll(): Removes and returns the head. Returns null if empty.
- element(): Returns the head without removing it. Throws an exception if empty.
- peek(): Returns the head without removing it. Returns null if empty.

## Example

```java
Queue<Integer> queue = new LinkedList<>();

queue.offer(10);
queue.offer(20);
queue.offer(30);

System.out.println(queue.peek());
System.out.println(queue.poll());
System.out.println(queue);
```

### Output

```text
10
10
[20, 30]
```

**Important:** Queue implementations differ in their ordering rules. A PriorityQueue, for example, does not follow insertion-order FIFO removal.

---

# 13. PriorityQueue

## What is PriorityQueue?

PriorityQueue is a Queue implementation in which elements are processed according to priority rather than insertion order.

By default, Java PriorityQueue uses a Min-Heap.

The smallest element has the highest priority.

## Features

- Allows duplicate elements.
- Does not allow null elements.
- Default ordering is natural ascending order.
- Can use a custom Comparator.
- Not synchronized.
- Insertion and removal take O(log n).
- Accessing the head using peek() takes O(1).

## Internal Working

PriorityQueue uses a binary heap, commonly represented internally using an array.

In a Min-Heap:

- The parent is smaller than or equal to its children.
- The smallest element stays at the root.
- poll() removes the root and restores the heap structure.

## Example

```java
PriorityQueue<Integer> queue = new PriorityQueue<>();

queue.offer(40);
queue.offer(10);
queue.offer(30);
queue.offer(20);

System.out.println(queue.peek());

while (!queue.isEmpty()) {
    System.out.println(queue.poll());
}
```

### Output

```text
10
10
20
30
40
```

## Max-Heap Using Comparator

```java
PriorityQueue<Integer> queue =
    new PriorityQueue<>(Comparator.reverseOrder());

queue.offer(10);
queue.offer(30);
queue.offer(20);

while (!queue.isEmpty()) {
    System.out.println(queue.poll());
}
```

### Output

```text
30
20
10
```

## Time Complexity

| Operation | Complexity |
|---|---|
| offer() | O(log n) |
| poll() | O(log n) |
| peek() | O(1) |
| contains() | O(n) |
| remove(Object) | O(n) |

**Important:** Iterating over a PriorityQueue does not guarantee sorted order. Repeatedly calling poll() retrieves elements according to priority.

---

# 14. Deque and ArrayDeque

## What is Deque?

Deque stands for Double-Ended Queue.

It allows insertion and removal from both ends.

It can be used as:

- A Queue (FIFO).
- A Stack (LIFO).

## Deque Interface Methods

| Operation | Front | Rear |
|---|---|---|
| Insert | addFirst() | addLast() |
| Remove | removeFirst() | removeLast() |
| Examine | getFirst() | getLast() |

Deque also provides special-value methods:

- offerFirst()
- offerLast()
- pollFirst()
- pollLast()
- peekFirst()
- peekLast()

## What is ArrayDeque?

ArrayDeque is a resizable-array implementation of the Deque interface.

## Features

- Supports insertion and removal at both ends.
- Does not allow null elements.
- Not synchronized.
- Usually provides amortized O(1) operations at both ends.
- Can be used as a stack or queue.

## Example: ArrayDeque as Queue

```java
ArrayDeque<Integer> queue = new ArrayDeque<>();

queue.offerLast(10);
queue.offerLast(20);
queue.offerLast(30);

System.out.println(queue.pollFirst());
System.out.println(queue);
```

### Output

```text
10
[20, 30]
```

## Example: ArrayDeque as Stack

```java
ArrayDeque<Integer> stack = new ArrayDeque<>();

stack.push(10);
stack.push(20);
stack.push(30);

System.out.println(stack.pop());
System.out.println(stack.peek());
```

### Output

```text
30
20
```

## ArrayDeque vs Stack

| Feature | ArrayDeque | Stack |
|---|---|---|
| Internal Structure | Resizable Array | Extends Vector |
| Synchronization | No | Yes, inherited synchronized methods |
| Stack Operations | Yes | Yes |
| Performance | Generally preferred | Legacy class |
| Null | Not allowed | Allowed |

**Important:** ArrayDeque is generally preferred over the legacy Stack class for single-threaded stack operations.

---

# 15. Map Interface

## What is Map?

Map is an interface in Java that stores data in key-value pairs.

Each key must be unique, but values can be duplicated.

**Important:** Map does not extend the Collection interface.

## Map Hierarchy

```text
Map
 |
 |------ HashMap
 |------ LinkedHashMap
 |------ SortedMap
 |          |
 |      NavigableMap
 |          |
 |        TreeMap
 |
 |------ WeakHashMap
 |------ IdentityHashMap
 |------ EnumMap
```

## Features

- Stores data as key-value pairs.
- Keys must be unique.
- Duplicate values are allowed.
- A key maps to at most one value.
- Different Map implementations have different ordering and null-handling rules.

## Important Map Methods

| Method | Description |
|---|---|
| put(key, value) | Adds or updates a mapping |
| get(key) | Returns the value for a key |
| remove(key) | Removes a mapping |
| containsKey(key) | Checks whether a key exists |
| containsValue(value) | Checks whether a value exists |
| keySet() | Returns the set of keys |
| values() | Returns the collection of values |
| entrySet() | Returns the set of key-value entries |
| size() | Returns the number of mappings |
| isEmpty() | Checks whether the Map is empty |
| putIfAbsent(key, value) | Adds mapping if key is absent or mapped to null |
| getOrDefault(key, defaultValue) | Returns a default value if the key is not mapped |

## Example

```java
HashMap<Integer, String> students = new HashMap<>();

students.put(101, "Aman");
students.put(102, "Riya");
students.put(103, "Rahul");

System.out.println(students.get(102));
System.out.println(students.containsKey(101));
System.out.println(students.size());
```

### Output

```text
Riya
true
3
```

## Important Points

- Adding an existing key replaces its previous value.
- Multiple keys can have the same value.
- Map implementations differ in ordering, synchronization and null handling.
- HashMap allows one null key and multiple null values.
- TreeMap sorts keys according to natural ordering or a Comparator.

**Important:** Use entrySet() when iterating over both keys and values.

---

# 16. HashMap

## What is HashMap?

HashMap is a Map implementation that stores data in key-value pairs.

It uses hashing to store and retrieve elements efficiently.

## Features

- Stores key-value pairs.
- Does not allow duplicate keys.
- Allows duplicate values.
- Allows one null key.
- Allows multiple null values.
- Does not guarantee insertion order.
- Not synchronized.
- Average O(1) insertion, deletion and retrieval.

## Internal Working

HashMap internally uses an array of buckets.

When a key-value pair is inserted:

1. HashMap calculates the key's hashCode().
2. It uses the hash to determine a bucket.
3. The key-value pair is stored in that bucket.
4. If multiple keys map to the same bucket, a collision occurs.
5. HashMap uses equals() to identify an existing key.

## Example

```java
HashMap<Integer, String> students = new HashMap<>();

students.put(101, "Aman");
students.put(102, "Riya");
students.put(103, "Rahul");

System.out.println(students.get(102));

students.put(102, "Priya");

System.out.println(students.get(102));
```

### Output

```text
Riya
Priya
```

## Important Methods

| Method | Description |
|---|---|
| put() | Inserts or updates a mapping |
| get() | Retrieves a value |
| remove() | Removes a mapping |
| containsKey() | Checks for a key |
| containsValue() | Checks for a value |
| putIfAbsent() | Adds a mapping if applicable |
| getOrDefault() | Returns a default value when no mapping exists |
| replace() | Replaces a value |
| computeIfAbsent() | Computes and inserts a value when applicable |

## Time Complexity

| Operation | Average | Worst Case |
|---|---|---|
| put() | O(1) | O(n) |
| get() | O(1) | O(n) |
| remove() | O(1) | O(n) |
| containsKey() | O(1) | O(n) |

**Important:** HashMap is not thread-safe. Use an appropriate concurrent Map when multiple threads need shared access.

---

# 17. LinkedHashMap

## What is LinkedHashMap?

LinkedHashMap is a HashMap-based Map implementation that maintains a predictable iteration order.

By default, it maintains insertion order.

## Features

- Stores key-value pairs.
- Does not allow duplicate keys.
- Allows duplicate values.
- Allows one null key and multiple null values.
- Maintains insertion order by default.
- Average O(1) basic operations.
- Not synchronized.

## Internal Working

LinkedHashMap combines hashing with linked ordering information.

Each entry participates in the hash table and in a linked sequence that maintains iteration order.

## Example

```java
LinkedHashMap<Integer, String> students = new LinkedHashMap<>();

students.put(103, "Rahul");
students.put(101, "Aman");
students.put(102, "Riya");

System.out.println(students);
```

### Output

```text
{103=Rahul, 101=Aman, 102=Riya}
```

## Access-Order LinkedHashMap

LinkedHashMap can also maintain access order instead of insertion order.

```java
LinkedHashMap<Integer, String> map =
    new LinkedHashMap<>(16, 0.75f, true);

map.put(1, "A");
map.put(2, "B");
map.put(3, "C");

map.get(1);

System.out.println(map.keySet());
```

### Output

```text
[2, 3, 1]
```

Accessing key 1 moves it to the end of the access-order sequence.

## HashMap vs LinkedHashMap

| Feature | HashMap | LinkedHashMap |
|---|---|---|
| Ordering | No guarantee | Insertion or access order |
| Null Key | One | One |
| Null Values | Multiple | Multiple |
| Average Operations | O(1) | O(1) |
| Memory | Generally less | Generally more |

**Use LinkedHashMap when predictable iteration order is required.**

---

# 18. TreeMap

## What is TreeMap?

TreeMap is a Map implementation that stores keys in sorted order.

It implements NavigableMap.

## Features

- Stores key-value pairs.
- Does not allow duplicate keys.
- Allows duplicate values.
- Maintains sorted key order.
- Uses natural ordering or a Comparator.
- Basic operations take O(log n).
- Natural ordering generally does not allow null keys.
- Allows null values.
- Not synchronized.

## Internal Working

TreeMap internally uses a Red-Black Tree.

It maintains sorted keys while inserting, retrieving and deleting mappings.

## Example

```java
TreeMap<Integer, String> students = new TreeMap<>();

students.put(103, "Rahul");
students.put(101, "Aman");
students.put(102, "Riya");

System.out.println(students);
```

### Output

```text
{101=Aman, 102=Riya, 103=Rahul}
```

## Important Methods

| Method | Description |
|---|---|
| firstKey() | Returns the smallest key |
| lastKey() | Returns the largest key |
| lowerKey() | Greatest key strictly less than the given key |
| floorKey() | Greatest key less than or equal to the given key |
| ceilingKey() | Smallest key greater than or equal to the given key |
| higherKey() | Smallest key strictly greater than the given key |
| pollFirstEntry() | Removes and returns the first entry |
| pollLastEntry() | Removes and returns the last entry |
| descendingMap() | Returns a reverse-order view |

## HashMap vs TreeMap

| Feature | HashMap | TreeMap |
|---|---|---|
| Ordering | No guarantee | Sorted keys |
| Internal Structure | Hash Table | Red-Black Tree |
| Average Basic Operations | O(1) | O(log n) |
| Null Key | One allowed | Generally not allowed with natural ordering |
| Null Values | Allowed | Allowed |

**Use TreeMap when sorted key order or navigation operations are required.**

---

# 19. WeakHashMap

## What is WeakHashMap?

WeakHashMap is a Map implementation in which keys are held using weak references.

An entry can be removed automatically when its key is no longer strongly reachable elsewhere and garbage collection processes it.

## Features

- Stores key-value pairs.
- Uses weak references for keys.
- Allows one null key.
- Allows null values.
- Does not guarantee iteration order.
- Not synchronized.
- Entries may disappear after garbage collection.

## Internal Working

Normally, a regular HashMap strongly references its keys.

WeakHashMap uses weak references for keys.

When a key is no longer strongly reachable elsewhere, it becomes eligible for garbage collection.

After garbage collection processes that key, the corresponding entry can be removed from the map.

## Example

```java
import java.util.WeakHashMap;

class Student {
    String name;

    Student(String name) {
        this.name = name;
    }

    public String toString() {
        return name;
    }
}

class Main {
    public static void main(String[] args) {

        WeakHashMap<Student, Integer> map =
            new WeakHashMap<>();

        Student student = new Student("Aman");

        map.put(student, 101);

        System.out.println(map.size());

        student = null;

        System.gc();
    }
}
```

**Important:** The exact output after `System.gc()` is not guaranteed. Garbage collection is requested, not guaranteed to happen immediately.

## HashMap vs WeakHashMap

| Feature | HashMap | WeakHashMap |
|---|---|---|
| Key References | Strong | Weak |
| Automatic Key-Based Removal | No | Possible after GC |
| Ordering | No guarantee | No guarantee |
| Typical Use | General-purpose storage | Certain memory-sensitive caches |

**Important:** WeakHashMap is not a guaranteed cache solution. Its entries can disappear unexpectedly from the application's perspective.

---

# 20. IdentityHashMap

## What is IdentityHashMap?

IdentityHashMap is a Map implementation that compares keys using reference equality (`==`) instead of logical equality (`equals()`).

## Features

- Stores key-value pairs.
- Uses reference identity for keys.
- Two different objects can be separate keys even if equals() returns true.
- Allows null keys and null values.
- Does not guarantee iteration order.
- Not synchronized.

## Internal Working

A regular HashMap uses:

- hashCode() to help locate a bucket.
- equals() to compare keys logically.

IdentityHashMap uses:

- System.identityHashCode() for identity-based hashing.
- `==` to compare key references.

## Example

```java
import java.util.IdentityHashMap;

class Main {
    public static void main(String[] args) {

        IdentityHashMap<String, Integer> map =
            new IdentityHashMap<>();

        String a = new String("Java");
        String b = new String("Java");

        map.put(a, 10);
        map.put(b, 20);

        System.out.println(map.size());
        System.out.println(map.get(a));
        System.out.println(map.get(b));
    }
}
```

### Output

```text
2
10
20
```

Both strings contain the same text, but they are different objects.

Therefore, IdentityHashMap treats them as separate keys.

## HashMap vs IdentityHashMap

| Feature | HashMap | IdentityHashMap |
|---|---|---|
| Key Comparison | equals() | == |
| Hashing | hashCode() | identity-based hash |
| Logical Equality | Considered | Not used |
| Main Use | General-purpose Map | Reference-identity-based operations |

**Use IdentityHashMap only when reference identity is specifically required. It is not a general replacement for HashMap.**

---

# 21. EnumMap

## What is EnumMap?

EnumMap is a specialized Map implementation designed specifically for enum keys.

It stores keys in the order in which their constants are declared in the enum.

## Features

- Keys must belong to a single enum type.
- Does not allow null keys.
- Allows null values.
- Maintains enum declaration order.
- Not synchronized.
- Generally provides very efficient operations.

## Internal Working

EnumMap uses an array-based representation internally.

Since enum constants have a fixed set of possible values, EnumMap can use their ordinal positions for efficient storage and lookup.

## Example

```java
import java.util.EnumMap;

enum Day {
    MONDAY, TUESDAY, WEDNESDAY
}

class Main {
    public static void main(String[] args) {

        EnumMap<Day, String> schedule =
            new EnumMap<>(Day.class);

        schedule.put(Day.MONDAY, "Java");
        schedule.put(Day.WEDNESDAY, "DSA");
        schedule.put(Day.TUESDAY, "DBMS");

        System.out.println(schedule);
    }
}
```

### Output

```text
{MONDAY=Java, TUESDAY=DBMS, WEDNESDAY=DSA}
```

## HashMap vs EnumMap

| Feature | HashMap | EnumMap |
|---|---|---|
| Key Type | Any suitable object | Enum keys only |
| Ordering | No guarantee | Enum declaration order |
| Null Key | One allowed | Not allowed |
| Internal Structure | Hash Table | Array-based |
| Use | General-purpose Map | Enum-based mappings |

**Use EnumMap when all keys belong to one enum type.**

---

# 22. SortedMap and NavigableMap

## SortedMap

SortedMap is an interface that extends Map.

It maintains keys in sorted order.

Keys are sorted using natural ordering or a Comparator.

### Important Methods

| Method | Description |
|---|---|
| firstKey() | Returns the smallest key |
| lastKey() | Returns the largest key |
| headMap(toKey) | Returns mappings with keys smaller than toKey |
| tailMap(fromKey) | Returns mappings with keys greater than or equal to fromKey |
| subMap(fromKey, toKey) | Returns mappings from fromKey (inclusive) to toKey (exclusive) |
| comparator() | Returns the Comparator or null for natural ordering |

## NavigableMap

NavigableMap extends SortedMap.

It provides navigation methods to find keys relative to a given key.

### Important Methods

| Method | Description |
|---|---|
| lowerKey(key) | Greatest key strictly less than the given key |
| floorKey(key) | Greatest key less than or equal to the given key |
| ceilingKey(key) | Smallest key greater than or equal to the given key |
| higherKey(key) | Smallest key strictly greater than the given key |
| firstEntry() | Returns the first entry |
| lastEntry() | Returns the last entry |
| pollFirstEntry() | Removes and returns the first entry |
| pollLastEntry() | Removes and returns the last entry |
| descendingMap() | Returns a reverse-order view |

## Example

```java
TreeMap<Integer, String> map = new TreeMap<>();

map.put(10, "A");
map.put(20, "B");
map.put(30, "C");
map.put(40, "D");
map.put(50, "E");

System.out.println(map.lowerKey(30));
System.out.println(map.floorKey(30));
System.out.println(map.ceilingKey(30));
System.out.println(map.higherKey(30));
```

### Output

```text
20
30
30
40
```

**Important:** Range methods generally return backed views. Changes to those views can affect the original map.

---

# 23. HashMap Internal Working

Understanding HashMap internals is important for Java interviews.

## 1. Internal Data Structure

HashMap uses an array of buckets.

Each bucket can contain one or more entries.

An entry stores:

- Hash
- Key
- Value
- Reference to the next entry when using a linked chain

## 2. How put() Works

When we execute:

```java
map.put("Java", 100);
```

HashMap performs these general steps:

1. Calculates the key's hashCode().
2. Applies internal hash spreading.
3. Calculates the bucket index.
4. Checks whether the bucket is empty.
5. If empty, inserts the entry.
6. If occupied, checks existing entries for a matching key.
7. Updates the value if the key already exists.
8. Otherwise, handles the collision by adding another entry.

## 3. How get() Works

When we execute:

```java
map.get("Java");
```

HashMap:

1. Calculates the key's hash.
2. Finds the corresponding bucket.
3. Checks the entries in that bucket.
4. Compares hashes and keys.
5. Returns the matching value.

## 4. Collision

A collision occurs when different keys map to the same bucket.

Different keys can have the same hash code or produce the same bucket index.

HashMap handles collisions using linked nodes and, under certain conditions, tree nodes.

## 5. Role of hashCode() and equals()

### hashCode()

Helps determine where an object should be stored.

### equals()

Checks whether two keys are logically equal.

### Important Contract

- If two objects are equal according to equals(), they must have the same hash code.
- Objects with the same hash code do not necessarily have to be equal.
- If equals() is overridden, hashCode() should also be overridden consistently.

## 6. Java 8 Treeification

In common OpenJDK implementations, a heavily populated bucket can be converted from a linked structure into a Red-Black Tree.

Common implementation thresholds:

| Constant | Value |
|---|---:|
| TREEIFY_THRESHOLD | 8 |
| UNTREEIFY_THRESHOLD | 6 |
| MIN_TREEIFY_CAPACITY | 64 |

These are implementation details, not universal guarantees of the Map interface.

Treeification can improve lookup performance in heavily collided buckets.

**Important:** HashMap's internal behavior depends on the key's hash and equality implementation. Mutable keys can cause lookup problems if fields used by hashCode() or equals() change after insertion.

---

# 24. HashMap Load Factor and Rehashing

## What is Capacity?

Capacity is the number of buckets available in the HashMap's internal table.

In common OpenJDK implementations, the default initial capacity is 16 when the table is first allocated.

## What is Load Factor?

Load factor determines how full the HashMap can become before resizing is triggered.

The default load factor is 0.75.

## Threshold Formula

```text
Threshold = Capacity × Load Factor
```

### Example

```text
Capacity = 16
Load Factor = 0.75

Threshold = 16 × 0.75

Threshold = 12
```

When the number of entries exceeds the threshold, HashMap resizes its internal table.

## What is Rehashing?

Rehashing refers to redistributing existing entries when the table is resized.

General steps:

1. A resize is triggered.
2. A larger table is allocated.
3. Existing entries are redistributed into the new table.
4. HashMap continues storing new entries.

In common implementations, the capacity generally doubles during a resize.

## Example

```text
Initial Capacity = 16
Load Factor = 0.75
Threshold = 12

After resizing:

New Capacity = 32
New Threshold = 24
```

## Impact of Load Factor

| Load Factor | Effect |
|---|---|
| Lower | More buckets, potentially fewer collisions, more memory |
| Higher | Fewer buckets, potentially more collisions, less table memory |

**Important:** A lower load factor does not automatically make every application faster. Memory usage and workload both matter.

---

# 25. TreeMap Internal Working and Red-Black Tree

## What is Red-Black Tree?

A Red-Black Tree is a self-balancing Binary Search Tree.

TreeMap uses a Red-Black Tree to maintain keys in sorted order.

## Why Does TreeMap Use It?

A normal Binary Search Tree can become unbalanced.

For example, inserting sorted values into a basic Binary Search Tree can create a structure similar to a linked list.

This can make operations take O(n).

A Red-Black Tree maintains balance so that basic operations remain O(log n).

## Red-Black Tree Properties

1. Every node is either red or black.
2. The root is black.
3. All null leaves are considered black.
4. A red node cannot have a red child.
5. Every path from a node to its descendant null leaves has the same number of black nodes.

## How TreeMap Works

When a new key-value pair is inserted:

1. The key is compared with existing keys.
2. The appropriate position is found using Binary Search Tree ordering.
3. A new node is inserted.
4. Red-Black Tree balancing rules are restored when necessary.
5. The map maintains sorted key order.

## TreeMap Time Complexity

| Operation | Complexity |
|---|---|
| put() | O(log n) |
| get() | O(log n) |
| remove() | O(log n) |
| containsKey() | O(log n) |
| firstKey() | O(log n) |
| lastKey() | O(log n) |

## Important Points

- TreeMap stores keys in sorted order.
- It uses a Red-Black Tree internally.
- It supports natural ordering and custom Comparator.
- It implements NavigableMap.
- Keys that compare as zero are treated as the same key for map purposes.

**Interview Point:** HashMap is generally preferred for fast average-case key lookup, while TreeMap is useful when sorted keys and navigation operations are required.

---

# 26. Comparable vs Comparator

Java provides Comparable and Comparator interfaces to define custom sorting logic.

## Comparable

Comparable is an interface used to define the natural ordering of objects.

It belongs to `java.lang`.

### Important Method

```java
int compareTo(T obj);
```

### Example

```java
import java.util.*;

class Student implements Comparable<Student> {

    int marks;

    Student(int marks) {
        this.marks = marks;
    }

    public int compareTo(Student other) {
        return this.marks - other.marks;
    }

    public String toString() {
        return String.valueOf(marks);
    }
}

class Main {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(80));
        students.add(new Student(60));
        students.add(new Student(90));

        Collections.sort(students);

        System.out.println(students);
    }
}
```

### Output

```text
[60, 80, 90]
```

## Comparator

Comparator is an interface used to define custom sorting logic separately from the class.

It belongs to `java.util`.

### Important Method

```java
int compare(T obj1, T obj2);
```

### Example

```java
import java.util.*;

class Student {

    int marks;

    Student(int marks) {
        this.marks = marks;
    }

    public String toString() {
        return String.valueOf(marks);
    }
}

class Main {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(80));
        students.add(new Student(60));
        students.add(new Student(90));

        Comparator<Student> comparator =
            (a, b) -> Integer.compare(b.marks, a.marks);

        students.sort(comparator);

        System.out.println(students);
    }
}
```

### Output

```text
[90, 80, 60]
```

## Comparable vs Comparator

| Feature | Comparable | Comparator |
|---|---|---|
| Package | java.lang | java.util |
| Method | compareTo() | compare() |
| Sorting | Natural ordering | Custom ordering |
| Implementation | Inside the class | Separate class or lambda |
| Number of Sorting Strategies | Generally one natural order | Multiple strategies possible |

## Important Points

- Comparable defines the natural ordering of objects.
- Comparator defines external or custom ordering.
- Integer.compare() is safer than subtracting values because subtraction can overflow.
- Comparator can be created using lambda expressions.
- TreeSet and TreeMap can use Comparator for custom ordering.

---

# 27. Fail-Fast vs Weakly Consistent Iterators

## What is Fail-Fast Iterator?

A fail-fast iterator detects certain structural modifications to a collection while iteration is in progress.

It generally throws ConcurrentModificationException.

### Example

```java
import java.util.*;

class Main {
    public static void main(String[] args) {

        ArrayList<Integer> nums = new ArrayList<>();

        nums.add(10);
        nums.add(20);
        nums.add(30);

        Iterator<Integer> iterator = nums.iterator();

        while (iterator.hasNext()) {

            Integer value = iterator.next();

            if (value == 20) {
                nums.add(40);
            }
        }
    }
}
```

### Possible Output

```text
ConcurrentModificationException
```

The exception is expected in this example with ArrayList's fail-fast iterator, but fail-fast behavior is best-effort and must not be used as a thread-safety guarantee.

## Safe Modification Using Iterator

```java
import java.util.*;

class Main {
    public static void main(String[] args) {

        ArrayList<Integer> nums = new ArrayList<>();

        nums.add(10);
        nums.add(20);
        nums.add(30);

        Iterator<Integer> iterator = nums.iterator();

        while (iterator.hasNext()) {

            Integer value = iterator.next();

            if (value == 20) {
                iterator.remove();
            }
        }

        System.out.println(nums);
    }
}
```

### Output

```text
[10, 30]
```

## What is Weakly Consistent Iterator?

Weakly consistent iterators are designed for concurrent collections.

They do not generally throw ConcurrentModificationException when the collection is modified during iteration.

They may reflect some modifications made during iteration, but they do not guarantee a snapshot.

### Example

```java
import java.util.concurrent.*;

class Main {
    public static void main(String[] args) {

        ConcurrentHashMap<Integer, String> map =
            new ConcurrentHashMap<>();

        map.put(1, "Java");
        map.put(2, "Python");

        for (Integer key : map.keySet()) {

            map.put(3, "C++");
        }

        System.out.println(map);
    }
}
```

The map contains all three mappings after the loop.

The iterator does not guarantee whether it will observe the newly added mapping during that same iteration.

## Fail-Fast vs Weakly Consistent

| Feature | Fail-Fast | Weakly Consistent |
|---|---|---|
| Concurrent Modification | May throw exception | Generally does not throw |
| Snapshot | No | No |
| Modification During Iteration | Restricted | Supported according to implementation |
| Example | ArrayList iterator | ConcurrentHashMap iterator |

## Important Points

- Fail-fast behavior is best-effort.
- ConcurrentModificationException is not a synchronization mechanism.
- Use Iterator.remove() for supported iterator-based removal.
- Concurrent collections provide iteration behavior suitable for concurrent access.

---

# 28. ConcurrentHashMap

## What is ConcurrentHashMap?

ConcurrentHashMap is a thread-safe Map implementation designed for concurrent access by multiple threads.

It belongs to `java.util.concurrent`.

## Features

- Stores key-value pairs.
- Does not allow null keys.
- Does not allow null values.
- Supports concurrent reads and updates.
- Does not guarantee iteration order.
- Provides weakly consistent iterators.
- Generally provides efficient concurrent access.

## Internal Working

Modern Java implementations use techniques such as:

- CAS (Compare-And-Set).
- Synchronization on individual bins when necessary.
- Volatile reads and updates.

Unlike older Java implementations, modern ConcurrentHashMap does not use a fixed array of lock segments.

## Example

```java
import java.util.concurrent.*;

class Main {
    public static void main(String[] args) {

        ConcurrentHashMap<Integer, String> map =
            new ConcurrentHashMap<>();

        map.put(1, "Java");
        map.put(2, "Python");

        System.out.println(map.get(1));

        map.putIfAbsent(3, "C++");

        System.out.println(map);
    }
}
```

### Output

```text
Java
{1=Java, 2=Python, 3=C++}
```

The displayed map order is not guaranteed.

## Important Methods

| Method | Description |
|---|---|
| putIfAbsent() | Inserts only when the key is absent |
| computeIfAbsent() | Computes a value when the key is absent |
| computeIfPresent() | Computes a new value when the key is present |
| compute() | Computes a mapping |
| merge() | Combines an existing value with a new value |
| replace() | Replaces a mapping |

## HashMap vs ConcurrentHashMap

| Feature | HashMap | ConcurrentHashMap |
|---|---|---|
| Thread Safety | No | Yes |
| Null Key | One allowed | Not allowed |
| Null Values | Allowed | Not allowed |
| Concurrent Access | Not designed for it | Designed for it |
| Iterator | Fail-fast behavior | Weakly consistent |

## Important Points

- ConcurrentHashMap is useful when multiple threads access and modify a shared Map.
- Individual operations are thread-safe.
- Compound operations should use suitable atomic methods such as compute() or merge().
- Thread safety of individual operations does not automatically make an entire multi-step workflow atomic.

---

# 29. CopyOnWriteArrayList

## What is CopyOnWriteArrayList?

CopyOnWriteArrayList is a thread-safe List implementation.

Whenever a modification occurs, it creates a new copy of the underlying array.

## Features

- Maintains insertion order.
- Allows duplicates.
- Allows null elements.
- Thread-safe.
- Reads are generally efficient.
- Writes are expensive because they copy the array.
- Iterators use snapshots.

## Internal Working

When a modification occurs:

1. A new array is created.
2. Existing elements are copied.
3. The modification is performed on the new array.
4. The new array becomes the current array.

An iterator uses the array snapshot that existed when the iterator was created.

## Example

```java
import java.util.concurrent.*;

class Main {
    public static void main(String[] args) {

        CopyOnWriteArrayList<Integer> nums =
            new CopyOnWriteArrayList<>();

        nums.add(10);
        nums.add(20);
        nums.add(30);

        for (Integer num : nums) {

            if (num == 20) {
                nums.add(40);
            }

            System.out.println(num);
        }

        System.out.println(nums);
    }
}
```

### Output

```text
10
20
30
[10, 20, 30, 40]
```

The iterator uses the original snapshot, so it does not print 40 during that iteration.

## ArrayList vs CopyOnWriteArrayList

| Feature | ArrayList | CopyOnWriteArrayList |
|---|---|---|
| Thread Safety | No | Yes |
| Modification | Direct modification | Copies array |
| Iterator | Fail-fast behavior | Snapshot iterator |
| Read Operations | Efficient | Efficient |
| Write Operations | Generally efficient | Expensive |
| Memory Usage | Lower | Higher during modifications |

## When to Use

Use CopyOnWriteArrayList when:

- Reads are very frequent.
- Writes are rare.
- Multiple threads access the List.
- Snapshot iteration is acceptable.

Avoid it when frequent modifications are expected.

---

# 30. BlockingQueue

## What is BlockingQueue?

BlockingQueue is an interface in `java.util.concurrent`.

It supports queue operations that can wait when the queue is full or empty.

It is commonly used in producer-consumer applications.

## Producer-Consumer Problem

A producer generates data and places it into a queue.

A consumer retrieves and processes that data.

BlockingQueue helps coordinate both sides.

## Important Methods

| Method | Description |
|---|---|
| add() | Inserts or throws an exception |
| offer() | Inserts or returns false if it cannot |
| put() | Waits if the queue is full |
| take() | Waits if the queue is empty |
| poll() | Retrieves or returns null if empty |
| peek() | Retrieves without removing |

## Common Implementations

| Implementation | Description |
|---|---|
| ArrayBlockingQueue | Bounded array-based blocking queue |
| LinkedBlockingQueue | Linked-node blocking queue |
| PriorityBlockingQueue | Priority-based blocking queue |
| DelayQueue | Elements become available after their delay |
| SynchronousQueue | Direct handoff; no element storage |
| LinkedTransferQueue | Supports transfer-oriented operations |

## Example: Producer-Consumer

```java
import java.util.concurrent.*;

class Main {
    public static void main(String[] args)
        throws InterruptedException {

        BlockingQueue<Integer> queue =
            new ArrayBlockingQueue<>(2);

        queue.put(10);
        queue.put(20);

        System.out.println(queue.take());
        System.out.println(queue.take());
    }
}
```

### Output

```text
10
20
```

## Important Points

- put() waits when a bounded queue is full.
- take() waits when the queue is empty.
- BlockingQueue is designed for thread-safe producer-consumer coordination.
- BlockingQueue implementations generally do not permit null elements.

---

# 31. Synchronized Collections

## What are Synchronized Collections?

Java provides synchronized wrappers through the Collections utility class.

These wrappers synchronize individual method calls on a shared mutex.

## Important Methods

| Method | Description |
|---|---|
| synchronizedList() | Creates a synchronized List wrapper |
| synchronizedSet() | Creates a synchronized Set wrapper |
| synchronizedMap() | Creates a synchronized Map wrapper |
| synchronizedCollection() | Creates a synchronized Collection wrapper |

## Example

```java
import java.util.*;

class Main {
    public static void main(String[] args) {

        List<Integer> nums =
            Collections.synchronizedList(new ArrayList<>());

        nums.add(10);
        nums.add(20);
        nums.add(30);

        System.out.println(nums);
    }
}
```

### Output

```text
[10, 20, 30]
```

## Iteration Safety

Synchronization of individual methods does not automatically make iteration safe.

External synchronization is required while iterating over a synchronized wrapper.

### Example

```java
import java.util.*;

class Main {
    public static void main(String[] args) {

        List<Integer> nums =
            Collections.synchronizedList(new ArrayList<>());

        nums.add(10);
        nums.add(20);
        nums.add(30);

        synchronized (nums) {

            Iterator<Integer> iterator = nums.iterator();

            while (iterator.hasNext()) {
                System.out.println(iterator.next());
            }
        }
    }
}
```

### Output

```text
10
20
30
```

## Important Points

- Synchronized wrappers provide thread-safe individual method calls.
- Iteration requires external synchronization.
- Multiple operations are not automatically atomic as one transaction.
- ConcurrentHashMap and other concurrent collections may be better choices for concurrent workloads.

---

# 32. Unmodifiable Collections

## What are Unmodifiable Collections?

Unmodifiable collections are read-only views of existing collections.

They prevent modification through the returned wrapper.

Java provides methods through the Collections utility class.

## Important Methods

| Method | Description |
|---|---|
| unmodifiableList() | Creates an unmodifiable List view |
| unmodifiableSet() | Creates an unmodifiable Set view |
| unmodifiableMap() | Creates an unmodifiable Map view |
| unmodifiableCollection() | Creates an unmodifiable Collection view |

## Example

```java
import java.util.*;

class Main {
    public static void main(String[] args) {

        List<Integer> original = new ArrayList<>();

        original.add(10);
        original.add(20);

        List<Integer> result =
            Collections.unmodifiableList(original);

        System.out.println(result);

        result.add(30);
    }
}
```

### Output

```text
[10, 20]

UnsupportedOperationException
```

## Important Concept: Backed View

An unmodifiable wrapper is backed by the original collection.

Changes made directly to the original collection can be visible through the wrapper.

### Example

```java
import java.util.*;

class Main {
    public static void main(String[] args) {

        List<Integer> original = new ArrayList<>();

        original.add(10);
        original.add(20);

        List<Integer> result =
            Collections.unmodifiableList(original);

        original.add(30);

        System.out.println(result);
    }
}
```

### Output

```text
[10, 20, 30]
```

## Important Points

- Modification through the unmodifiable view is prohibited.
- The original collection can still be modified.
- Changes to the original can appear in the view.
- Unmodifiable does not necessarily mean immutable.

---

# 33. Immutable Collections

## What are Immutable Collections?

Immutable collections cannot be structurally modified after creation.

Java provides factory methods such as List.of(), Set.of() and Map.of().

These methods were introduced in Java 9.

## Important Methods

| Method | Description |
|---|---|
| List.of() | Creates an unmodifiable List |
| Set.of() | Creates an unmodifiable Set |
| Map.of() | Creates an unmodifiable Map |
| Map.ofEntries() | Creates an unmodifiable Map from entries |

## Example: List.of()

```java
import java.util.*;

class Main {
    public static void main(String[] args) {

        List<Integer> nums = List.of(10, 20, 30);

        System.out.println(nums);

        nums.add(40);
    }
}
```

### Output

```text
[10, 20, 30]

UnsupportedOperationException
```

## Example: Set.of()

```java
import java.util.*;

class Main {
    public static void main(String[] args) {

        Set<Integer> nums = Set.of(10, 20, 30);

        System.out.println(nums);
    }
}
```

### Output

```text
[10, 20, 30]
```

The iteration order is not guaranteed.

## Example: Map.of()

```java
import java.util.*;

class Main {
    public static void main(String[] args) {

        Map<Integer, String> students =
            Map.of(
                101, "Aman",
                102, "Riya"
            );

        System.out.println(students);
    }
}
```

### Output

```text
{101=Aman, 102=Riya}
```

The iteration order is not guaranteed.

## Important Restrictions

| Collection | Null Elements | Duplicate Restrictions |
|---|---|---|
| List.of() | Not allowed | Duplicates allowed |
| Set.of() | Not allowed | Duplicate elements prohibited |
| Map.of() | Null keys and values not allowed | Duplicate keys prohibited |

## Unmodifiable vs Immutable

| Feature | Unmodifiable Wrapper | Factory Collection |
|---|---|---|
| Creation | Collections.unmodifiable...() | List.of(), Set.of(), Map.of() |
| Direct Modification | Not allowed through wrapper | Not allowed |
| Original Source Changes | May be reflected | No external source view |
| Null Elements | Depends on source | Not allowed |
| Structural Modification | Prevented through wrapper | Prevented |

**Important:** These collections are structurally unmodifiable, but objects stored inside them may still be mutable.

For example, a List of Student objects cannot have elements added or removed, but a Student object's fields may still be changed.

---

# 34. Complete Collection Performance Comparison

## List Comparison

| Collection | Internal Structure | get() | Add at End | Search |
|---|---|---|---|---|
| ArrayList | Dynamic Array | O(1) | Amortized O(1) | O(n) |
| LinkedList | Doubly Linked List | O(n) | O(1) | O(n) |
| Vector | Dynamic Array | O(1) | Amortized O(1) | O(n) |
| Stack | Vector | O(1) | O(1) push | O(n) |

## Set Comparison

| Collection | Ordering | Basic Operation Average |
|---|---|---|
| HashSet | No guarantee | O(1) |
| LinkedHashSet | Insertion order | O(1) |
| TreeSet | Sorted order | O(log n) |

## Queue and Deque Comparison

| Collection | Ordering | Important Operations |
|---|---|---|
| PriorityQueue | Priority order | offer/poll: O(log n) |
| ArrayDeque | Double-ended | Amortized O(1) at ends |
| LinkedList | Queue insertion order | O(1) at ends |
| ArrayBlockingQueue | FIFO | Blocking operations |
| PriorityBlockingQueue | Priority order | Blocking retrieval |

## Map Comparison

| Collection | Ordering | Basic Operation Average |
|---|---|---|
| HashMap | No guarantee | O(1) |
| LinkedHashMap | Insertion/access order | O(1) |
| TreeMap | Sorted keys | O(log n) |
| WeakHashMap | No guarantee | O(1) average |
| IdentityHashMap | No guarantee | O(1) average |
| EnumMap | Enum declaration order | O(1) |

## Concurrent Collections

| Collection | Main Purpose |
|---|---|
| ConcurrentHashMap | Concurrent Map access |
| CopyOnWriteArrayList | Read-heavy concurrent List |
| BlockingQueue | Producer-consumer coordination |

## Which Collection Should You Choose?

| Requirement | Suitable Collection |
|---|---|
| Frequent indexed access | ArrayList |
| Frequent insertion/removal at both ends | ArrayDeque |
| Unique elements, no ordering requirement | HashSet |
| Unique elements with insertion order | LinkedHashSet |
| Unique sorted elements | TreeSet |
| Key-value storage with fast average lookup | HashMap |
| Key-value storage with insertion order | LinkedHashMap |
| Key-value storage with sorted keys | TreeMap |
| Enum-based keys | EnumMap |
| Reference-based key comparison | IdentityHashMap |
| Weakly referenced keys | WeakHashMap |
| Concurrent Map operations | ConcurrentHashMap |
| Read-heavy concurrent List | CopyOnWriteArrayList |
| Producer-consumer coordination | BlockingQueue |

## Final Important Points

1. Choose a collection based on access patterns and required behavior, not just its name.
2. Big-O complexity describes growth rates, not exact execution time.
3. ArrayList is generally a good default for List operations.
4. HashSet is useful when uniqueness is required.
5. TreeSet and TreeMap are useful when sorted order is required.
6. ArrayDeque is generally preferred over legacy Stack.
7. Concurrent collections should be selected according to the concurrency requirements.
8. Unmodifiable collections and immutable objects are not the same thing.

---

# End of Java Collections Framework Theory