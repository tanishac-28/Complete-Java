# Fail-Fast and Fail-Safe Iterators in Java

## 1. Introduction to Iterator

An Iterator is an interface in Java used to traverse elements of a Collection one by one.

It belongs to the `java.util` package.

### Creating an Iterator

```java
ArrayList<Integer> nums = new ArrayList<>();

nums.add(10);
nums.add(20);
nums.add(30);

Iterator<Integer> iterator = nums.iterator();

while (iterator.hasNext()) {
    System.out.println(iterator.next());
}
```

### Important Iterator Methods

| Method | Description |
|---|---|
| `hasNext()` | Checks whether another element exists. |
| `next()` | Returns the next element. |
| `remove()` | Removes the last element returned by the Iterator. |
| `forEachRemaining()` | Performs an action on all remaining elements. |

### Important Points

- Iterator supports forward traversal.
- Iterator works with different Collection implementations.
- Calling `next()` when no element exists throws `NoSuchElementException`.
- Calling `remove()` without a valid preceding `next()` operation may throw `IllegalStateException`.

---

## 2. Concurrent Modification

Concurrent Modification occurs when a Collection is structurally modified while an Iterator is traversing it, outside the Iterator's supported modification methods.

Structural modification generally means adding or removing elements or otherwise changing the collection's structure.

### Example

```java
ArrayList<Integer> nums = new ArrayList<>();

nums.add(10);
nums.add(20);
nums.add(30);

Iterator<Integer> iterator = nums.iterator();

while (iterator.hasNext()) {

    Integer num = iterator.next();

    if (num == 20) {
        nums.remove(Integer.valueOf(20));
    }
}
```

This code may throw `ConcurrentModificationException`.

### Structural Modification

Examples:

- `add()`
- `remove()`
- `clear()`
- Adding or deleting elements.

### Non-Structural Modification

Example:

```java
nums.set(0, 100);
```

In ArrayList, `set()` replaces an existing element without changing the collection's size or structure.

Updating a field inside an existing object is also not a structural modification of the collection.

### Important Points

- Concurrent Modification does not necessarily mean multiple threads.
- It can happen within a single thread.
- Directly modifying a collection during Iterator traversal can violate the Iterator's expected modification state.
- Not every modification causes an exception.

---

## 3. Fail-Fast Iterator

A Fail-Fast Iterator attempts to detect unexpected structural modifications during iteration.

When it detects such a modification, it generally throws `ConcurrentModificationException`.

### Example

```java
ArrayList<Integer> nums = new ArrayList<>();

nums.add(10);
nums.add(20);
nums.add(30);

Iterator<Integer> iterator = nums.iterator();

while (iterator.hasNext()) {

    Integer num = iterator.next();

    if (num == 20) {
        nums.add(40);
    }

    System.out.println(num);
}
```

### How It Works

Fail-Fast Iterators commonly use modification counters to detect unexpected changes.

The main internal concepts are:

1. `modCount`
2. `expectedModCount`

These are implementation details, not public Iterator methods.

### Important Characteristics

- Detects unexpected structural modifications on a best-effort basis.
- Generally throws `ConcurrentModificationException` when a mismatch is detected.
- Does not prevent modifications.
- Does not guarantee thread safety.
- Does not guarantee detection in every situation.

---

## 4. Internal Working: modCount and expectedModCount

### A. modCount

`modCount` is an internal field used by several Collection implementations to track structural modifications.

For example, ArrayList maintains a modification counter.

Conceptually:

```text
ArrayList = [10, 20, 30]

modCount = 3
```

After adding another element:

```java
nums.add(40);
```

Conceptually:

```text
ArrayList = [10, 20, 30, 40]

modCount = 4
```

The exact initial value and increment behaviour depend on the implementation.

### B. expectedModCount

When an Iterator is created, it typically records the current modification count.

Conceptually:

```text
modCount = 3

Iterator Created

expectedModCount = 3
```

### C. Comparison

Suppose the collection is modified directly after Iterator creation.

```text
modCount = 4

expectedModCount = 3
```

The Iterator may detect the mismatch during a relevant operation.

Conceptual representation:

```java
if (modCount != expectedModCount) {
    throw new ConcurrentModificationException();
}
```

This is a simplified explanation, not the exact source code of every Iterator implementation.

### D. What Happens with Iterator.remove()?

When an Iterator performs its own supported removal operation, its expected modification count is updated to match the collection's modification count.

Therefore, the Iterator can continue traversing safely.

### Important Points

- `modCount` belongs to the collection implementation.
- `expectedModCount` belongs to the Iterator implementation.
- Both are internal implementation details.
- They are not accessible through normal public APIs.
- Their exact implementation varies across Collection classes.

---

## 5. ConcurrentModificationException

`ConcurrentModificationException` is an unchecked exception in Java.

Package:

```java
java.util.ConcurrentModificationException
```

It is generally thrown when an Iterator detects an unexpected modification of the underlying collection.

### Common Causes

1. Calling `add()` directly during Iterator traversal.
2. Calling `remove()` directly during Iterator traversal.
3. Modifying a collection inside an enhanced for-loop.
4. Another thread structurally modifying a non-thread-safe collection during traversal.

### Example

```java
ArrayList<Integer> nums = new ArrayList<>();

nums.add(10);
nums.add(20);
nums.add(30);

for (Integer num : nums) {

    if (num == 20) {
        nums.remove(num);
    }
}
```

This may throw `ConcurrentModificationException`.

### Important Points

- It is a RuntimeException.
- It is not a checked exception.
- It is not exclusive to multiple-thread environments.
- It is a bug-detection mechanism, not a concurrency-control mechanism.
- Its occurrence is not guaranteed in every concurrent modification scenario.

---

## 6. Fail-Safe Iterator

Fail-Safe is a commonly used informal term in Java.

Java does not provide an official `FailSafeIterator` interface.

The term is generally used for Iterators that can continue traversal despite certain modifications to their underlying collection.

Two important approaches are:

1. Snapshot-based Iteration.
2. Weakly Consistent Iteration.

### A. Snapshot-Based Iterator

A snapshot-based Iterator traverses a snapshot of the collection's data.

Example:

`CopyOnWriteArrayList`

When an Iterator is created, it captures the current backing array.

Later modifications do not change the Iterator's snapshot.

### Example

```java
CopyOnWriteArrayList<Integer> nums =
        new CopyOnWriteArrayList<>();

nums.add(10);
nums.add(20);
nums.add(30);

Iterator<Integer> iterator = nums.iterator();

nums.add(40);

while (iterator.hasNext()) {
    System.out.println(iterator.next());
}
```

Output:

```text
10
20
30
```

The Iterator does not see `40` because it was added after the snapshot was created.

### B. Weakly Consistent Iterator

A weakly consistent Iterator can operate while the underlying collection is being modified.

It may reflect some modifications made after Iterator creation.

It does not guarantee a fixed snapshot.

Example:

`ConcurrentHashMap`

### Important Points

- Snapshot-based and weakly consistent Iterators are different.
- Both generally tolerate supported concurrent modifications without throwing `ConcurrentModificationException`.
- Their visibility guarantees depend on the specific collection implementation.

---

## 7. CopyOnWriteArrayList Internal Working

`CopyOnWriteArrayList` is a thread-safe implementation of the List interface.

Package:

```java
java.util.concurrent.CopyOnWriteArrayList
```

Its main principle is:

**Whenever a modification is performed, a new backing array is created instead of modifying the existing array in place.**

### Internal Working

Initially:

```text
Old Array:

[10, 20, 30]
```

When an element is added:

```java
nums.add(40);
```

A new array is created.

```text
Old Array:

[10, 20, 30]

New Array:

[10, 20, 30, 40]
```

The collection starts using the new array.

An Iterator created before the modification continues reading from the old array.

### Advantages

- Thread-safe operations.
- Snapshot-based traversal.
- Iteration does not throw CME because of concurrent modifications.
- Readers do not need to lock the collection for traversal.

### Disadvantages

- Every write involves copying the backing array.
- More memory may be required.
- Frequent modifications can be expensive.

### Best Use Cases

- Read-heavy applications.
- Situations where modifications are infrequent.
- Applications where stable snapshot traversal is useful.

### Important Point

The Iterator of CopyOnWriteArrayList does not support `remove()`, `set()` or `add()`.

Calling these methods throws `UnsupportedOperationException`.

---

## 8. Fail-Fast vs Fail-Safe

| Feature | Fail-Fast | Fail-Safe |
|---|---|---|
| Official Java term | No | No |
| Main behaviour | Attempts to detect unexpected structural modification | Tolerates certain modifications |
| Exception | May throw CME | Generally does not throw CME for supported modifications |
| Traversal | Usually backed by the original collection | Snapshot or weakly consistent view |
| Memory | Usually no snapshot copy | Snapshot implementations require additional storage |
| Example | ArrayList, HashMap | CopyOnWriteArrayList, ConcurrentHashMap |
| Modification visibility | Depends on Iterator and detection | Depends on snapshot or weak consistency |
| Thread safety | Not guaranteed | Depends on the collection implementation |

### Important Difference

CopyOnWriteArrayList uses snapshot-based iteration.

ConcurrentHashMap uses weakly consistent iteration.

Both are commonly grouped under the informal Fail-Safe category, but their internal behaviour is different.

---

## 9. Iterator Behaviour in Different Collections

| Collection | Iterator Behaviour |
|---|---|
| ArrayList | Fail-Fast |
| LinkedList | Fail-Fast |
| HashSet | Fail-Fast |
| LinkedHashSet | Fail-Fast |
| TreeSet | Fail-Fast |
| HashMap | Fail-Fast |
| LinkedHashMap | Fail-Fast |
| TreeMap | Fail-Fast |
| Vector | Fail-Fast |
| Stack | Fail-Fast |
| CopyOnWriteArrayList | Snapshot-Based |
| CopyOnWriteArraySet | Snapshot-Based |
| ConcurrentHashMap | Weakly Consistent |
| ConcurrentLinkedQueue | Weakly Consistent |

Note: Fail-Fast behaviour is best-effort. It should not be relied upon for program correctness.

---

## 10. Safe Ways to Remove Elements During Iteration

There are several ways to safely remove elements while traversing a collection.

### A. Iterator.remove()

The recommended approach when using an Iterator directly.

```java
ArrayList<Integer> nums = new ArrayList<>();

nums.add(10);
nums.add(20);
nums.add(30);

Iterator<Integer> iterator = nums.iterator();

while (iterator.hasNext()) {

    Integer num = iterator.next();

    if (num == 20) {
        iterator.remove();
    }
}

System.out.println(nums);
```

Output:

```text
[10, 30]
```

Important Points:

- Removes the last element returned by `next()`.
- Updates the Iterator's expected modification count where applicable.
- Calling remove twice without another next() may throw `IllegalStateException`.

### B. removeIf()

Introduced in Java 8.

It removes elements that satisfy a given condition.

```java
ArrayList<Integer> nums = new ArrayList<>();

nums.add(10);
nums.add(15);
nums.add(20);
nums.add(25);

nums.removeIf(num -> num % 2 == 0);

System.out.println(nums);
```

Output:

```text
[15, 25]
```

Advantages:

- Short and readable.
- Useful for conditional removal.
- Avoids manually managing an Iterator.

### C. ListIterator.remove()

ListIterator also supports safe removal.

```java
ListIterator<Integer> iterator = nums.listIterator();

while (iterator.hasNext()) {

    Integer num = iterator.next();

    if (num == 20) {
        iterator.remove();
    }
}
```

### Important Point

Do not directly modify a normal ArrayList using `list.remove()` while its Iterator is traversing it.

---

## 11. ListIterator

`ListIterator` is an interface that extends Iterator.

It is available for List implementations.

Unlike Iterator, ListIterator supports both forward and backward traversal.

### Important Methods

| Method | Description |
|---|---|
| `hasNext()` | Checks for the next element. |
| `next()` | Returns the next element. |
| `hasPrevious()` | Checks for the previous element. |
| `previous()` | Returns the previous element. |
| `nextIndex()` | Returns the index of the next element. |
| `previousIndex()` | Returns the index of the previous element. |
| `add()` | Inserts an element at the current cursor position. |
| `set()` | Replaces the last element returned by next() or previous(). |
| `remove()` | Removes the last element returned by next() or previous(). |

### Example

```java
ArrayList<String> names = new ArrayList<>();

names.add("Amit");
names.add("Rahul");
names.add("Priya");

ListIterator<String> iterator = names.listIterator();

System.out.println("Forward:");

while (iterator.hasNext()) {
    System.out.println(iterator.next());
}

System.out.println("Backward:");

while (iterator.hasPrevious()) {
    System.out.println(iterator.previous());
}
```

Output:

```text
Forward:
Amit
Rahul
Priya

Backward:
Priya
Rahul
Amit
```

### Iterator vs ListIterator

| Feature | Iterator | ListIterator |
|---|---|---|
| Traversal | Forward | Forward and backward |
| Available for | Collection implementations | List implementations |
| `hasNext()` | Yes | Yes |
| `next()` | Yes | Yes |
| `remove()` | Yes | Yes |
| `hasPrevious()` | No | Yes |
| `previous()` | No | Yes |
| `add()` | No | Yes |
| `set()` | No | Yes |
| Index methods | No | Yes |

---

## 12. Important Edge Cases

### Case 1: Using set() During Iteration

```java
nums.set(0, 100);
```

In ArrayList, set() is non-structural.

It does not increment the structural modification counter.

Therefore, it generally does not cause CME.

### Case 2: Using Iterator.remove()

```java
iterator.next();
iterator.remove();
```

This is a supported way to remove an element during iteration.

### Case 3: Direct Modification After Iterator Creation

```java
Iterator<Integer> iterator = nums.iterator();

nums.add(50);

iterator.next();
```

The Iterator may detect the modification and throw CME.

### Case 4: CopyOnWriteArrayList Modification

```java
Iterator<Integer> iterator = nums.iterator();

nums.add(50);
```

The Iterator continues using its original snapshot.

### Case 5: Multiple Threads

When one thread traverses a non-thread-safe collection and another modifies it, the Iterator may detect the modification.

However, Fail-Fast is not a replacement for synchronization.

### Case 6: ConcurrentHashMap

ConcurrentHashMap provides weakly consistent Iterators.

They can continue traversing during concurrent modifications.

They may reflect some changes, but they do not guarantee a snapshot.

---

## 13. Time Complexity

| Operation | Typical Time Complexity |
|---|---|
| Iterator creation | O(1) |
| Iterator.hasNext() | O(1) |
| ArrayList Iterator.next() | O(1) |
| ArrayList Iterator.remove() | O(n) worst case |
| ArrayList.removeIf() | O(n) typical |
| CopyOnWriteArrayList read | O(1) |
| CopyOnWriteArrayList write | O(n) |
| HashMap Iterator traversal | O(capacity + size) |
| ConcurrentHashMap Iterator traversal | Depends on map size and internal structure |

Complexities are typical implementation characteristics, not universal guarantees for every collection.

---

## 14. Key Interview Points

1. Fail-Fast is a best-effort mechanism.
2. Concurrent Modification does not require multiple threads.
3. `modCount` tracks structural modifications in relevant collection implementations.
4. `expectedModCount` stores the modification count expected by an Iterator.
5. Iterator.remove() is a supported way to remove elements during traversal.
6. CopyOnWriteArrayList uses snapshot-based Iterators.
7. ConcurrentHashMap uses weakly consistent Iterators.
8. Fail-Safe is an informal term, not an official Java interface.
9. Enhanced for-loops use Iterator-based traversal for Iterable collections.
10. ConcurrentModificationException is an unchecked exception.
11. ArrayList.set() is non-structural.
12. CopyOnWriteArrayList is useful for read-heavy workloads.
13. Snapshot-based Iterators do not see later changes.
14. Weakly consistent Iterators may reflect some concurrent changes.
15. Fail-Fast does not provide thread safety.

---

## 15. Quick Revision

| Concept | Meaning |
|---|---|
| Iterator | Traverses collection elements |
| Concurrent Modification | Structural modification during traversal |
| Fail-Fast | Attempts to detect unexpected modification |
| modCount | Internal structural modification counter |
| expectedModCount | Iterator's expected modification count |
| ConcurrentModificationException | Exception for detected unexpected modification |
| Fail-Safe | Informal term for modification-tolerant Iterators |
| CopyOnWriteArrayList | Snapshot-based iteration |
| ConcurrentHashMap | Weakly consistent iteration |
| Iterator.remove() | Safe removal through Iterator |
| removeIf() | Conditional element removal |
| ListIterator | Bidirectional traversal |

---

## Conclusion

Fail-Fast and modification-tolerant Iterators are important concepts in Java Collections Framework.

Fail-Fast Iterators help detect unexpected structural modifications, whereas snapshot-based and weakly consistent Iterators support traversal during certain modifications.

Understanding `modCount`, `expectedModCount`, ConcurrentModificationException, CopyOnWriteArrayList and ConcurrentHashMap is essential for writing reliable Java collection-based applications.