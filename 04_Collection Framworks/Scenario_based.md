# Java Collections Framework – Day 3
## Scenario-Based Interview Questions

**Topics Covered:**
1. Collection Framework Architecture
2. Iterable, Iterator and ListIterator
3. ArrayList
4. ArrayList Internal Resizing
5. LinkedList
6. Vector and Stack
7. Collection Comparison
8. Choosing the Right Collection

---

## Section 1: Collection Framework Architecture

### Q1. You need to store multiple student records in Java. Which collection interface would you use?

**Answer:** It depends on the requirement.

- `List` – If duplicates and insertion order matter.
- `Set` – If duplicate values are not allowed.
- `Queue` – If elements must be processed in a particular order.
- `Map` – If records need key-value associations.

### Q2. A developer assumes that Map is a child interface of Collection. Is this correct?

**Answer:** No.

`Map` is part of the Java Collections Framework, but it does not extend the `Collection` interface.

### Q3. You want to use sorting, searching and reversing utility methods on a List. Which class should you use?

**Answer:** `Collections`.

It provides utility methods such as:

- `Collections.sort()`
- `Collections.reverse()`
- `Collections.shuffle()`
- `Collections.binarySearch()`

### Q4. You want to traverse a collection using an enhanced for loop. Which interface makes this possible?

**Answer:** `Iterable`.

The `Iterable` interface provides the `iterator()` method.

---

## Section 2: Iterable, Iterator and ListIterator

### Q5. You are iterating over an ArrayList and want to remove an element safely during iteration. What should you use?

**Answer:** Use `Iterator.remove()`.

It safely removes the current element through the iterator.

### Q6. You want to traverse a list both forward and backward. Which interface should you use?

**Answer:** `ListIterator`.

It supports:
- `hasNext()`
- `next()`
- `hasPrevious()`
- `previous()`
- `add()`
- `set()`
- `remove()`

### Q7. You are working with a collection that is not a List. Can you use ListIterator?

**Answer:** No.

`ListIterator` is designed specifically for List implementations.

For general collections, use `Iterator`.

### Q8. You modify an ArrayList directly using `list.remove()` while iterating with an Iterator. What can happen?

**Answer:** It can cause `ConcurrentModificationException`.

Use `Iterator.remove()` for removal during iteration.

### Q9. You need to replace the current element while traversing a list. Which method can help?

**Answer:** `ListIterator.set()`.

It replaces the last element returned by `next()` or `previous()`.

---

## Section 3: ArrayList

### Q10. You are developing a student management application. You frequently access student records by index. Which collection should you choose?

**Answer:** `ArrayList`.

It provides O(1) time complexity for indexed access.

### Q11. You frequently insert elements at the beginning of an ArrayList. Is it an efficient choice?

**Answer:** No.

Inserting at the beginning requires shifting existing elements.

Time complexity: O(n).

A LinkedList may be more suitable when frequent operations happen at the ends.

### Q12. Your ArrayList contains 100 elements. You want to replace the element at index 5 without changing the list size. Which method should you use?

**Answer:** `set(5, value)`.

It replaces the existing element.

### Q13. You want to insert a new element at index 5 without replacing the existing element. Which method should you use?

**Answer:** `add(5, value)`.

Existing elements from that position shift to the right.

### Q14. You know in advance that an ArrayList will contain approximately 10,000 elements. How can you reduce resizing operations?

**Answer:** Initialize it with an estimated capacity.

```java
ArrayList<Integer> list = new ArrayList<>(10000);
```

This can reduce internal resizing.

### Q15. You have an ArrayList with capacity 50 but only 10 elements. What will `size()` return?

**Answer:** 10.

Capacity represents internal storage, while size represents the actual number of elements.

---

## Section 4: ArrayList Internal Resizing

### Q16. An ArrayList becomes full and another element is added. What happens?

**Answer:** The ArrayList grows its internal backing array.

A larger array is allocated and existing elements are copied into it.

### Q17. Does ArrayList have a fixed capacity?

**Answer:** No.

It dynamically grows when required.

### Q18. Why is ArrayList insertion at the end considered amortized O(1)?

**Answer:** Most insertions require constant time.

Occasionally, resizing requires copying elements, which takes O(n).

Across many insertions, the average cost per insertion is amortized O(1).

### Q19. You repeatedly add elements to an ArrayList without specifying capacity. Can resizing affect performance?

**Answer:** Yes.

Repeated resizing and copying can introduce overhead.

If the expected size is known, pre-sizing can reduce that overhead.

### Q20. Is the exact ArrayList growth factor guaranteed by the Java API?

**Answer:** No.

The growth strategy is an implementation detail.

In common OpenJDK implementations, growth is approximately 1.5 times the old capacity.

---

## Section 5: LinkedList

### Q21. You are implementing a queue where elements are frequently added at the end and removed from the beginning. Which collection can you use?

**Answer:** `LinkedList`.

It supports efficient `addLast()` and `removeFirst()` operations.

### Q22. You frequently access elements using their indexes in a LinkedList. Is this a good choice?

**Answer:** No.

LinkedList must traverse nodes to reach an indexed position.

Indexed access takes O(n).

### Q23. You need to insert an element at the beginning of a LinkedList. Which method should you use?

**Answer:** `addFirst()`.

It takes O(1) time.

### Q24. You need to remove the last element of a LinkedList. Which method should you use?

**Answer:** `removeLast()`.

It takes O(1) time.

### Q25. You are implementing a music playlist where you frequently move between neighboring songs. Is LinkedList automatically the best choice?

**Answer:** Not necessarily.

LinkedList supports efficient movement between neighboring nodes once positioned, but it has extra memory overhead and poor cache locality.

ArrayList may still perform better in many practical workloads.

### Q26. Can LinkedList be used as both a List and a Queue?

**Answer:** Yes.

LinkedList implements both `List` and `Deque`.

---

## Section 6: Vector and Stack

### Q27. Multiple threads access a Vector. Why might Vector be considered safer than ArrayList for individual operations?

**Answer:** Vector's methods are synchronized.

This provides method-level synchronization.

However, compound operations involving multiple method calls may still require external synchronization.

### Q28. You need a modern stack implementation. Should you use Stack or ArrayDeque?

**Answer:** Prefer `ArrayDeque`.

It is generally recommended over the legacy Stack class for stack operations.

### Q29. You need to implement Last-In-First-Out behavior. Which methods are used by Stack?

**Answer:**

- `push()` – Adds an element.
- `pop()` – Removes and returns the top element.
- `peek()` – Returns the top element without removing it.

### Q30. You want to find the position of an element in Stack. Which method can you use?

**Answer:** `search()`.

It returns a 1-based position measured from the top.

If the element is absent, it returns `-1`.

### Q31. Does synchronization make Vector automatically safe for every multi-step operation?

**Answer:** No.

Individual synchronized methods do not automatically make a sequence of operations atomic.

External synchronization may be required.

---

## Section 7: Comparing Collections

### Q32. You need fast random access and frequent retrieval by index. Which is better: ArrayList or LinkedList?

**Answer:** ArrayList.

Indexed access is O(1), while LinkedList indexed access is O(n).

### Q33. You frequently add and remove elements from both ends. Which collection is suitable?

**Answer:** LinkedList or ArrayDeque.

For a modern general-purpose deque, ArrayDeque is often the preferred option.

### Q34. You need a collection that supports duplicates and maintains insertion order. Which should you choose?

**Answer:** ArrayList or LinkedList.

Both allow duplicates and preserve insertion order.

### Q35. You need a synchronized legacy List implementation. Which option is available?

**Answer:** Vector.

However, for new applications, other synchronization approaches may be more appropriate.

### Q36. You need stack behavior but do not need the legacy Stack class. What should you use?

**Answer:** ArrayDeque.

Use `push()`, `pop()` and `peek()`.

---

## Section 8: Choosing the Right Collection

### Q37. You are building an online shopping cart. Customers can add multiple products, including the same product more than once. Which collection can store the items?

**Answer:** ArrayList.

It allows duplicate elements and maintains insertion order.

### Q38. You are building a browser history feature. You need to move backward and forward through visited pages. Which collection interface is useful?

**Answer:** `ListIterator` can support bidirectional traversal of a List.

The actual browser history design may require additional logic to manage navigation and new visits.

### Q39. You are processing customer requests in FIFO order. Which data structure should you choose?

**Answer:** Queue.

A queue follows First-In-First-Out behavior.

### Q40. You are implementing an undo feature where the latest action must be undone first. Which data structure is appropriate?

**Answer:** Stack behavior.

Use `ArrayDeque` with `push()` and `pop()`.

### Q41. You are building a task scheduler where tasks are processed according to priority rather than insertion order. Would ArrayList be the best choice?

**Answer:** Not necessarily.

A `PriorityQueue` is more suitable when the highest-priority or lowest-priority element must be retrieved efficiently.

### Q42. You need a collection that supports insertion and removal at both ends. Which interface should you consider?

**Answer:** `Deque`.

It supports operations at both the front and rear.

---

## Section 9: Advanced Interview Scenarios

### Q43. A developer says LinkedList insertion is always O(1). Is this statement correct?

**Answer:** No.

Insertion at a known node or at either end can be O(1).

However, finding an indexed position requires O(n) traversal.

### Q44. A developer says ArrayList insertion at the end is always O(1). Is this completely correct?

**Answer:** No.

It is amortized O(1).

An insertion that triggers resizing can take O(n).

### Q45. You need to remove multiple elements from a list while traversing it. What is a safe approach?

**Answer:** Use an Iterator and call `iterator.remove()` after `next()` identifies an element that should be removed.

### Q46. You want to traverse a list in reverse order. Which option is appropriate?

**Answer:** Use `ListIterator` starting at `list.size()`.

Then repeatedly call `hasPrevious()` and `previous()`.

### Q47. You need a collection with efficient indexed access but also want to insert elements frequently in the middle. Which collection should you choose?

**Answer:** There is no universally best choice.

ArrayList provides fast indexed access but middle insertion requires shifting.

LinkedList avoids shifting after reaching the insertion point, but reaching that position costs O(n).

The correct choice depends on the access and modification pattern.

### Q48. You need a collection for a large dataset where memory overhead matters. Is LinkedList always a good choice?

**Answer:** No.

LinkedList stores additional node references and has poorer cache locality.

ArrayList is often more memory-efficient.

### Q49. You need to perform a sequence of operations on a shared Vector where the entire sequence must be atomic. Are synchronized Vector methods sufficient?

**Answer:** Not necessarily.

Synchronize the complete compound operation using the appropriate shared lock.

### Q50. You are designing a system and need to select between ArrayList, LinkedList, Vector and Stack. What factors should guide your decision?

**Answer:**

Consider:

1. Indexed access frequency.
2. Insertion and deletion positions.
3. Whether duplicates are allowed.
4. Whether insertion order matters.
5. Thread-safety requirements.
6. Memory usage.
7. Required data structure behavior.
8. Actual workload and performance measurements.

There is no single best collection for every situation.

---

## Final Interview Revision

| Requirement | Suitable choice |
|---|---|
| Fast indexed access | ArrayList |
| Frequent operations at both ends | ArrayDeque / LinkedList |
| Stack behavior | ArrayDeque |
| FIFO processing | Queue / ArrayDeque |
| Bidirectional List traversal | ListIterator |
| Safe removal during iteration | Iterator.remove() |
| Legacy synchronized List | Vector |
| Dynamic array | ArrayList |
| Duplicate elements | ArrayList / LinkedList |
| Priority-based processing | PriorityQueue |

---

## Important Complexity Revision

| Operation | ArrayList | LinkedList |
|---|---:|---:|
| get(index) | O(1) | O(n) |
| Add at end | Amortized O(1) | O(1) |
| Add at beginning | O(n) | O(1) |
| Remove at beginning | O(n) | O(1) |
| Remove at end | O(1) | O(1) |
| Search by value | O(n) | O(n) |
| Insert at known position | O(n) due to shifting | O(1) after reaching node |

**Note:** Complexity describes the usual implementation behavior. Actual performance also depends on memory layout, cache locality and workload.

---
