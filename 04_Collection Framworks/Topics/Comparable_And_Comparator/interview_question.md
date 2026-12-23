# Comparable and Comparator – Interview Questions

## Basic Level

### 1. What is Comparable in Java?

- Comparable is an interface available in the `java.lang` package.
- It defines the natural ordering of objects.
- It uses the `compareTo()` method.

### 2. What is Comparator in Java?

- Comparator is an interface available in the `java.util` package.
- It defines custom ordering of objects.
- It uses the `compare()` method.

### 3. What is the difference between Comparable and Comparator?

| Comparable | Comparator |
|---|---|
| Natural ordering | Custom ordering |
| `compareTo()` | `compare()` |
| Implemented inside the class | Can be defined outside the class |
| Generally one natural order | Multiple custom orders |

### 4. What does compareTo() return?

- Negative: Current object is smaller.
- Zero: Both objects are equivalent according to comparison.
- Positive: Current object is greater.

### 5. What does compare() return?

- Negative: First object is smaller.
- Zero: Both objects are equivalent according to comparison.
- Positive: First object is greater.

### 6. Can we use Comparable and Comparator together?

Yes. A class can implement Comparable for natural ordering while Comparator provides alternative sorting strategies.

### 7. Is Comparator a functional interface?

Yes. Comparator is a functional interface because it has one abstract method: `compare()`.

### 8. Can we use Lambda Expressions with Comparator?

Yes.

```java
Comparator<Integer> c =
    (a, b) -> Integer.compare(a, b);
```

### 9. Can we sort objects without implementing Comparable?

Yes. We can provide an external Comparator.

### 10. What happens if objects are not Comparable and no Comparator is provided?

Natural sorting generally throws `ClassCastException`.

---

## Intermediate Level

### 11. What is natural ordering?

Natural ordering is the default sorting order defined by a class through Comparable.

### 12. What is custom ordering?

Custom ordering is an alternative sorting order defined using Comparator.

### 13. What is the difference between comparing() and comparingInt()?

- `comparing()` creates a Comparator using a Comparable key.
- `comparingInt()` creates a Comparator using an integer key.

### 14. What is thenComparing()?

It adds a secondary sorting condition when the primary comparison returns zero.

### 15. What does reversed() do?

It reverses the ordering of a Comparator.

### 16. What is nullsFirst()?

It places null values before non-null values.

### 17. What is nullsLast()?

It places null values after non-null values.

### 18. What is the difference between Collections.sort() and List.sort()?

- `Collections.sort()` is a utility method.
- `List.sort()` is a default method of the List interface.
- Both can sort lists using natural ordering or a supplied Comparator.

### 19. Can we sort objects by multiple fields?

Yes. We can use `thenComparing()`.

```java
Comparator<Student> c =
    Comparator.comparingInt((Student s) -> s.marks)
              .thenComparing(s -> s.name);
```

### 20. Why should we use Integer.compare() instead of subtraction?

Subtraction can cause integer overflow. `Integer.compare()` safely compares integer values.

---

## Advanced Level

### 21. What happens when compareTo() returns zero?

It means both objects are equivalent according to their natural ordering.

### 22. What happens when Comparator returns zero in TreeSet?

TreeSet treats the elements as equivalent and does not insert the second element.

### 23. What happens when Comparator returns zero in TreeMap?

TreeMap treats the keys as equivalent. A subsequent put() replaces the existing value.

### 24. Can two different objects be considered equal by Comparator?

Yes. Comparator can return zero even when `equals()` returns false.

### 25. What is consistency with equals()?

An ordering is consistent with equals when comparison returns zero exactly for objects that are equal according to `equals()`.

### 26. Is consistency with equals() mandatory?

No. However, it is strongly recommended, especially when using TreeSet and TreeMap.

### 27. What are the important Comparator contracts?

1. Sign consistency.
2. Transitivity.
3. Consistency of zero comparisons.

### 28. What happens if a Comparator violates its contract?

It can cause unpredictable ordering and may result in `IllegalArgumentException` during sorting.

### 29. What happens if comparison fields are modified after inserting an object into TreeSet?

The collection's ordering assumptions can be violated, potentially causing unexpected searching and removal behaviour.

### 30. Does PriorityQueue maintain completely sorted order?

No. It maintains heap ordering. Repeated `poll()` operations retrieve elements according to priority.

---

## Scenario-Based Questions

### 31. A Student class needs sorting by marks and name. Which interface should you use?

**Answer:** Comparator with `thenComparing()`.

### 32. A class should always have one default sorting order. Which interface is suitable?

**Answer:** Comparable.

### 33. Two students have equal marks. How can you sort them by name?

**Answer:** Use `thenComparing()`.

### 34. A TreeSet contains two different Student objects with the same marks. One object is missing. Why?

**Answer:** The Comparator probably compares only marks and returns zero for both objects.

### 35. A TreeMap replaces an existing value when a different key is inserted. Why?

**Answer:** The Comparator returned zero for both keys, so TreeMap treated them as equivalent.

### 36. You need to sort integers in descending order. Which Comparator method can you use?

**Answer:**

```java
Comparator.reverseOrder();
```

### 37. You need null values at the end of a sorted list. Which method should you use?

**Answer:**

```java
Comparator.nullsLast(Comparator.naturalOrder());
```

### 38. A PriorityQueue should return the highest salary first. How would you implement it?

**Answer:**

```java
PriorityQueue<Employee> pq =
    new PriorityQueue<>(
        Comparator.comparingLong((Employee e) -> e.salary)
                  .reversed()
    );
```

### 39. Can a class implement Comparable and still be sorted using Comparator?

**Answer:** Yes. Comparator can provide an alternative ordering without changing the natural ordering.

### 40. Why should comparison fields preferably remain unchanged inside TreeSet and TreeMap?

**Answer:** Changing comparison fields can invalidate the collection's ordering assumptions.

---

## Quick Interview Revision

| Question | Key Answer |
|---|---|
| Comparable method | compareTo() |
| Comparator method | compare() |
| Natural ordering | Comparable |
| Custom ordering | Comparator |
| Multiple sorting conditions | thenComparing() |
| Reverse sorting | reversed() |
| Null first | nullsFirst() |
| Null last | nullsLast() |
| TreeSet duplicate rule | Comparison result zero |
| TreeMap equivalent key rule | Comparison result zero |
| PriorityQueue ordering | Heap ordering |
| Integer comparison | Integer.compare() |
| Functional interface | Comparator |