## Part 1: Collection Framework Basics

### 1. What is the Java Collections Framework?

The Java Collections Framework is a set of interfaces, classes and algorithms used to store and manipulate groups of objects.

### 2. What is the difference between Collection and Collections?

- Collection is an interface.
- Collections is a utility class.
- Collection represents a group of objects.
- Collections provides utility methods such as sort(), reverse() and min().

### 3. Is Map a child interface of Collection?

No. Map is a separate interface in the Java Collections Framework.

It stores elements as key-value pairs, whereas Collection stores individual elements.

### 4. What is the difference between an interface and an implementation?

An interface defines available operations, while an implementation provides the actual working logic.

Example:

```java
List<Integer> numbers = new ArrayList<>();
```

List is the interface and ArrayList is the implementation.

### 5. What is the difference between List, Set and Queue?

- List: Maintains positional order and allows duplicates.
- Set: Stores unique elements.
- Queue: Designed for processing elements according to a defined ordering policy.

---

## Part 2: Iterable, Iterator and ListIterator

### 6. What is Iterable?

Iterable is the root interface of the collection iteration hierarchy. It provides the iterator() method.

### 7. What is Iterator?

Iterator is used to traverse elements in a forward direction.

Important methods:
- hasNext()
- next()
- remove()

### 8. What is ListIterator?

ListIterator is an iterator specifically designed for List implementations.

It supports:
- Forward traversal.
- Backward traversal.
- Adding elements.
- Replacing elements.
- Removing elements.

### 9. What is the difference between Iterator and ListIterator?

| Iterator | ListIterator |
|---|---|
| Forward traversal | Forward and backward traversal |
| Works with collections | Works with Lists |
| Cannot add elements | Can add elements |
| Cannot replace elements | Can replace elements |

### 10. Can we remove elements while iterating?

Yes. We can use Iterator.remove() to safely remove the last element returned by next(), subject to the iterator's optional operation support.

Directly modifying a collection while iterating can cause ConcurrentModificationException with fail-fast iterators.

---

## Part 3: ArrayList

### 11. What is ArrayList?

ArrayList is a resizable-array implementation of the List interface.

It maintains insertion order, allows duplicates and provides fast indexed access.

### 12. How does ArrayList work internally?

ArrayList internally uses an array.

When elements are added:
1. It checks whether sufficient capacity exists.
2. If capacity is available, it inserts the element.
3. Otherwise, it creates a larger array.
4. Existing elements are copied into the new array.

### 13. What is the difference between size and capacity?

- Size: Number of elements currently stored.
- Capacity: Number of elements the internal array can hold before resizing.

### 14. What happens when ArrayList reaches its capacity?

ArrayList creates a larger internal array and copies existing elements into it.

In common OpenJDK implementations, the new capacity generally grows by approximately 1.5 times.

### 15. What is the time complexity of ArrayList operations?

| Operation | Complexity |
|---|---|
| get(index) | O(1) |
| set(index, element) | O(1) |
| add(element) at end | Amortized O(1) |
| add(index, element) | O(n) |
| remove(index) | O(n) |
| contains(element) | O(n) |

### 16. Why is ArrayList insertion at the beginning O(n)?

Because existing elements must be shifted to make space for the new element.

### 17. Why is ArrayList access faster than LinkedList access?

ArrayList supports direct indexed access through its internal array.

LinkedList must traverse nodes to reach the requested index.

### 18. Is ArrayList synchronized?

No. ArrayList is not synchronized by default.

For synchronized access, external synchronization or an appropriate concurrent design is required.

### 19. Can ArrayList store duplicate and null values?

Yes. ArrayList supports both duplicate elements and multiple null values.

### 20. What is amortized O(1) insertion?

It means that although occasional insertions take O(n) because of resizing, the average cost per insertion across many end insertions is O(1).

---

## Part 4: LinkedList

### 21. What is LinkedList?

LinkedList is a doubly linked list implementation of the List and Deque interfaces.

### 22. How does LinkedList work internally?

Each node stores:
- Previous node reference.
- Element data.
- Next node reference.

LinkedList maintains references to the first and last nodes.

### 23. Why is LinkedList called a doubly linked list?

Because each node maintains references to both its previous and next nodes.

### 24. Why is get(index) O(n) in LinkedList?

Because LinkedList must traverse nodes to reach the requested position.

### 25. What is the time complexity of LinkedList operations?

| Operation | Complexity |
|---|---|
| get(index) | O(n) |
| addFirst() | O(1) |
| addLast() | O(1) |
| removeFirst() | O(1) |
| removeLast() | O(1) |
| Search | O(n) |
| add(index, element) | O(n) |

### 26. Is insertion in LinkedList always O(1)?

No.

Insertion at either end is O(1), but insertion at an indexed position is O(n) because traversal is required to reach that position.

Once the correct node is reached, updating its links takes O(1).

### 27. Does LinkedList implement both List and Deque?

Yes. LinkedList implements both interfaces.

Therefore, it can be used as a list, queue or deque.

---

## Part 5: Vector and Stack

### 28. What is Vector?

Vector is a legacy dynamic-array implementation of the List interface.

Its methods are synchronized.

### 29. What is the default capacity of Vector?

The default initial capacity is generally 10.

### 30. How does Vector increase its capacity?

By default, Vector generally doubles its capacity when it needs to grow.

A custom capacityIncrement can change this behavior.

### 31. What is Stack?

Stack is a legacy class that extends Vector and follows the LIFO principle.

LIFO means Last In, First Out.

### 32. Explain push(), pop() and peek().

- push(): Inserts an element at the top.
- pop(): Removes and returns the top element.
- peek(): Returns the top element without removing it.

### 33. What is the difference between pop() and peek()?

pop() removes the top element, whereas peek() only reads it.

### 34. Why is ArrayDeque preferred over Stack?

ArrayDeque is generally preferred for modern stack operations because Stack is a legacy class that inherits from Vector.

ArrayDeque provides efficient stack operations without the legacy Vector design.

### 35. Does Vector synchronization make every multi-step operation thread-safe?

No. Individual synchronized methods do not automatically make a sequence of multiple operations atomic.

---

## Part 6: Comparison and Performance

### 36. Difference between ArrayList and LinkedList?

ArrayList uses a dynamic array and provides O(1) indexed access.

LinkedList uses a doubly linked list and provides O(n) indexed access.

### 37. Difference between ArrayList and Vector?

Both use dynamic arrays, but Vector synchronizes its methods while ArrayList does not.

### 38. Difference between Vector and Stack?

Vector is a general-purpose dynamic-array List implementation.

Stack extends Vector and provides LIFO operations.

### 39. Which collection is better for frequent random access?

ArrayList, because indexed access takes O(1).

### 40. Which collection is better for insertion and removal at both ends?

LinkedList provides O(1) operations at both ends. ArrayDeque is also a strong choice and is often preferred for deque operations.

### 41. Is LinkedList always faster than ArrayList for insertion?

No. LinkedList requires traversal for indexed insertion, and each node also has memory overhead.

The actual performance depends on the operation and workload.

### 42. Why can ArrayList perform well despite shifting elements?

ArrayList stores elements in a contiguous array, which provides good memory locality and efficient indexed access.

---

## Part 7: FAANG-Level Conceptual Questions

### 43. Why is ArrayList end insertion amortized O(1), not always O(1)?

Because most insertions take constant time, but occasional resizing requires copying existing elements, which takes O(n).

### 44. What happens internally when an ArrayList is resized?

A larger array is allocated, existing elements are copied into it, and the internal array reference is updated.

### 45. Why does LinkedList require more memory than ArrayList for the same number of elements?

Each LinkedList node stores element data and two additional references for previous and next nodes.

ArrayList mainly stores references in an array.

### 46. Why is random access inefficient in LinkedList?

LinkedList does not maintain a direct mapping from index to node. It must traverse from an end of the list.

### 47. Does synchronizing Vector guarantee thread safety for the entire application?

No. Synchronization of individual methods does not guarantee correctness of compound operations or protect unrelated shared state.

### 48. What is the difference between worst-case and amortized time complexity?

Worst-case complexity describes the maximum cost of an individual operation under the specified conditions.

Amortized complexity describes the average cost per operation across a sequence of operations.

### 49. Can ArrayDeque replace Stack?

Yes. ArrayDeque supports push(), pop() and peek(), making it a suitable modern alternative for ordinary LIFO operations.

### 50. How do you choose between ArrayList and LinkedList in a real application?

Choose based on the actual access pattern:

- Frequent indexed access: ArrayList.
- Frequent operations at both ends: LinkedList or ArrayDeque.
- General-purpose list: ArrayList is usually the practical default.

Benchmark performance when the workload is important.

---

## Collection Framework Architecture

### 51. What is the Java Collections Framework?

The Java Collections Framework is a set of interfaces, classes and algorithms used to store and manipulate groups of objects.

It provides commonly used data structures such as:

- List
- Set
- Queue
- Deque
- Map

### 52. What are the main advantages of the Collections Framework?

- Provides reusable data structures.
- Reduces programming effort.
- Provides standard interfaces and implementations.
- Supports searching, sorting and manipulation.
- Improves code maintainability.
- Provides different implementations for different performance requirements.

### 53. What is the difference between Collection and Collections?

| Collection | Collections |
|---|---|
| Interface | Utility class |
| Part of the Collections Framework | Part of java.util |
| Represents a group of objects | Provides utility methods |
| Extended by List, Set and Queue | Provides sorting, searching and synchronized wrappers |

Example:

```java
Collection<Integer> nums = new ArrayList<>();

Collections.sort(new ArrayList<>(nums));
```

### 54. Does Map extend the Collection interface?

No. Map does not extend the Collection interface.

Map stores elements as key-value pairs, whereas Collection represents a group of individual elements.

### 55. What is the difference between List, Set and Queue?

| Feature | List | Set | Queue |
|---|---|---|---|
| Duplicates | Allowed | Not allowed | Depends on implementation |
| Ordering | Insertion order | Depends on implementation | Depends on implementation |
| Index-based Access | Yes | No | No |
| Main Purpose | Store ordered elements | Store unique elements | Process elements |

---

## Iterable, Iterator and ListIterator

### 56. What is Iterable in Java?

Iterable is an interface that represents an object whose elements can be traversed.

It provides the iterator() method and supports the enhanced for loop.

### 57. What is Iterator?

Iterator is an interface used to traverse elements of a collection one by one.

Important methods:

- hasNext()
- next()
- remove()

### 58. What is ListIterator?

ListIterator is an iterator specifically designed for List implementations.

It supports:

- Forward traversal.
- Backward traversal.
- Element replacement.
- Element insertion.
- Element removal.

### 59. What is the difference between Iterator and ListIterator?

| Feature | Iterator | ListIterator |
|---|---|---|
| Direction | Forward | Forward and backward |
| Available For | Collection implementations | List implementations |
| add() | No | Yes |
| set() | No | Yes |
| remove() | Yes | Yes |
| Index Information | No | Yes |

### 60. Can we traverse an ArrayList in reverse using Iterator?

The standard Iterator interface does not provide backward traversal.

We can use ListIterator to traverse an ArrayList in reverse.

Example:

```java
ArrayList<Integer> nums =
    new ArrayList<>(List.of(10, 20, 30));

ListIterator<Integer> iterator =
    nums.listIterator(nums.size());

while (iterator.hasPrevious()) {
    System.out.println(iterator.previous());
}
```

Output:

```text
30
20
10
```

### 61. What is the difference between hasNext() and next()?

- hasNext() checks whether another element exists.
- next() returns the next element and advances the iterator.

If next() is called when no element remains, it throws NoSuchElementException.

---

## ArrayList

### 62. What is ArrayList?

ArrayList is a resizable-array implementation of the List interface.

It maintains insertion order, allows duplicates and supports null elements.

### 63. How is ArrayList different from an array?

| Array | ArrayList |
|---|---|
| Fixed size | Dynamically resizable |
| Stores primitives and objects | Stores objects (primitive values use wrapper classes) |
| length property | size() method |
| Built-in data structure | Part of Collections Framework |

### 64. How does ArrayList maintain insertion order?

ArrayList stores elements in an indexed sequence.

New elements are generally added at the end unless another index is specified.

Therefore, iteration follows the list's current index order.

### 65. Does ArrayList allow duplicate and null elements?

Yes.

ArrayList allows:

- Duplicate elements.
- Multiple null elements.
- Elements in insertion order.

### 66. What is the initial capacity of an ArrayList?

In common modern OpenJDK implementations, a default-created ArrayList starts with a shared empty array and allocates its internal array when elements are first added.

The commonly observed default capacity after the first insertion is 10.

This is an implementation detail, not a general guarantee of the List interface.

### 67. What is the difference between size and capacity in ArrayList?

- Size: Number of elements currently stored.
- Capacity: Length of the internal array available to store elements before another growth is required.

Example:

```java
ArrayList<Integer> nums = new ArrayList<>(20);

nums.add(10);
nums.add(20);

System.out.println(nums.size());
```

Output:

```text
2
```

The list has two elements, while its requested initial capacity is 20.

### 68. How does ArrayList grow dynamically?

When the internal array becomes full, ArrayList creates a larger array and copies the existing elements into it.

In common OpenJDK implementations, growth is approximately 1.5 times the previous capacity.

The exact growth policy is an implementation detail.

### 69. Why is accessing an ArrayList element faster than accessing a LinkedList element?

ArrayList uses an array internally.

It can directly access an element using its index in O(1) time.

LinkedList must traverse nodes to reach an indexed position, which takes O(n) time.

### 70. What is the time complexity of ArrayList operations?

| Operation | Time Complexity |
|---|---|
| get(index) | O(1) |
| set(index, value) | O(1) |
| add(element) | Amortized O(1) |
| add(index, element) | O(n) |
| remove(index) | O(n) |
| contains(element) | O(n) |

---

## LinkedList

### 71. What is LinkedList in Java?

LinkedList is a doubly linked list implementation of the List and Deque interfaces.

Each node stores:

- Data
- Reference to the previous node
- Reference to the next node

### 72. How does LinkedList work internally?

LinkedList maintains references to its first and last nodes.

Each node connects to its previous and next nodes.

This allows efficient insertion and removal at both ends.

### 73. Why is random access slow in LinkedList?

LinkedList does not use a continuous array.

To access an element at a particular index, it must traverse nodes from one end.

Therefore, indexed access takes O(n) time.

### 74. What are the advantages of LinkedList?

- Efficient insertion and removal at both ends.
- Does not require shifting elements after insertion or deletion.
- Can be used as a List, Queue or Deque.

### 75. What are the disadvantages of LinkedList?

- Slow random access.
- Extra memory required for node references.
- Poor cache locality compared with array-based lists.
- Searching takes O(n) time.

### 76. What is the time complexity of LinkedList operations?

| Operation | Time Complexity |
|---|---|
| get(index) | O(n) |
| set(index, value) | O(n) |
| addFirst() | O(1) |
| addLast() | O(1) |
| removeFirst() | O(1) |
| removeLast() | O(1) |
| contains() | O(n) |

---

## Vector and Stack

### 77. What is Vector in Java?

Vector is a legacy dynamic-array implementation of the List interface.

Its individual methods are synchronized, making those method calls thread-safe.

### 78. What is the difference between ArrayList and Vector?

| Feature | ArrayList | Vector |
|---|---|---|
| Synchronization | Not synchronized | Synchronized methods |
| Performance | Generally faster in single-threaded use | Synchronization adds overhead |
| Growth | Implementation-dependent growth | Commonly doubles capacity by default |
| Legacy Status | Modern general-purpose List | Legacy class |

### 79. What is Stack in Java?

Stack is a legacy class that extends Vector.

It follows the LIFO (Last In, First Out) principle.

The last inserted element is removed first.

### 80. What are the important methods of Stack?

| Method | Description |
|---|---|
| push() | Inserts an element |
| pop() | Removes and returns the top element |
| peek() | Returns the top element without removing it |
| empty() | Checks whether the stack is empty |
| search() | Returns the 1-based position from the top, or -1 if not found |

### 81. Why is ArrayDeque generally preferred over Stack?

- ArrayDeque is generally faster for single-threaded stack operations.
- It does not have the synchronization overhead of Stack.
- It provides push(), pop() and peek().
- It is a modern Deque implementation.

### 82. Is Stack synchronized?

Stack extends Vector, whose individual methods are synchronized.

However, synchronization of individual methods does not make a sequence of multiple operations automatically atomic.

---

## Comparing List Implementations

### 83. Which List implementation is best for frequent searching by index?

ArrayList is generally preferred because get(index) takes O(1) time.

### 84. Which List implementation is better for insertion and deletion at both ends?

LinkedList provides O(1) insertion and removal at both ends.

ArrayDeque is also generally a better choice when only queue or deque operations are needed.

### 85. Is LinkedList always faster than ArrayList for insertion and deletion?

No.

LinkedList provides O(1) insertion or deletion when the relevant node is already known.

However, finding a node by index takes O(n).

ArrayList may perform better in many real-world workloads because of better cache locality and lower memory overhead.

### 86. Which List implementation should be preferred for general-purpose usage?

ArrayList is generally the preferred default because it provides fast indexed access and efficient iteration.

The final choice depends on the application's access and modification patterns.

---

## Choosing the Right Collection

### 87. Which collection should be used when duplicates are not allowed?

Set implementations such as HashSet, LinkedHashSet and TreeSet.

Choose based on whether ordering or sorting is required.

### 88. Which collection should be used when insertion order must be maintained?

- ArrayList for ordered elements with duplicates.
- LinkedHashSet for unique elements.
- LinkedHashMap for key-value pairs.

### 89. Which collection is suitable when frequent random access is required?

ArrayList because indexed access takes O(1) time.

### 90. What factors should be considered before choosing a collection?

- Whether duplicates are allowed.
- Whether ordering is required.
- Whether sorted data is required.
- Frequency of insertion and deletion.
- Frequency of searching and retrieval.
- Thread-safety requirements.
- Memory usage.
- Time complexity of required operations.

---

## Set Interface Fundamentals

### 91. What is Set in Java?

Set is an interface that stores unique elements and does not allow duplicates.

It is part of the Collection Framework.

### 92. Does Set allow duplicate elements?

No. Set does not allow duplicate elements.

If an existing element is added again, the collection remains unchanged and add() returns false.

### 93. What is the difference between List and Set?

| Feature | List | Set |
|---|---|---|
| Duplicates | Allowed | Not allowed |
| Index-based Access | Yes | No |
| Insertion Order | Maintained by List implementations | Depends on implementation |
| Null | Depends on implementation | Depends on implementation |

### 94. What are the main implementations of Set?

- HashSet
- LinkedHashSet
- TreeSet

### 95. What is the difference between HashSet, LinkedHashSet and TreeSet?

| Feature | HashSet | LinkedHashSet | TreeSet |
|---|---|---|---|
| Ordering | No guarantee | Insertion order | Sorted order |
| Duplicates | Not allowed | Not allowed | Not allowed |
| Null | One allowed | One allowed | Generally not allowed with natural ordering |
| Basic Operations | Average O(1) | Average O(1) | O(log n) |

### 96. How does Set identify duplicate elements?

It depends on the implementation.

- HashSet and LinkedHashSet use hashCode() and equals().
- TreeSet uses comparison through Comparable or Comparator.

### 97. What does the add() method return in Set?

The add() method returns:

- true if the element is successfully added.
- false if the element already exists.

### 98. Can Set contain null elements?

It depends on the implementation.

- HashSet: Allows one null.
- LinkedHashSet: Allows one null.
- TreeSet: Generally does not allow null with natural ordering.

### 99. Is Set an ordered collection?

Set itself does not guarantee a particular ordering.

Ordering depends on its implementation.

- HashSet: No guaranteed order.
- LinkedHashSet: Insertion order.
- TreeSet: Sorted order.

---

## HashSet

### 100. What is HashSet in Java?

HashSet is a class that implements the Set interface.

It stores unique elements and uses hashing for efficient operations.

### 101. How does HashSet work internally?

HashSet internally uses a HashMap.

Elements are stored as keys in the internal HashMap, with a common dummy object as their associated value.

### 102. Why does HashSet use HashMap internally?

HashMap already provides efficient key-based storage and duplicate-key detection.

HashSet uses these capabilities to store unique elements without implementing hashing logic separately.

### 103. Does HashSet maintain insertion order?

No. HashSet does not guarantee insertion order.

Its iteration order can change and should not be relied upon.

### 104. What happens when we add a duplicate element to HashSet?

The duplicate is not added.

The add() method returns false.

Example:

```java id="j5sw2p"
HashSet<Integer> nums = new HashSet<>();

System.out.println(nums.add(10));
System.out.println(nums.add(20));
System.out.println(nums.add(10));
```

Output:

```text id="5w9g83"
true
true
false
```

### 105. What is the time complexity of HashSet operations?

| Operation | Average Time Complexity |
|---|---|
| add() | O(1) |
| remove() | O(1) |
| contains() | O(1) |
| size() | O(1) |

### 106. What is the role of hashCode() in HashSet?

hashCode() helps determine the bucket in which an element should be stored.

It helps HashSet locate elements efficiently.

### 107. What is the role of equals() in HashSet?

equals() checks whether two objects are logically equal.

It helps HashSet identify duplicate elements when their hash codes lead to the same bucket.

### 108. What happens if two different objects have the same hashCode()?

A hash collision occurs.

HashSet handles the collision and uses equality checks to determine whether the objects are duplicates.

Different objects can have the same hash code and still be stored separately.

### 109. What happens if we override equals() but not hashCode()?

The hashCode() contract may be violated.

Logically equal objects might be placed in different buckets, allowing unexpected duplicates in HashSet.

Therefore, whenever equals() is overridden, hashCode() should also be overridden consistently.

---

## LinkedHashSet

### 110. What is LinkedHashSet?

LinkedHashSet is a Set implementation that maintains insertion order.

It stores unique elements and combines hashing with linked ordering information.

### 111. How does LinkedHashSet maintain insertion order?

It maintains linked ordering information between its entries.

This allows elements to be traversed in insertion order.

### 112. Does LinkedHashSet allow duplicate elements?

No. It does not allow duplicates.

### 113. Does LinkedHashSet allow null?

Yes. LinkedHashSet allows one null element.

### 114. What is the difference between HashSet and LinkedHashSet?

| Feature | HashSet | LinkedHashSet |
|---|---|---|
| Ordering | No guarantee | Insertion order |
| Internal Structure | Hash table | Hash table with linked ordering |
| Null | One allowed | One allowed |
| Average Operations | O(1) | O(1) |
| Memory | Generally lower | Generally higher |

### 115. Which is faster: HashSet or LinkedHashSet?

HashSet generally has lower memory overhead and can be slightly faster.

However, actual performance depends on the workload.

LinkedHashSet should be chosen when insertion order is required.

---

## TreeSet

### 116. What is TreeSet?

TreeSet is a sorted Set implementation that implements NavigableSet.

It stores unique elements in sorted order.

### 117. How does TreeSet work internally?

TreeSet internally uses a TreeMap, which is based on a Red-Black Tree.

This keeps elements sorted.

### 118. Does TreeSet maintain insertion order?

No. TreeSet maintains sorted order, not insertion order.

### 119. What is the time complexity of TreeSet operations?

| Operation | Time Complexity |
|---|---|
| add() | O(log n) |
| remove() | O(log n) |
| contains() | O(log n) |
| first() | O(log n) |
| last() | O(log n) |

### 120. How does TreeSet sort elements?

TreeSet uses:

- Natural ordering through Comparable.
- Custom ordering through Comparator.

### 121. Can TreeSet store different types of objects?

Generally, all elements must be mutually comparable using the same ordering.

Mixing incompatible types can cause ClassCastException during comparison.

### 122. Why does TreeSet generally not allow null with natural ordering?

Natural ordering requires comparing elements.

A null value cannot be compared using the normal Comparable ordering.

A custom Comparator may define a null-handling policy.

### 123. What happens if compareTo() returns zero for two different objects?

TreeSet treats them as equivalent for Set uniqueness.

The second object will not be added as a separate element.

### 124. What is the difference between HashSet and TreeSet?

| Feature | HashSet | TreeSet |
|---|---|---|
| Ordering | No guarantee | Sorted |
| Internal Structure | HashMap | TreeMap |
| Average Basic Operations | O(1) | O(log n) |
| Null | One allowed | Generally not with natural ordering |
| Comparison | hashCode() and equals() | Comparable or Comparator |

---

## SortedSet and NavigableSet

### 125. What is SortedSet?

SortedSet is an interface that extends Set.

It maintains elements in sorted order.

### 126. What is NavigableSet?

NavigableSet extends SortedSet.

It provides navigation methods to find elements relative to a specified element.

### 127. What is the difference between SortedSet and NavigableSet?

| Feature | SortedSet | NavigableSet |
|---|---|---|
| Sorted Elements | Yes | Yes |
| Navigation Methods | Basic sorted access | Advanced navigation |
| lower() | No | Yes |
| floor() | No | Yes |
| ceiling() | No | Yes |
| higher() | No | Yes |
| descendingSet() | No | Yes |

### 128. What is the difference between lower(), floor(), ceiling() and higher()?

Suppose the TreeSet contains:

```text id="r9f83z"
[10, 20, 30, 40, 50]
```

For the value 30:

| Method | Result |
|---|---:|
| lower(30) | 20 |
| floor(30) | 30 |
| ceiling(30) | 30 |
| higher(30) | 40 |

### 129. What is the difference between headSet(), tailSet() and subSet()?

- headSet(x): Returns elements smaller than x.
- tailSet(x): Returns elements greater than or equal to x.
- subSet(a, b): Returns elements from a (inclusive) to b (exclusive), using the default overload.

### 130. What is the difference between pollFirst() and first()?

- first() returns the smallest element without removing it.
- pollFirst() returns and removes the smallest element.

### 131. What is descendingSet()?

descendingSet() returns a reverse-order view of the NavigableSet.

It does not create an independently sorted copy.

---

## Queue Interface

### 132. What is Queue in Java?

Queue is an interface that generally follows the FIFO (First In, First Out) principle.

Elements are generally processed in the order in which they are inserted.

### 133. What is FIFO?

FIFO stands for First In, First Out.

The element inserted first is generally removed first.

### 134. What are the main methods of Queue?

| Method | Description |
|---|---|
| add() | Inserts an element |
| offer() | Attempts to insert an element |
| remove() | Removes and returns the head |
| poll() | Retrieves and removes the head |
| element() | Retrieves the head without removing it |
| peek() | Retrieves the head without removing it |

### 135. What is the difference between add() and offer()?

- add() throws an exception if insertion fails.
- offer() returns false if insertion fails.

### 136. What is the difference between remove() and poll()?

- remove() throws NoSuchElementException when the queue is empty.
- poll() returns null when the queue is empty.

### 137. What is the difference between element() and peek()?

- element() throws NoSuchElementException when the queue is empty.
- peek() returns null when the queue is empty.

### 138. Does every Queue implementation follow FIFO?

No.

PriorityQueue processes elements according to priority rather than insertion order.

Deque supports insertion and removal at both ends.

### 139. Can Queue contain null elements?

It depends on the implementation.

For example:

- LinkedList permits null.
- PriorityQueue does not permit null.
- ArrayDeque does not permit null.

### 140. What are the common implementations of Queue?

- LinkedList
- PriorityQueue
- ArrayDeque
- ArrayBlockingQueue
- LinkedBlockingQueue
- PriorityBlockingQueue

---

## PriorityQueue

### 141. What is PriorityQueue?

PriorityQueue is a Queue implementation that processes elements according to priority.

By default, it uses natural ordering and behaves as a Min-Heap.

### 142. What is a Min-Heap?

A Min-Heap is a binary heap in which every parent is less than or equal to its children.

The smallest element is at the root.

### 143. Does PriorityQueue maintain insertion order?

No. It processes elements according to priority, not insertion order.

### 144. Does PriorityQueue allow duplicate elements?

Yes. PriorityQueue allows duplicate elements.

### 145. Does PriorityQueue allow null?

No. PriorityQueue does not allow null elements.

### 146. What is the difference between PriorityQueue and normal Queue?

| Feature | Normal FIFO Queue | PriorityQueue |
|---|---|---|
| Processing | Insertion order | Priority order |
| Main Rule | FIFO | Priority-based |
| Internal Structure | Depends on implementation | Binary Heap |
| Duplicates | Depends on implementation | Allowed |

### 147. How can we create a Max-Heap using PriorityQueue?

We can use Comparator.reverseOrder().

Example:

```java id="x0r2q5"
PriorityQueue<Integer> queue =
    new PriorityQueue<>(Comparator.reverseOrder());
```

### 148. What is the time complexity of PriorityQueue?

| Operation | Time Complexity |
|---|---|
| offer() | O(log n) |
| poll() | O(log n) |
| peek() | O(1) |
| contains() | O(n) |
| remove(Object) | O(n) |

### 149. Does iterating over PriorityQueue return elements in sorted order?

No. Its iterator does not guarantee sorted order.

Repeatedly calling poll() retrieves elements according to priority.

---

## Deque and ArrayDeque

### 150. What is Deque?

Deque stands for Double-Ended Queue.

It allows insertion and removal of elements from both the front and rear.

### 151. What is the difference between Queue and Deque?

| Feature | Queue | Deque |
|---|---|---|
| Insertion | Generally at rear | At both ends |
| Removal | Generally from front | At both ends |
| Stack Operations | Not its primary purpose | Supported |
| Double-Ended Operations | No general guarantee | Yes |

### 152. What is ArrayDeque?

ArrayDeque is a resizable-array implementation of the Deque interface.

It supports efficient insertion and removal at both ends.

### 153. Does ArrayDeque allow null elements?

No. ArrayDeque does not allow null elements.

### 154. Can ArrayDeque be used as both Stack and Queue?

Yes.

- As a Queue, use offerLast() and pollFirst().
- As a Stack, use push() and pop().

### 155. Why is ArrayDeque preferred over Stack?

ArrayDeque is generally preferred because it avoids the synchronization overhead of the legacy Stack class and provides efficient stack operations.

### 156. Is ArrayDeque thread-safe?

No. ArrayDeque is not thread-safe.

External synchronization is needed if multiple threads access it concurrently and at least one modifies it.

### 157. What is the time complexity of ArrayDeque operations?

Insertion and removal at both ends are generally amortized O(1).

### 158. What is the difference between ArrayDeque and LinkedList?

| Feature | ArrayDeque | LinkedList |
|---|---|---|
| Internal Structure | Resizable Array | Doubly Linked List |
| Null | Not allowed | Allowed |
| Memory Overhead | Generally lower | Node references require extra memory |
| End Operations | Amortized O(1) | O(1) |
| Random Access | Not supported | O(n) |

---

## Map Interface Fundamentals

### 159. What is Map in Java?

Map is an interface that stores elements as key-value pairs.

Each key is unique, but multiple keys can have the same value.

### 160. Does Map extend Collection?

No. Map does not extend Collection.

It is a separate part of the Java Collections Framework.

### 161. Can Map contain duplicate keys?

No. A Map cannot contain duplicate keys.

If an existing key is inserted again, its associated value is replaced.

### 162. Can Map contain duplicate values?

Yes. Multiple keys can map to the same value.

### 163. What happens when we insert an existing key into a Map?

The existing value associated with that key is replaced.

Example:

```java id="mq4ny6"
HashMap<Integer, String> map = new HashMap<>();

map.put(101, "Aman");
map.put(101, "Riya");

System.out.println(map);
```

Output:

```text id="e5q3ba"
{101=Riya}
```

### 164. What are the main implementations of Map?

- HashMap
- LinkedHashMap
- TreeMap
- WeakHashMap
- IdentityHashMap
- EnumMap
- ConcurrentHashMap

### 165. What is the difference between keySet(), values() and entrySet()?

| Method | Returns |
|---|---|
| keySet() | Set of keys |
| values() | Collection of values |
| entrySet() | Set of key-value entries |

### 166. What is Map.Entry in Java?

Map.Entry represents one key-value mapping inside a Map.

Important methods:

- getKey()
- getValue()
- setValue()

### 167. How do you iterate over both keys and values efficiently?

Use entrySet().

Example:

```java id="4e6khm"
HashMap<Integer, String> map = new HashMap<>();

map.put(101, "Aman");
map.put(102, "Riya");

for (Map.Entry<Integer, String> entry : map.entrySet()) {

    System.out.println(
        entry.getKey() + " = " + entry.getValue()
    );
}
```

### 168. What is the difference between put() and putIfAbsent()?

- put() inserts a mapping or replaces the existing value.
- putIfAbsent() inserts a mapping only when the key is absent or currently mapped to null.

### 169. What is the difference between get() and getOrDefault()?

- get() returns the mapped value or null if no mapping exists.
- getOrDefault() returns the specified default value when the key is not mapped.

### 170. What is the difference between containsKey() and containsValue()?

- containsKey() checks whether a particular key exists.
- containsValue() checks whether a particular value exists.

---

## HashMap

### 171. What is HashMap in Java?

HashMap is a Map implementation that stores data in key-value pairs.

It provides average O(1) time complexity for basic operations such as put(), get() and remove(), assuming a good hash distribution.

### 172. Does HashMap allow null keys and values?

Yes.

- It allows one null key.
- It allows multiple null values.

### 173. Does HashMap maintain insertion order?

No. HashMap does not guarantee insertion order or sorted order.

### 174. Is HashMap thread-safe?

No. HashMap is not thread-safe.

Concurrent modifications from multiple threads require proper synchronization or a concurrent collection.

### 175. What is the default initial capacity of HashMap?

The default initial capacity is 16 when its internal table is first allocated.

The table is allocated lazily, so creating a HashMap does not necessarily allocate all 16 buckets immediately.

### 176. What is the default load factor of HashMap?

The default load factor is 0.75.

It determines when the HashMap should resize based on its capacity.

### 177. What is the threshold in HashMap?

Threshold determines when HashMap should resize.

Formula:

```text
Threshold = Capacity × Load Factor
```

For example:

```text
Capacity = 16
Load Factor = 0.75

Threshold = 16 × 0.75
          = 12
```

### 178. What happens when HashMap reaches its threshold?

HashMap resizes its internal table.

In the standard implementation, the capacity generally doubles, and existing entries are redistributed into the new table.

### 179. What is hashing in HashMap?

Hashing is the process of converting a key's hashCode() into a hash value used to determine its bucket location.

It helps HashMap locate key-value entries efficiently.

### 180. What is a hash collision?

A hash collision occurs when two different keys map to the same bucket.

HashMap handles collisions using its internal bucket structure.

### 181. How does HashMap handle collisions?

HashMap stores multiple entries in the same bucket.

In modern Java implementations, a bucket can use:

- A linked list for smaller collision groups.
- A Red-Black Tree when treeification conditions are met.

### 182. What is the role of hashCode() in HashMap?

hashCode() helps determine the bucket location of a key.

It reduces the search space when retrieving or inserting entries.

### 183. What is the role of equals() in HashMap?

equals() checks whether two keys are logically equal.

It helps HashMap identify an existing key and determine whether its value should be replaced.

### 184. What happens if two keys have the same hashCode() but are not equal?

They can be stored as separate keys.

They may be placed in the same bucket, but equals() determines whether they represent the same key.

### 185. What happens if we override equals() but not hashCode()?

The hashCode() contract may be violated.

Two logically equal objects may produce different hash codes, causing HashMap to treat them as separate keys.

Always override hashCode() consistently when overriding equals().

### 186. Can we use a mutable object as a HashMap key?

It is technically possible, but dangerous.

If fields used by hashCode() or equals() change after insertion, HashMap may no longer locate the entry correctly.

Immutable keys are generally safer.

### 187. What is the time complexity of HashMap operations?

| Operation | Average | Worst Case |
|---|---|---|
| put() | O(1) | O(n) |
| get() | O(1) | O(n) |
| remove() | O(1) | O(n) |
| containsKey() | O(1) | O(n) |

Treeified buckets can improve collision-heavy lookup to O(log n), under the relevant implementation conditions.

---

## HashMap Internal Working

### 188. Explain the internal working of HashMap when put() is called.

When put(key, value) is called:

1. HashMap calculates the key's hashCode().
2. It processes the hash to determine the bucket index.
3. It checks whether the bucket is empty.
4. If empty, it inserts the new entry.
5. If occupied, it compares keys using hash and equals().
6. If the key already exists, its value is replaced.
7. Otherwise, a new entry is added to the bucket.
8. HashMap checks whether resizing is required.

### 189. Explain the internal working of HashMap when get() is called.

When get(key) is called:

1. HashMap calculates the key's hash.
2. It determines the bucket index.
3. It searches the bucket for a matching key.
4. It checks hash and equals() to identify the correct key.
5. If found, it returns the associated value.
6. Otherwise, it returns null.

### 190. What is a Node in HashMap?

Node is an internal data structure used to store an entry.

It contains:

- Hash
- Key
- Value
- Reference to the next node

Conceptually:

```java
static class Node<K, V> {
    int hash;
    K key;
    V value;
    Node<K, V> next;
}
```

This is a simplified representation of the internal structure.

### 191. What is treeification in HashMap?

Treeification is the process of converting a collision-heavy bucket from a linked list into a Red-Black Tree.

It helps improve lookup performance when many entries collide.

### 192. What is TREEIFY_THRESHOLD?

In common OpenJDK HashMap implementations, TREEIFY_THRESHOLD is 8.

It is the collision-bin threshold used when considering conversion to a tree.

Treeification also depends on the table capacity.

### 193. What is MIN_TREEIFY_CAPACITY?

In common OpenJDK implementations, MIN_TREEIFY_CAPACITY is 64.

If the table is smaller than this capacity, HashMap generally resizes instead of immediately treeifying the bucket.

### 194. What is UNTREEIFY_THRESHOLD?

In common OpenJDK implementations, UNTREEIFY_THRESHOLD is 6.

It is used when deciding whether a tree bin should be converted back into a linked list during certain resizing operations.

### 195. What is rehashing in HashMap?

Rehashing refers to redistributing existing entries when HashMap resizes.

The entries are placed into buckets according to the new table capacity.

In modern implementations, this does not necessarily mean calling each key's hashCode() again.

### 196. What is the difference between capacity and size in HashMap?

| Capacity | Size |
|---|---|
| Number of buckets in the table | Number of key-value mappings |
| Affects storage and resizing | Represents stored entries |
| Usually changes during resizing | Changes when entries are added or removed |

### 197. What happens if the load factor is too high?

A higher load factor allows more entries before resizing.

However, it can increase collisions and reduce lookup performance.

### 198. What happens if the load factor is too low?

A lower load factor causes more frequent resizing.

It can reduce collisions but may increase memory usage.

---

## LinkedHashMap

### 199. What is LinkedHashMap?

LinkedHashMap is a HashMap-based implementation that maintains a predictable iteration order.

By default, it maintains insertion order.

### 200. How does LinkedHashMap maintain insertion order?

It maintains linked references between entries.

These references preserve the order in which entries were inserted.

### 201. What is access-order LinkedHashMap?

Access-order LinkedHashMap maintains entries according to their access order instead of insertion order.

Frequently accessed entries move toward the most recently accessed end.

### 202. How can LinkedHashMap be used to implement an LRU cache?

LinkedHashMap supports access-order mode and provides a removeEldestEntry() method that can be overridden to remove the eldest entry.

Example:

```java
LinkedHashMap<Integer, String> cache =
    new LinkedHashMap<>(16, 0.75f, true) {

        @Override
        protected boolean removeEldestEntry(
            Map.Entry<Integer, String> eldest) {

            return size() > 3;
        }
    };
```

This example keeps at most three entries.

---

## TreeMap

### 203. What is TreeMap?

TreeMap is a Map implementation that stores keys in sorted order.

It implements NavigableMap and is based on a Red-Black Tree.

### 204. Does TreeMap allow null keys?

With natural ordering, TreeMap does not allow null keys.

A custom Comparator may define how null keys should be handled.

### 205. Does TreeMap allow duplicate keys?

No. Map keys must be unique.

If an existing key is inserted again, its associated value is replaced.

### 206. What is the time complexity of TreeMap operations?

| Operation | Time Complexity |
|---|---|
| put() | O(log n) |
| get() | O(log n) |
| remove() | O(log n) |
| containsKey() | O(log n) |

### 207. What is the difference between HashMap and TreeMap?

| Feature | HashMap | TreeMap |
|---|---|---|
| Ordering | No guarantee | Sorted keys |
| Internal Structure | Hash table | Red-Black Tree |
| Basic Operations | Average O(1) | O(log n) |
| Null Key | One allowed | Generally not with natural ordering |
| Null Values | Allowed | Allowed |

### 208. What is NavigableMap?

NavigableMap is an interface that extends SortedMap.

It provides navigation methods such as:

- lowerKey()
- floorKey()
- ceilingKey()
- higherKey()
- firstEntry()
- lastEntry()
- pollFirstEntry()
- pollLastEntry()

---

## WeakHashMap

### 209. What is WeakHashMap?

WeakHashMap is a Map implementation in which keys are held using weak references.

If a key is no longer strongly reachable elsewhere, it may be garbage-collected and its mapping may be removed.

### 210. What is the difference between HashMap and WeakHashMap?

| Feature | HashMap | WeakHashMap |
|---|---|---|
| Key References | Strong | Weak |
| Garbage Collection | Key remains reachable through the map | Key may be collected |
| Entry Removal | Explicit removal or map changes | May happen after garbage collection |
| Typical Use | General key-value storage | Certain cache-like or metadata use cases |

---

## IdentityHashMap

### 211. What is IdentityHashMap?

IdentityHashMap is a Map implementation that compares keys using reference equality (==) instead of logical equality (equals()).

### 212. What is the difference between HashMap and IdentityHashMap?

| Feature | HashMap | IdentityHashMap |
|---|---|---|
| Key Comparison | equals() | == |
| Hashing | hashCode() | System.identityHashCode() |
| Logical Equality | Considered | Not used for key comparison |
| Typical Usage | General key-value storage | Reference-based identity tracking |

### 213. Can IdentityHashMap store two different objects that are logically equal?

Yes.

If two objects are different references, IdentityHashMap can store both as separate keys, even if equals() returns true.

---

## EnumMap

### 214. What is EnumMap?

EnumMap is a specialized Map implementation designed for enum keys.

It stores keys of a single enum type.

### 215. What are the advantages of EnumMap?

- Efficient performance.
- Memory-efficient implementation.
- Maintains enum declaration order.
- Designed specifically for enum keys.

### 216. Does EnumMap allow null keys and values?

- Null keys are not allowed.
- Null values are allowed.

### 217. What is the difference between HashMap and EnumMap?

| Feature | HashMap | EnumMap |
|---|---|---|
| Keys | General objects | Enum constants only |
| Ordering | No guarantee | Enum declaration order |
| Null Keys | One allowed | Not allowed |
| Performance | Average O(1) | Generally very efficient |
| Usage | General-purpose Map | Enum-based mappings |

---

## SortedMap and NavigableMap

### 218. What is SortedMap?

SortedMap is an interface that extends Map.

It maintains keys in sorted order.

### 219. What is NavigableMap?

NavigableMap extends SortedMap.

It provides navigation methods to find entries and keys relative to a specified key.

### 220. What is the difference between SortedMap and NavigableMap?

| Feature | SortedMap | NavigableMap |
|---|---|---|
| Sorted Keys | Yes | Yes |
| firstKey() | Yes | Yes |
| lastKey() | Yes | Yes |
| lowerKey() | No | Yes |
| floorKey() | No | Yes |
| ceilingKey() | No | Yes |
| higherKey() | No | Yes |

### 221. What is the difference between lowerKey(), floorKey(), ceilingKey() and higherKey()?

Suppose the keys are:

```text
[10, 20, 30, 40, 50]
```

For the key 30:

| Method | Result |
|---|---:|
| lowerKey(30) | 20 |
| floorKey(30) | 30 |
| ceilingKey(30) | 30 |
| higherKey(30) | 40 |

### 222. What is the difference between pollFirstEntry() and firstEntry()?

- firstEntry() returns the first entry without removing it.
- pollFirstEntry() returns and removes the first entry.

---

## Comparable and Comparator

### 223. What is Comparable in Java?

Comparable is an interface used to define the natural ordering of objects.

It contains the compareTo() method.

### 224. What is Comparator in Java?

Comparator is an interface used to define custom ordering for objects.

It contains the compare() method.

### 225. What is the difference between Comparable and Comparator?

| Feature | Comparable | Comparator |
|---|---|---|
| Package | java.lang | java.util |
| Method | compareTo() | compare() |
| Ordering | Natural ordering | Custom ordering |
| Implementation | Class implements Comparable | Separate Comparator or lambda |
| Modification | Usually modifies the class | Does not require modifying the class |

### 226. What does compareTo() return?

- Negative value: Current object is smaller.
- Zero: Both objects are equal according to the ordering.
- Positive value: Current object is greater.

### 227. What does compare() return?

- Negative value: First object is smaller.
- Zero: Both objects are equal according to the ordering.
- Positive value: First object is greater.

### 228. Can we sort objects without implementing Comparable?

Yes.

We can use Comparator to define custom sorting without modifying the original class.

### 229. What is the difference between Collections.sort() and Arrays.sort()?

| Collections.sort() | Arrays.sort() |
|---|---|
| Sorts a List | Sorts an Array |
| Works with List objects | Works with arrays |
| Supports Comparator overload | Supports Comparator overload for object arrays |

### 230. How can we sort a List in descending order?

We can use Comparator.reverseOrder().

Example:

```java
List<Integer> nums =
    new ArrayList<>(Arrays.asList(10, 30, 20));

Collections.sort(nums, Comparator.reverseOrder());

System.out.println(nums);
```

Output:

```text
[30, 20, 10]
```

### 231. What is Comparator.comparing()?

Comparator.comparing() creates a Comparator based on a selected object property.

Example:

```java
employees.sort(
    Comparator.comparing(Employee::getSalary)
);
```

### 232. What is thenComparing()?

thenComparing() adds a secondary sorting condition.

Example:

```java
employees.sort(
    Comparator.comparing(Employee::getSalary)
              .thenComparing(Employee::getName)
);
```

This sorts employees by salary first and name when salaries are equal.

### 233. What is the difference between compareTo() returning zero and equals() returning true?

They are not necessarily the same.

compareTo() returning zero means two objects are equivalent according to their ordering.

equals() returning true means two objects are logically equal according to the equals() implementation.

For sorted collections such as TreeSet, comparison returning zero determines whether an element is treated as a duplicate.

---

## Iterators and Concurrent Modification

### 234. What is Fail-Fast behavior?

Fail-fast iterators may throw ConcurrentModificationException when a collection is structurally modified during iteration outside the iterator's supported modification mechanism.

This behavior is best-effort, not guaranteed in every situation.

### 235. What is Weakly Consistent Iterator?

A weakly consistent iterator does not generally throw ConcurrentModificationException due to concurrent modifications.

It may reflect some modifications made after iterator creation.

Example: ConcurrentHashMap iterators.

### 236. What is the difference between Fail-Fast and Weakly Consistent Iterators?

| Feature | Fail-Fast | Weakly Consistent |
|---|---|---|
| Concurrent Modification | May throw exception | Does not generally throw it |
| View of Changes | Not guaranteed | May reflect some changes |
| Example | ArrayList iterator | ConcurrentHashMap iterator |

### 237. What is ConcurrentModificationException?

It is a runtime exception that may occur when a collection is structurally modified while being iterated in an unsupported way.

### 238. How can we safely remove elements while iterating over an ArrayList?

Use Iterator.remove().

Example:

```java
ArrayList<Integer> nums =
    new ArrayList<>(Arrays.asList(10, 20, 30, 40));

Iterator<Integer> iterator = nums.iterator();

while (iterator.hasNext()) {

    int num = iterator.next();

    if (num == 20) {
        iterator.remove();
    }
}
```

### 239. Can we modify an ArrayList using list.remove() inside an enhanced for loop?

It is unsafe.

It can cause ConcurrentModificationException because the collection is structurally modified outside the iterator.

Use Iterator.remove() or another suitable approach.

---

## ConcurrentHashMap

### 240. What is ConcurrentHashMap?

ConcurrentHashMap is a thread-safe Map implementation designed for concurrent access by multiple threads.

### 241. Does ConcurrentHashMap allow null keys and values?

No.

ConcurrentHashMap does not allow null keys or null values.

### 242. How does ConcurrentHashMap achieve thread safety?

Modern ConcurrentHashMap implementations use techniques such as:

- CAS operations.
- Synchronization at individual bins when needed.
- Volatile reads and writes.
- Internal coordination during resizing.

It avoids locking the entire Map for every operation.

### 243. What is the difference between HashMap and ConcurrentHashMap?

| Feature | HashMap | ConcurrentHashMap |
|---|---|---|
| Thread Safety | No | Yes |
| Null Keys | One allowed | Not allowed |
| Null Values | Allowed | Not allowed |
| Concurrent Access | Requires external coordination | Designed for concurrency |
| Iterators | Fail-fast, best-effort | Weakly consistent |

### 244. Is ConcurrentHashMap completely lock-free?

No.

It uses CAS for certain operations and synchronization for some bucket-level operations.

It should not be described as completely lock-free.

### 245. What is the difference between Hashtable and ConcurrentHashMap?

| Feature | Hashtable | ConcurrentHashMap |
|---|---|---|
| Thread Safety | Yes | Yes |
| Synchronization | Synchronized methods | More fine-grained coordination |
| Null Keys | Not allowed | Not allowed |
| Null Values | Not allowed | Not allowed |
| Performance | Often lower under contention | Generally better under concurrent access |
| Iterator | Fail-fast, best-effort | Weakly consistent |

---

## CopyOnWriteArrayList

### 246. What is CopyOnWriteArrayList?

CopyOnWriteArrayList is a thread-safe List implementation.

It creates a new underlying array when the list is modified.

### 247. How does CopyOnWriteArrayList work internally?

For write operations:

1. It creates a new copy of the underlying array.
2. It applies the modification to the new array.
3. It publishes the updated array.

Read operations can access the existing array without requiring the same write-locking mechanism.

### 248. What are the advantages of CopyOnWriteArrayList?

- Thread-safe reads and writes.
- Read operations are efficient.
- Iterators work on snapshots.
- Iteration does not generally throw ConcurrentModificationException due to concurrent writes.

### 249. What are the disadvantages of CopyOnWriteArrayList?

- Write operations are expensive.
- Each modification copies the array.
- It uses additional memory.
- It is unsuitable for write-heavy workloads.

### 250. What is a Snapshot Iterator?

A snapshot iterator iterates over the array state that existed when the iterator was created.

Later modifications are not reflected in that iterator.

### 251. When should we use CopyOnWriteArrayList?

Use it when:

- Reads are frequent.
- Writes are rare.
- Iteration happens frequently.
- A snapshot view is acceptable.

---

## BlockingQueue

### 252. What is BlockingQueue?

BlockingQueue is an interface designed for thread-safe queue operations.

It supports operations that can wait when the queue is full or empty.

### 253. What is the Producer-Consumer Problem?

It is a concurrency problem in which:

- Producers generate data and place it into a shared queue.
- Consumers retrieve and process that data.

BlockingQueue can coordinate these operations safely.

### 254. What is the difference between put() and take()?

- put() inserts an element and waits if the queue is full.
- take() retrieves and removes an element and waits if the queue is empty.

### 255. What are the common implementations of BlockingQueue?

- ArrayBlockingQueue
- LinkedBlockingQueue
- PriorityBlockingQueue
- DelayQueue
- SynchronousQueue
- LinkedTransferQueue

### 256. What is the difference between ArrayBlockingQueue and LinkedBlockingQueue?

| Feature | ArrayBlockingQueue | LinkedBlockingQueue |
|---|---|---|
| Internal Structure | Array | Linked Nodes |
| Capacity | Fixed | Optionally bounded |
| Memory | Preallocated array | Nodes allocated as needed |
| Thread Safety | Yes | Yes |

### 257. What is SynchronousQueue?

SynchronousQueue is a queue with no internal capacity.

Each insertion operation waits for a corresponding removal operation, and vice versa.

---

## Synchronized Collections

### 258. What are Synchronized Collections?

Synchronized collections are thread-safe wrappers around existing collections.

They can be created using the Collections utility class.

Example:

```java
List<Integer> nums =
    Collections.synchronizedList(new ArrayList<>());
```

### 259. How can we create a synchronized Map?

Example:

```java
Map<Integer, String> map =
    Collections.synchronizedMap(new HashMap<>());
```

### 260. What is the difference between Synchronized Collections and Concurrent Collections?

| Feature | Synchronized Collections | Concurrent Collections |
|---|---|---|
| Synchronization | Generally uses a common wrapper lock | Uses specialized concurrency techniques |
| Concurrent Access | Supported | Supported |
| Iteration | External synchronization generally required | Depends on collection; often weakly consistent |
| Example | synchronizedList() | ConcurrentHashMap |

### 261. Do we need external synchronization while iterating over a synchronized collection?

Yes.

Synchronize on the returned synchronized collection while iterating.

Example:

```java
List<Integer> nums =
    Collections.synchronizedList(new ArrayList<>());

synchronized (nums) {

    for (Integer num : nums) {
        System.out.println(num);
    }
}
```

### 262. Does a synchronized collection make every multi-step operation atomic?

No.

Synchronizing individual method calls does not automatically make a sequence of multiple operations atomic.

The entire sequence may require external synchronization.

---

## Unmodifiable and Immutable Collections

### 263. What is an Unmodifiable Collection?

An unmodifiable collection does not allow modification through its returned reference.

It may still reflect changes made through another reference to the original collection.

### 264. What is an Immutable Collection?

An immutable collection cannot be structurally modified after creation.

Its contents and references cannot be changed through the collection's API.

However, objects stored inside it may themselves be mutable.

### 265. What is the difference between Unmodifiable and Immutable Collections?

| Feature | Unmodifiable View | Immutable Collection |
|---|---|---|
| Direct Modification | Not allowed | Not allowed |
| Original Source Changes | May be reflected | No mutable source view |
| Backed by Another Collection | Yes, commonly | Not necessarily |
| Example | Collections.unmodifiableList() | List.of() |

### 266. What is Collections.unmodifiableList()?

It returns an unmodifiable view of the specified List.

Example:

```java
List<Integer> original =
    new ArrayList<>(Arrays.asList(10, 20, 30));

List<Integer> result =
    Collections.unmodifiableList(original);
```

Modification through result is not allowed.

### 267. What is List.of()?

List.of() creates an unmodifiable List.

Example:

```java
List<Integer> nums = List.of(10, 20, 30);
```

It does not allow null elements or structural modification.

### 268. What is the difference between Arrays.asList() and List.of()?

| Feature | Arrays.asList() | List.of() |
|---|---|---|
| Size | Fixed-size | Unmodifiable |
| set() | Allowed | Not allowed |
| add()/remove() | Not allowed | Not allowed |
| Null | Allowed | Not allowed |
| Backing | Backed by the array | Not an array-backed view |

### 269. Does List.of() create a deeply immutable collection?

No.

List.of() prevents structural modification of the List, but objects stored inside it may still be mutable.

### 270. What happens if we add duplicate elements to Set.of()?

Set.of() rejects duplicate elements and throws IllegalArgumentException.

### 271. What happens if we provide duplicate keys to Map.of()?

Map.of() throws IllegalArgumentException if duplicate keys are provided.

---

## Collection Performance and Advanced Concepts

### 272. Which collection should be used when duplicates are required?

Use List implementations such as ArrayList or LinkedList, depending on the use case.

### 273. Which collection should be used when unique elements are required?

Use Set implementations such as HashSet, LinkedHashSet or TreeSet.

Choose based on ordering and performance requirements.

### 274. Which collection should be used when insertion order must be maintained and duplicates are not allowed?

Use LinkedHashSet.

### 275. Which collection should be used when elements must remain sorted?

Use TreeSet for sorted unique elements.

Use TreeMap for sorted keys.

### 276. Which collection is generally preferred for frequent random access?

ArrayList.

It provides O(1) access by index.

### 277. Which collection is suitable for implementing a Stack?

ArrayDeque is generally preferred over the legacy Stack class.

### 278. Which collection is suitable for implementing a Priority Queue?

PriorityQueue.

It processes elements according to priority.

### 279. Which Map should be used when insertion order must be maintained?

LinkedHashMap.

### 280. Which Map should be used when keys must remain sorted?

TreeMap.

### 281. Which Map should be used for concurrent key-value operations?

ConcurrentHashMap.

### 282. Which collection is suitable for read-heavy and write-rare workloads?

CopyOnWriteArrayList can be suitable when snapshot iteration is acceptable.

### 283. Which collection is suitable for Producer-Consumer implementation?

BlockingQueue.

### 284. What is the difference between Collection and Collections?

| Collection | Collections |
|---|---|
| Interface | Utility class |
| Root interface for many collection types | Provides utility methods |
| Represents a group of objects | Provides sorting, searching, wrappers and other operations |

### 285. What is the difference between Iterator and ListIterator?

| Iterator | ListIterator |
|---|---|
| Works with Collection types | Works with List |
| Forward traversal | Forward and backward traversal |
| Can remove elements | Can add, remove and replace elements |
| No index information | Provides index information |

### 286. Why is ArrayList generally preferred over Vector?

ArrayList is generally preferred in single-threaded or externally synchronized scenarios because Vector's methods are synchronized and may add unnecessary overhead.

For concurrent use, choose a suitable concurrent collection or synchronization strategy instead.

### 287. Why should we program to interfaces instead of implementations?

Programming to interfaces improves flexibility.

Example:

```java
List<Integer> nums = new ArrayList<>();
```

The implementation can later be changed without changing code that depends only on List methods.

### 288. What factors should be considered while choosing a Collection?

Consider:

- Whether duplicates are allowed.
- Whether ordering is required.
- Whether sorted data is required.
- Whether random access is needed.
- Whether thread safety is required.
- Read and write frequency.
- Memory usage.
- Expected data size.

### 289. What is the difference between size() and isEmpty()?

- size() returns the number of elements.
- isEmpty() returns true if the collection contains no elements.

### 290. What is the difference between clear() and removeAll()?

- clear() removes all elements from the collection.
- removeAll() removes all elements that are also present in the specified collection.

### 291. What is the difference between retainAll() and removeAll()?

- retainAll() keeps only elements present in the specified collection.
- removeAll() removes elements present in the specified collection.

### 292. What is the difference between addAll() and containsAll()?

- addAll() adds all elements from another collection.
- containsAll() checks whether all specified elements exist in the collection.

### 293. What is the difference between shallow copy and deep copy of a Collection?

- Shallow copy creates a new collection but may share references to the same elements.
- Deep copy creates copies of the contained objects as well, according to the copying logic used.

### 294. What is the difference between clone() and copy constructor?

- clone() creates a copy using the cloning mechanism supported by the class.
- A copy constructor creates a new object using another object as input.

The exact copying depth depends on the implementation.

### 295. Why should we avoid using raw Collections?

Raw collections do not provide compile-time type safety.

They can lead to ClassCastException at runtime.

Prefer generics.

Example:

```java
List<String> names = new ArrayList<>();
```

### 296. What are Generics in Collections?

Generics allow collections to work with specified data types.

They provide compile-time type safety and reduce explicit type casting.

### 297. What is the difference between List<Object> and List<String>?

List<Object> can store objects of different types.

List<String> can store only String elements.

They are different parameterized types and are not interchangeable.

### 298. What is the Java Collections Framework?

The Java Collections Framework is a unified architecture of interfaces, implementations and algorithms for storing and manipulating groups of objects.

It provides reusable data structures and utility methods.

### 299. What are the main advantages of the Java Collections Framework?

- Reusable data structures.
- Standard interfaces.
- Ready-made implementations.
- Built-in algorithms.
- Generics and type safety.
- Easier interoperability.
- Reduced development effort.

### 300. Why is understanding internal working of Collections important for interviews?

It helps explain:

- Time complexity.
- Memory usage.
- Hashing and collisions.
- Sorting and comparison.
- Thread safety.
- Choosing the correct data structure.
- Performance trade-offs.

---