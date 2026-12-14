# Day 3 – Java Collections Framework Interview Questions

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