# Fail-Fast and Fail-Safe Iterators – Interview Questions

## Basic Level

### 1. What is an Iterator in Java?

An Iterator is an interface used to traverse elements of a Collection one by one.

### 2. What are the main methods of Iterator?

- `hasNext()`
- `next()`
- `remove()`
- `forEachRemaining()`

### 3. What is Concurrent Modification?

Concurrent Modification occurs when a Collection is structurally modified while an Iterator is traversing it, outside the Iterator's supported modification methods.

### 4. What is a Fail-Fast Iterator?

A Fail-Fast Iterator attempts to detect unexpected structural modifications and generally throws `ConcurrentModificationException` when it detects them.

### 5. What is a Fail-Safe Iterator?

Fail-Safe is an informal term for Iterators that tolerate certain modifications during traversal, usually through snapshot-based or weakly consistent behaviour.

### 6. Is Fail-Safe an official Java interface?

No. Java does not provide an official `FailSafeIterator` interface.

### 7. What is ConcurrentModificationException?

It is an unchecked exception thrown when an Iterator detects an unexpected modification of its underlying Collection.

### 8. Does Concurrent Modification require multiple threads?

No. It can occur within a single thread when a Collection is directly modified during Iterator traversal.

### 9. Which package contains ConcurrentModificationException?

`java.util`

### 10. Which collections commonly provide Fail-Fast Iterators?

- ArrayList
- LinkedList
- HashMap
- HashSet
- TreeMap
- TreeSet
- Vector

---

## Intermediate Level

### 11. What is modCount in Java?

`modCount` is an internal modification counter used by several Collection implementations to track structural modifications.

### 12. What is expectedModCount?

It is an internal counter maintained by certain Iterators to track the modification count they expect from the underlying Collection.

### 13. How do modCount and expectedModCount work together?

When an Iterator is created, it records the current modification count.

If an unexpected structural modification occurs, the collection's modification count may differ from the Iterator's expected count.

The Iterator may then throw `ConcurrentModificationException`.

### 14. Why does Iterator.remove() not normally throw ConcurrentModificationException?

Because the Iterator's own remove() operation updates its expected modification count after performing the supported removal.

### 15. Why can direct remove() cause ConcurrentModificationException?

Direct removal modifies the Collection without updating the Iterator's expected modification count.

### 16. Does set() cause ConcurrentModificationException in ArrayList?

Normally, no. ArrayList.set() is a non-structural modification because it replaces an existing element without changing the Collection's structure.

### 17. Is enhanced for-loop related to Iterator?

Yes. Enhanced for-loop uses an Iterator internally when traversing an object implementing Iterable.

### 18. What is CopyOnWriteArrayList?

It is a thread-safe implementation of List that creates a new backing array when modifications are performed.

### 19. How does CopyOnWriteArrayList Iterator work?

Its Iterator uses a snapshot of the backing array available when the Iterator is created.

Later modifications are not visible to that Iterator.

### 20. Why is CopyOnWriteArrayList suitable for read-heavy applications?

Because reading and iteration do not require copying the array, while modifications create a new array.

It is useful when reads are frequent and writes are comparatively rare.

---

## Advanced Level

### 21. What is the difference between snapshot-based and weakly consistent Iterators?

Snapshot-based Iterators traverse a fixed snapshot of the collection.

Weakly consistent Iterators can reflect some modifications made during traversal but do not guarantee a fixed snapshot.

### 22. Is ConcurrentHashMap Iterator Fail-Fast?

No. ConcurrentHashMap provides weakly consistent Iterators.

### 23. Does ConcurrentHashMap Iterator throw ConcurrentModificationException?

It does not throw CME because of concurrent modifications supported by its design.

### 24. Does CopyOnWriteArrayList Iterator support remove()?

No. Its snapshot-based Iterator does not support remove(), add() or set().

These operations throw `UnsupportedOperationException`.

### 25. What happens when an element is added after creating a CopyOnWriteArrayList Iterator?

The existing Iterator continues traversing its original snapshot and does not see the newly added element.

### 26. Why is CopyOnWriteArrayList expensive for write operations?

Because each modification creates a new backing array and copies the existing elements.

### 27. Is Fail-Fast behaviour guaranteed?

No. Fail-Fast detection is best-effort and should not be relied upon for program correctness.

### 28. Is ArrayList thread-safe?

No. ArrayList is not synchronized and does not provide thread safety for concurrent modifications.

### 29. Is Vector Fail-Fast or Fail-Safe?

Vector's Iterator is Fail-Fast. Its individual methods are synchronized, but its Iterator is not a snapshot-based thread-safe traversal mechanism.

### 30. Can ConcurrentModificationException occur even when only one thread is used?

Yes. Directly modifying a Collection during Iterator traversal in the same thread can cause it.

---

## Scenario-Based Questions

### 31. What happens in the following code?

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

**Answer:**

The code may throw ConcurrentModificationException because the Collection is directly modified during Iterator traversal.

### 32. How can you safely remove an element while using Iterator?

**Answer:**

Use Iterator.remove() instead of directly calling Collection.remove().

```java
Iterator<Integer> iterator = nums.iterator();

while (iterator.hasNext()) {

    Integer num = iterator.next();

    if (num == 20) {
        iterator.remove();
    }
}
```

### 33. What will be the output?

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

**Answer:**

```text
10
20
30
```

The Iterator uses the snapshot created before adding 40.

### 34. What happens when remove() is called twice without calling next() again?

**Answer:**

It throws `IllegalStateException` for standard Iterator implementations that enforce the Iterator contract.

### 35. What happens if next() is called when no element is available?

**Answer:**

It throws `NoSuchElementException`.

### 36. What happens when set() is used during ArrayList iteration?

**Answer:**

It normally does not cause ConcurrentModificationException because set() is a non-structural modification.

### 37. Which Iterator should be preferred when an application has frequent reads and very few writes?

**Answer:**

CopyOnWriteArrayList can be a suitable choice because it provides snapshot-based traversal and efficient reads.

### 38. Which Iterator is suitable when multiple threads modify a Map while another thread traverses it?

**Answer:**

ConcurrentHashMap provides weakly consistent Iterators and is designed for concurrent access.

### 39. Why should ConcurrentModificationException not be used for thread synchronization?

**Answer:**

Because Fail-Fast detection is best-effort. It does not prevent concurrent modifications or guarantee that every modification will be detected.

### 40. What is the difference between Iterator and ListIterator?

**Answer:**

Iterator supports forward traversal, whereas ListIterator supports both forward and backward traversal.

ListIterator also supports add(), set() and index-related methods.

---

## Important Interview Comparison

| Feature | Fail-Fast | Snapshot-Based | Weakly Consistent |
|---|---|---|---|
| Example | ArrayList | CopyOnWriteArrayList | ConcurrentHashMap |
| CME | May throw | No CME due to concurrent modifications | No CME due to concurrent modifications |
| Snapshot | No | Yes | No |
| Later modifications visible | Not guaranteed | No | May be visible |
| Main purpose | Detect unexpected modification | Stable snapshot traversal | Concurrent traversal |

---

## Quick Revision

1. Iterator is used for Collection traversal.
2. Concurrent Modification can occur in a single thread.
3. Fail-Fast Iterators attempt to detect structural modifications.
4. `modCount` tracks structural modifications in relevant implementations.
5. `expectedModCount` tracks the Iterator's expected modification count.
6. ConcurrentModificationException is an unchecked exception.
7. Iterator.remove() is a supported removal mechanism.
8. CopyOnWriteArrayList uses snapshot-based Iterators.
9. ConcurrentHashMap uses weakly consistent Iterators.
10. Fail-Fast detection is best-effort.
11. Fail-Safe is not an official Java interface.
12. ListIterator supports bidirectional traversal.

---

## Conclusion

Understanding Fail-Fast and modification-tolerant Iterators is important for writing reliable Java applications.

Interviewers commonly test these concepts through internal working, exception scenarios, concurrent collections and safe removal techniques.