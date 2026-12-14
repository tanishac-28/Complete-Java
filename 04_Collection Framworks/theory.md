# Day 3 – Java Collections Framework

# 1. Collection Framework Architecture

## What is Java Collections Framework?

The Java Collections Framework is a set of interfaces, classes and algorithms used to store, manage and manipulate groups of objects.

It provides reusable data structures such as List, Set, Queue and Map.

## Collection Framework Hierarchy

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

Map is a separate hierarchy.

```text
Map
 |
 |---- HashMap
 |---- LinkedHashMap
 |---- TreeMap
 |---- Hashtable
```

**Important:** Map does not extend the Collection interface.

## Collection vs Collections

| Collection | Collections |
|---|---|
| Interface | Utility class |
| Represents a group of objects | Provides utility methods |
| Part of Collection hierarchy | Provides sorting, searching, reversing, etc. |

Example:

```java
Collection<Integer> numbers = new ArrayList<>();

numbers.add(10);
numbers.add(20);

List<Integer> list = new ArrayList<>(numbers);
Collections.sort(list);
```

## Interface vs Implementation

An interface defines available operations, whereas an implementation provides the actual working logic.

Example:

```java
List<Integer> numbers = new ArrayList<>();
```

Here:
- List is the interface.
- ArrayList is the implementation.

---

# 2. Iterable vs Iterator vs ListIterator

## Iterable

Iterable is the root interface of the collection iteration hierarchy.

It provides the iterator() method, which returns an Iterator.

It allows objects to be used in enhanced for-loops.

Example:

```java
Iterable<Integer> numbers = List.of(10, 20, 30);

for (int number : numbers) {
    System.out.println(number);
}
```

## Iterator

Iterator is used to traverse elements in the forward direction.

Important methods:

| Method | Description |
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

## ListIterator

ListIterator is specifically designed for List implementations.

It supports:
- Forward traversal.
- Backward traversal.
- Adding elements.
- Replacing elements.
- Removing elements.

Important methods:

- hasNext()
- next()
- hasPrevious()
- previous()
- add()
- set()
- remove()

## Iterator vs ListIterator

| Feature | Iterator | ListIterator |
|---|---|---|
| Forward traversal | Yes | Yes |
| Backward traversal | No | Yes |
| Add elements | No | Yes |
| Replace elements | No | Yes |
| Remove elements | Yes | Yes |
| Works with | Collections | Lists |

---

# 3. ArrayList

## What is ArrayList?

ArrayList is a resizable-array implementation of the List interface.

It is part of java.util package.

## Features of ArrayList

1. Maintains insertion order.
2. Allows duplicate elements.
3. Allows multiple null elements.
4. Supports random access.
5. Is not synchronized.
6. Automatically increases its capacity when required.
7. Implements the RandomAccess interface.

## Declaration

```java
ArrayList<Integer> numbers = new ArrayList<>();
```

## Common Methods

| Method | Description |
|---|---|
| add() | Adds an element |
| get() | Returns an element |
| set() | Replaces an element |
| remove() | Removes an element |
| size() | Returns the number of elements |
| contains() | Checks whether an element exists |
| clear() | Removes all elements |
| isEmpty() | Checks whether the list is empty |

## Example

```java
import java.util.ArrayList;

class Main {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        System.out.println(numbers.get(1));

        numbers.set(1, 99);

        System.out.println(numbers);
    }
}
```

Output:

```text
20
[10, 99, 30]
```

## Internal Working of ArrayList

ArrayList internally uses a dynamic array.

It maintains two important concepts:

### Size

The number of elements currently stored in the ArrayList.

### Capacity

The total number of elements the internal array can hold before resizing.

Example:

```text
Capacity = 10
Size = 5
```

Five positions are occupied and five positions are available.

## How ArrayList Works Internally

When an element is added:

1. ArrayList checks whether sufficient capacity exists.
2. If capacity is available, the element is inserted.
3. If capacity is insufficient, a larger array is allocated.
4. Existing elements are copied into the new array.
5. The new element is inserted.

## Time Complexity of ArrayList

| Operation | Time Complexity |
|---|---|
| get(index) | O(1) |
| set(index, element) | O(1) |
| add(element) at end | Amortized O(1) |
| add(index, element) | O(n) |
| remove(index) | O(n) |
| contains(element) | O(n) |
| Search | O(n) |

---

# 4. ArrayList Internal Resizing

## What is Resizing?

Resizing is the process of increasing the capacity of an ArrayList when its internal array becomes full.

## Default Capacity

In common OpenJDK implementations, a default-constructed ArrayList initially uses a shared empty array and allocates storage lazily.

Its first insertion generally results in capacity 10.

This is an implementation detail, not a strict API guarantee.

## Growth Mechanism

In common OpenJDK implementations, ArrayList generally increases its capacity by approximately 1.5 times.

Formula:

```java
newCapacity = oldCapacity + (oldCapacity >> 1);
```

Example:

| Old Capacity | New Capacity |
|---|---|
| 10 | 15 |
| 15 | 22 |
| 22 | 33 |
| 33 | 49 |

## Steps During Resizing

1. A new larger array is created.
2. Existing elements are copied into it.
3. The internal array reference is updated.
4. The new element is inserted.

## Time Complexity of Resizing

Copying existing elements takes O(n).

Therefore, an individual insertion that triggers resizing can take O(n).

However, insertion at the end has amortized O(1) complexity over a sequence of insertions.

## What is Amortized O(1)?

Amortized analysis calculates the average cost per operation over a sequence of operations.

Most insertions take O(1), while occasional resizing operations take O(n).

Across many insertions, the average cost per insertion remains O(1).

---

# 5. LinkedList

## What is LinkedList?

LinkedList is a doubly linked list implementation of the List and Deque interfaces.

It belongs to the java.util package.

## Features of LinkedList

1. Maintains insertion order.
2. Allows duplicate elements.
3. Allows multiple null elements.
4. Implements List and Deque.
5. Is not synchronized.
6. Does not provide constant-time random access.
7. Supports insertion and deletion at both ends efficiently.

## Internal Structure

LinkedList uses a doubly linked list.

Each node contains three parts:

```text
[Previous | Data | Next]
```

Example:

```text
null <- 10 <-> 20 <-> 30 -> null
```

Each node stores:

- Reference to the previous node.
- Actual data.
- Reference to the next node.

## Internal Working

LinkedList maintains references to:
- First node (head).
- Last node (tail).

### Insertion at Beginning

1. A new node is created.
2. Its next reference points to the old first node.
3. The old first node's previous reference is updated.
4. The head reference is updated.

### Insertion at End

1. A new node is created.
2. Its previous reference points to the old last node.
3. The old last node's next reference is updated.
4. The tail reference is updated.

## Common Methods

| Method | Description |
|---|---|
| addFirst() | Adds an element at the beginning |
| addLast() | Adds an element at the end |
| removeFirst() | Removes the first element |
| removeLast() | Removes the last element |
| getFirst() | Returns the first element |
| getLast() | Returns the last element |
| get(index) | Returns an element at a specified index |

## Example

```java
import java.util.LinkedList;

class Main {
    public static void main(String[] args) {

        LinkedList<Integer> numbers = new LinkedList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        numbers.addFirst(5);
        numbers.addLast(40);

        System.out.println(numbers);
    }
}
```

Output:

```text
[5, 10, 20, 30, 40]
```

## Time Complexity of LinkedList

| Operation | Time Complexity |
|---|---|
| get(index) | O(n) |
| addFirst() | O(1) |
| addLast() | O(1) |
| removeFirst() | O(1) |
| removeLast() | O(1) |
| Search | O(n) |
| add(index, element) | O(n) |
| remove(index) | O(n) |

**Important:** Once the correct node is reached, updating links takes O(1). However, reaching an indexed position requires O(n) traversal.

---

# 6. Vector and Stack

## Vector

Vector is a legacy dynamic-array implementation of the List interface.

It is similar to ArrayList but its methods are synchronized.

## Features of Vector

1. Maintains insertion order.
2. Allows duplicate elements.
3. Allows multiple null elements.
4. Uses a dynamic array internally.
5. Its methods are synchronized.
6. Supports indexed access.
7. Is a legacy collection class.

## Declaration

```java
Vector<Integer> numbers = new Vector<>();
```

## Internal Working of Vector

Vector internally uses a dynamic array.

Important points:

- Default initial capacity is generally 10.
- When capacity is insufficient, it grows.
- By default, capacity generally doubles.
- A custom capacityIncrement can change the growth behavior.

## Example

```java
import java.util.Vector;

class Main {
    public static void main(String[] args) {

        Vector<Integer> numbers = new Vector<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        System.out.println(numbers);
    }
}
```

Output:

```text
[10, 20, 30]
```

## What is Stack?

Stack is a legacy class that extends Vector.

It follows the LIFO principle.

**LIFO = Last In, First Out**

The element inserted last is removed first.

## Stack Example

```java
import java.util.Stack;

class Main {
    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println(stack.pop());
        System.out.println(stack.peek());
    }
}
```

Output:

```text
30
20
```

## Important Stack Methods

| Method | Description |
|---|---|
| push() | Inserts an element at the top |
| pop() | Removes and returns the top element |
| peek() | Returns the top element without removing it |
| empty() | Checks whether the stack is empty |
| search() | Returns the 1-based position from the top |

## Time Complexity of Stack

| Operation | Time Complexity |
|---|---|
| push() | O(1) amortized |
| pop() | O(1) |
| peek() | O(1) |
| search() | O(n) |

## Modern Alternative to Stack

ArrayDeque is generally preferred over Stack for ordinary stack operations.

Example:

```java
import java.util.ArrayDeque;
import java.util.Deque;

class Main {
    public static void main(String[] args) {

        Deque<Integer> stack = new ArrayDeque<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println(stack.pop());
    }
}
```

Output:

```text
30
```

---

# 7. ArrayList vs LinkedList vs Vector vs Stack

## Comparison Table

| Feature | ArrayList | LinkedList | Vector | Stack |
|---|---|---|---|---|
| Internal structure | Dynamic array | Doubly linked list | Dynamic array | Dynamic array |
| Maintains order | Yes | Yes | Yes | Yes |
| Allows duplicates | Yes | Yes | Yes | Yes |
| Allows null | Yes | Yes | Yes | Yes |
| Synchronized methods | No | No | Yes | Inherited from Vector |
| Random access | O(1) | O(n) | O(1) | O(1) |
| End insertion | Amortized O(1) | O(1) | Amortized O(1) | Amortized O(1) |

## When Should We Use ArrayList?

Use ArrayList when:

- Frequent indexed access is required.
- Most insertions happen at the end.
- A general-purpose List is needed.

## When Should We Use LinkedList?

Use LinkedList when:

- Frequent insertion and removal at both ends are required.
- Deque-style operations are needed and LinkedList's characteristics are suitable.

## When Should We Use Vector?

Vector is mainly useful when maintaining legacy code that specifically depends on Vector.

For new code, other collection choices are generally preferred.

## When Should We Use Stack?

Stack is a legacy LIFO implementation.

ArrayDeque is generally preferred for new stack implementations.

## Important Interview Points

1. ArrayList provides O(1) indexed access.
2. LinkedList provides O(n) indexed access.
3. Vector methods are synchronized.
4. Stack extends Vector.
5. LinkedList is not automatically faster for every insertion.
6. ArrayDeque is generally preferred over Stack.
7. Synchronizing individual methods does not make compound operations atomic.

---

# 8. Choosing the Right Collection

Choosing a collection depends on the application's requirements and access patterns.

## Collection Selection Table

| Requirement | Suitable Collection | Reason |
|---|---|---|
| Frequent index-based access | ArrayList | O(1) indexed access |
| Insertion/removal at both ends | LinkedList / ArrayDeque | Efficient end operations |
| Unique elements without order requirement | HashSet | Does not allow duplicates |
| Unique elements with insertion order | LinkedHashSet | Maintains insertion order |
| Key-value storage | HashMap | Stores key-value pairs |
| LIFO operations | ArrayDeque | Efficient stack operations |
| Priority-based processing | PriorityQueue | Processes by priority |

## Practical Examples

### Example 1: Student Record System

If a system frequently accesses student records by index, ArrayList is a suitable choice.

### Example 2: Unique Email IDs

If we need to store unique email IDs without maintaining insertion order, HashSet is suitable.

### Example 3: Task Scheduling

If tasks must be processed according to priority, PriorityQueue is suitable.

### Example 4: Browser Navigation History

If we need LIFO behavior for navigation history, ArrayDeque can be used as a stack.

## Important Decision-Making Points

Before selecting a collection, consider:

1. Are duplicate elements allowed?
2. Is insertion order important?
3. Is sorted order required?
4. Is frequent indexed access needed?
5. Are insertions and deletions frequent?
6. Is thread safety required?
7. How large is the data?

---

# Day 3 – Complete Revision

## Important Concepts

1. Collection is an interface, whereas Collections is a utility class.
2. Map does not extend Collection.
3. Iterable provides the iterator() method.
4. Iterator supports forward traversal.
5. ListIterator supports forward and backward traversal.
6. ArrayList uses a dynamic array.
7. ArrayList provides O(1) indexed access.
8. ArrayList resizing can take O(n).
9. ArrayList end insertion is amortized O(1).
10. LinkedList uses a doubly linked list.
11. LinkedList indexed access takes O(n).
12. Vector synchronizes its methods.
13. Stack extends Vector.
14. Stack follows LIFO.
15. ArrayDeque is generally preferred over Stack.
16. Collection selection should depend on the required operations and performance.

## Day 3 Completion Checklist

- [ ] Collection Framework Architecture
- [ ] Iterable vs Iterator vs ListIterator
- [ ] ArrayList
- [ ] ArrayList Internal Resizing
- [ ] LinkedList
- [ ] Vector and Stack
- [ ] Collection Comparison
- [ ] Choosing the Right Collection
