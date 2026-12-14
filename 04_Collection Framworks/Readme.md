# Day 3 – Java Collections Framework

## 1. Collection Framework Architecture

The Java Collections Framework provides a set of interfaces and classes to store and manipulate groups of objects.

### Collection Hierarchy

```text
Iterable
   |
Collection
   |
   |---- List
   |       |---- ArrayList
   |       |---- LinkedList
   |       |---- Vector
   |                 |---- Stack
   |
   |---- Set
   |
   |---- Queue
```

**Important:** Map is not a child of Collection. It is a separate interface.

```text
Map
 |
 |---- HashMap
 |---- LinkedHashMap
 |---- TreeMap
 |---- Hashtable
```

### Collection vs Collections

| Collection | Collections |
|---|---|
| Interface | Utility class |
| Part of Collection Framework | Provides utility methods |
| Represents a group of objects | Provides sorting, searching, reversing, etc. |

Example:

```java
Collection<Integer> numbers = new ArrayList<>();

numbers.add(10);
numbers.add(20);

Collections.sort(new ArrayList<>(numbers));
```

### Interface vs Implementation

- Interface defines what operations are available.
- Implementation defines how those operations work internally.

Example:

```java
List<Integer> list = new ArrayList<>();
```

Here, List is the interface and ArrayList is the implementation.

---

## 2. Iterable vs Iterator vs ListIterator

### Iterable

- Root interface of the collection iteration hierarchy.
- Provides the iterator() method.
- Allows an object to be used in enhanced for-loops.

```java
Iterable<Integer> numbers = List.of(10, 20, 30);

for (int number : numbers) {
    System.out.println(number);
}
```

### Iterator

- Used to traverse elements in the forward direction.
- Works with collections.
- Supports removing elements during iteration through its remove() method.

Important methods:

| Method | Purpose |
|---|---|
| hasNext() | Checks whether another element exists |
| next() | Returns the next element |
| remove() | Removes the last returned element |

Example:

```java
List<Integer> numbers = new ArrayList<>();

numbers.add(10);
numbers.add(20);
numbers.add(30);

Iterator<Integer> iterator = numbers.iterator();

while (iterator.hasNext()) {
    System.out.println(iterator.next());
}
```

### ListIterator

- Works only with List implementations.
- Supports forward and backward traversal.
- Can add, remove and replace elements during iteration.

Important methods:

- hasNext()
- next()
- hasPrevious()
- previous()
- add()
- set()
- remove()

### Comparison

| Feature | Iterator | ListIterator |
|---|---|---|
| Forward traversal | Yes | Yes |
| Backward traversal | No | Yes |
| Add elements | No | Yes |
| Replace elements | No | Yes |
| Works with | Collections | Lists |

---

## 3. ArrayList

ArrayList is a resizable-array implementation of the List interface.

### Features

1. Maintains insertion order.
2. Allows duplicate elements.
3. Allows null elements.
4. Supports random access.
5. Is not synchronized.
6. Automatically grows when capacity is insufficient.

### Declaration

```java
ArrayList<Integer> numbers = new ArrayList<>();
```

### Common Methods

| Method | Purpose |
|---|---|
| add() | Adds an element |
| get() | Returns an element |
| set() | Replaces an element |
| remove() | Removes an element |
| size() | Returns the number of elements |
| contains() | Checks whether an element exists |
| clear() | Removes all elements |
| isEmpty() | Checks whether the list is empty |

### Example

```java
ArrayList<Integer> numbers = new ArrayList<>();

numbers.add(10);
numbers.add(20);
numbers.add(30);

System.out.println(numbers.get(1));

numbers.set(1, 99);

System.out.println(numbers);
```

Output:

```text
20
[10, 99, 30]
```

### Internal Working

ArrayList internally uses a resizable array.

It maintains:

- Size: Number of elements currently stored.
- Capacity: Total number of elements the internal array can hold without resizing.

When an element is added:

1. ArrayList checks available capacity.
2. If capacity is sufficient, the element is inserted.
3. If capacity is insufficient, a larger array is allocated.
4. Existing elements are copied into the new array.
5. The new element is inserted.

### Time Complexity

| Operation | Complexity |
|---|---|
| get(index) | O(1) |
| set(index, element) | O(1) |
| add(element) at end | Amortized O(1) |
| add(index, element) | O(n) |
| remove(index) | O(n) |
| contains(element) | O(n) |
| Search | O(n) |

---

## 4. ArrayList Internal Resizing

### Size vs Capacity

Suppose an ArrayList has:

- Capacity = 10
- Size = 10

If we add another element, the existing internal array cannot accommodate it.

A new, larger array is created.

### Growth Mechanism

In common OpenJDK implementations, ArrayList generally grows its capacity by approximately 1.5 times.

Formula:

```java
newCapacity = oldCapacity + (oldCapacity >> 1);
```

Example:

| Old Capacity | New Capacity |
|---:|---:|
| 10 | 15 |
| 15 | 22 |
| 22 | 33 |

This is an implementation detail, not a strict guarantee of the List API.

### Important Points

- Resizing requires allocating a new array.
- Existing elements are copied.
- A single resizing operation can take O(n).
- End insertion is amortized O(1) over many operations.

### Why Amortized O(1)?

Most insertions happen without resizing.

Only occasional insertions require copying all existing elements.

When we consider many insertions together, the average cost per insertion is O(1).

---

## 5. LinkedList

LinkedList is a doubly linked list implementation of the List and Deque interfaces.

### Internal Structure

Each node contains three parts:

```text
[Previous | Data | Next]
```

Example:

```text
null <- 10 <-> 20 <-> 30 -> null
```

Each node stores:

1. Reference to the previous node.
2. Actual data.
3. Reference to the next node.

### Features

1. Maintains insertion order.
2. Allows duplicate elements.
3. Allows null elements.
4. Implements List and Deque.
5. Is not synchronized.
6. Does not provide constant-time random access.

### Declaration

```java
LinkedList<Integer> numbers = new LinkedList<>();

numbers.add(10);
numbers.add(20);
numbers.add(30);

numbers.addFirst(5);
numbers.addLast(40);

System.out.println(numbers);
```

Output:

```text
[5, 10, 20, 30, 40]
```

### Important Methods

| Method | Purpose |
|---|---|
| addFirst() | Adds at the beginning |
| addLast() | Adds at the end |
| removeFirst() | Removes the first element |
| removeLast() | Removes the last element |
| getFirst() | Returns the first element |
| getLast() | Returns the last element |

### Internal Working

LinkedList maintains references to its first and last nodes.

For insertion at the beginning:

1. A new node is created.
2. Its next reference points to the old first node.
3. The old first node's previous reference is updated.
4. The first reference is updated.

Insertion at the end follows a similar process using the last reference.

### Time Complexity

| Operation | Complexity |
|---|---|
| get(index) | O(n) |
| addFirst() | O(1) |
| addLast() | O(1) |
| removeFirst() | O(1) |
| removeLast() | O(1) |
| Search | O(n) |
| add(index, element) | O(n) |

Note: Once the correct node is reached, changing links takes O(1). However, reaching an indexed position takes O(n).

---

## 6. Vector and Stack

### Vector

Vector is a legacy implementation of the List interface.

### Features

1. Maintains insertion order.
2. Allows duplicates.
3. Allows null values.
4. Uses a dynamic array internally.
5. Its methods are synchronized.
6. Supports indexed access.

### Declaration

```java
Vector<Integer> numbers = new Vector<>();

numbers.add(10);
numbers.add(20);
numbers.add(30);

System.out.println(numbers);
```

### Internal Working

- Vector uses a dynamic array.
- Its default initial capacity is generally 10.
- When capacity is insufficient, it grows.
- Its default growth generally doubles the capacity.
- A custom capacityIncrement can change the growth behavior.

### Stack

Stack is a legacy class that extends Vector.

It follows the LIFO principle.

**LIFO = Last In, First Out**

Example:

```java
Stack<Integer> stack = new Stack<>();

stack.push(10);
stack.push(20);
stack.push(30);

System.out.println(stack.pop());
System.out.println(stack.peek());
```

Output:

```text
30
20
```

### Important Stack Methods

| Method | Purpose |
|---|---|
| push() | Adds an element |
| pop() | Removes and returns the top element |
| peek() | Returns the top element without removing it |
| empty() | Checks whether the stack is empty |
| search() | Returns the 1-based position from the top |

### Time Complexity

| Operation | Complexity |
|---|---|
| push() | O(1) amortized |
| pop() | O(1) |
| peek() | O(1) |
| search() | O(n) |

### Modern Alternative

ArrayDeque is generally preferred over Stack for ordinary stack operations.

```java
Deque<Integer> stack = new ArrayDeque<>();

stack.push(10);
stack.push(20);

System.out.println(stack.pop());
```

---

## 7. ArrayList vs LinkedList vs Vector vs Stack

| Feature | ArrayList | LinkedList | Vector | Stack |
|---|---|---|---|---|
| Internal structure | Dynamic array | Doubly linked list | Dynamic array | Dynamic array |
| Maintains order | Yes | Yes | Yes | Yes |
| Allows duplicates | Yes | Yes | Yes | Yes |
| Allows null | Yes | Yes | Yes | Yes |
| Synchronized methods | No | No | Yes | Inherited from Vector |
| Random access | O(1) | O(n) | O(1) | O(1) |
| End insertion | Amortized O(1) | O(1) | Amortized O(1) | Amortized O(1) |

### When to Use What?

**ArrayList**
- Frequent indexed access.
- Mostly appending elements.
- General-purpose list operations.

**LinkedList**
- Frequent insertion and removal at both ends.
- Queue or deque-style operations where its characteristics are useful.

**Vector**
- Legacy code that specifically uses Vector.
- Usually avoid for new code.

**Stack**
- Legacy LIFO implementation.
- Prefer ArrayDeque for new stack implementations.

### Important Interview Points

- LinkedList is not automatically faster for every insertion.
- ArrayList provides better random access.
- Vector synchronizes individual methods, not necessarily entire multi-step operations.
- Stack extends Vector.
- ArrayDeque is usually preferred over Stack.

---

## 8. Choosing the Right Collection

Choosing a collection depends on the application's requirements.

| Requirement | Suitable Collection |
|---|---|
| Frequent index-based access | ArrayList |
| Frequent insertion/removal at both ends | LinkedList |
| Unique elements, no insertion-order requirement | HashSet |
| Unique elements with insertion order | LinkedHashSet |
| Key-value storage | HashMap |
| LIFO operations | ArrayDeque |
| Priority-based processing | PriorityQueue |

### Practical Decision Examples

**Example 1: Student Records**

If we frequently access student records using their index, ArrayList is a suitable choice.

**Example 2: Unique Email IDs**

If we need to store unique email IDs without caring about insertion order, HashSet is suitable.

**Example 3: Task Scheduling**

If tasks must be processed according to priority, PriorityQueue is suitable.

**Example 4: Browser Backtracking**

If we need LIFO behavior for navigation history, a stack implemented using ArrayDeque can be useful.

---

## Day 3 – Key Takeaways

1. Collection is an interface, while Collections is a utility class.
2. Map is separate from the Collection hierarchy.
3. Iterable provides iterator().
4. Iterator supports forward traversal.
5. ListIterator supports forward and backward traversal.
6. ArrayList uses a resizable array.
7. ArrayList provides O(1) indexed access.
8. ArrayList resizing has an O(n) individual cost.
9. ArrayList end insertion is amortized O(1).
10. LinkedList uses a doubly linked list.
11. LinkedList indexed access is O(n).
12. Vector is synchronized.
13. Stack extends Vector.
14. ArrayDeque is generally preferred over Stack.
15. Select collections based on operations and performance requirements.