# TreeMap – Internal Working

This document covers the internal working of Java TreeMap, including Red-Black Tree implementation, rotations, insertion, deletion, rebalancing and time complexities.

---

# 1. Introduction to TreeMap Internal Working

## 1.1 What is TreeMap?

- TreeMap is a class in Java Collections Framework.
- It implements the `NavigableMap` interface.
- It stores key-value pairs in sorted order of keys.
- Internally, TreeMap uses a **Red-Black Tree**, which is a self-balancing Binary Search Tree.
- It does not allow duplicate keys.
- It allows multiple null values.
- By default, it does not allow null keys when using natural ordering.

## 1.2 Why Does TreeMap Use Red-Black Tree?

A normal Binary Search Tree can become unbalanced.

For example:

```text
10
  \
   20
     \
      30
        \
         40
```

This structure behaves like a linked list.

Searching can take O(n) time.

TreeMap uses a Red-Black Tree to maintain balance and provide O(log n) time complexity for basic operations.

## 1.3 Important Features

- Sorted key-value storage.
- Self-balancing tree structure.
- No duplicate keys.
- Efficient searching, insertion and deletion.
- Supports ascending and descending navigation.
- Not synchronized.

---

# 2. Red-Black Tree

## 2.1 What is a Red-Black Tree?

A Red-Black Tree is a self-balancing Binary Search Tree in which every node has an additional color: Red or Black.

It maintains balance using:

- Recoloring
- Left Rotation
- Right Rotation

## 2.2 Example

```text
             20(B)
            /     \
         10(R)    30(R)
         /  \      /  \
       NIL  NIL  NIL  NIL
```

Where:

- B = Black
- R = Red
- NIL = Conceptual null leaf

## 2.3 Why Is It Important?

- Prevents the tree from becoming highly unbalanced.
- Maintains logarithmic height.
- Provides efficient searching, insertion and deletion.
- Guarantees O(log n) worst-case time complexity for basic operations.

---

# 3. Five Properties of Red-Black Tree

A Red-Black Tree follows five important properties.

## Property 1: Every Node Is Red or Black

Every node must have one of two colors:

- Red
- Black

## Property 2: Root Must Be Black

The root node of the tree must always be black.

## Property 3: NIL Leaves Must Be Black

Every conceptual NIL leaf is considered black.

## Property 4: No Two Consecutive Red Nodes

A red node cannot have a red parent or red child.

## Property 5: Equal Black Height

Every path from a node to its descendant NIL leaves must contain the same number of black nodes.

## Important Interview Point

If any property gets violated during insertion or deletion, the Red-Black Tree restores balance using recoloring and rotations.

---

# 4. TreeMap Internal Node Structure

TreeMap internally uses an Entry node to store each key-value pair.

## 4.1 Internal Node Structure

Conceptually, each node contains:

```java
static final class Entry<K,V> {

    K key;
    V value;

    Entry<K,V> left;
    Entry<K,V> right;
    Entry<K,V> parent;

    boolean color;
}
```

## 4.2 Explanation

| Field | Purpose |
|---|---|
| key | Stores the key |
| value | Stores the value |
| left | Reference to left child |
| right | Reference to right child |
| parent | Reference to parent node |
| color | Stores node color |

**Note:** This is a simplified representation of TreeMap's internal Entry class.

## 4.3 Internal Structure

```text
                Root
                 |
              20(B)
             /     \
          10(R)    30(R)
          /  \      /  \
        NIL  NIL  NIL  NIL
```

Every node maintains references to its parent and children.

---

# 5. Binary Search Tree (BST) Working

TreeMap follows Binary Search Tree ordering.

## 5.1 BST Properties

For every node:

- Left subtree contains smaller keys.
- Right subtree contains larger keys.
- Each key follows the ordering defined by natural ordering or Comparator.

## 5.2 Example

Insert:

```text
20, 10, 30, 5, 15
```

BST structure:

```text
          20
         /  \
       10    30
      /  \
     5   15
```

## 5.3 Searching in BST

To search for key 15:

1. Start from root 20.
2. 15 is smaller than 20, move left.
3. Reach 10.
4. 15 is greater than 10, move right.
5. Find 15.

TreeMap uses this ordering to search efficiently.

---

# 6. Left Rotation

## 6.1 What is Left Rotation?

Left rotation is performed when the right side of a node needs restructuring.

It moves the right child upward and the original node downward to the left.

## 6.2 Before Rotation

```text
       10
         \
          20
            \
             30
```

## 6.3 After Left Rotation

```text
          20
         /  \
        10   30
```

## 6.4 Steps

1. Select the node that needs rotation.
2. Take its right child.
3. Move the right child's left subtree to the original node's right.
4. Make the original node the left child of the right child.
5. Update parent references.

## Important Point

Left rotation helps restore balance in Right-Right imbalance cases.

---

# 7. Right Rotation

## 7.1 What is Right Rotation?

Right rotation moves the left child upward and the original node downward to the right.

## 7.2 Before Rotation

```text
          30
         /
        20
       /
      10
```

## 7.3 After Right Rotation

```text
          20
         /  \
        10   30
```

## 7.4 Steps

1. Select the node that needs rotation.
2. Take its left child.
3. Move the left child's right subtree to the original node's left.
4. Make the original node the right child of the left child.
5. Update parent references.

## Important Point

Right rotation helps restore balance in Left-Left imbalance cases.

---

# 8. Left-Right and Right-Left Rotations

These are double-rotation cases.

## 8.1 Left-Right Rotation (LR)

Occurs when insertion creates a Left-Right imbalance.

Before:

```text
        30
       /
      10
        \
         20
```

Steps:

1. Perform left rotation on node 10.
2. Perform right rotation on node 30.

After:

```text
        20
       /  \
      10   30
```

## 8.2 Right-Left Rotation (RL)

Occurs when insertion creates a Right-Left imbalance.

Before:

```text
      10
        \
         30
        /
       20
```

Steps:

1. Perform right rotation on node 30.
2. Perform left rotation on node 10.

After:

```text
        20
       /  \
      10   30
```

## Rotation Summary

| Case | Rotation |
|---|---|
| Left-Left (LL) | Right Rotation |
| Right-Right (RR) | Left Rotation |
| Left-Right (LR) | Left + Right Rotation |
| Right-Left (RL) | Right + Left Rotation |

**Important:** Red-Black Tree rebalancing does not work exactly like AVL Tree balancing. These cases are useful for understanding rotations, but actual Red-Black Tree insertion also depends on node colors and uncle position.

---

# 9. Internal Working of put()

## 9.1 What is put()?

The `put()` method inserts a key-value pair into TreeMap.

If the key already exists, its value gets replaced.

## 9.2 Example

```java
TreeMap<Integer, String> map = new TreeMap<>();

map.put(30, "Java");
map.put(10, "Python");
map.put(20, "SQL");
```

Output:

```text
{10=Python, 20=SQL, 30=Java}
```

## 9.3 Internal Working

1. Check whether the root is null.
2. If the tree is empty, create the root node.
3. Otherwise, start comparison from the root.
4. Compare the new key with the current node's key.
5. If smaller, move left.
6. If greater, move right.
7. If comparison returns zero, replace the existing value.
8. Insert the new node at the appropriate position.
9. Apply Red-Black Tree rebalancing.
10. Ensure the root remains black.

## 9.4 Internal Flow

```text
            put(key, value)
                   |
             Is Tree Empty?
              /         \
            Yes          No
             |            |
        Create Root    Compare Keys
             |            |
         Root Black    Find Position
                          |
                     Insert Node
                          |
                    Rebalancing
                          |
                     Root Black
```

---

# 10. Insertion and Rebalancing

## 10.1 How Does Insertion Work?

When a new node is inserted:

- It is initially inserted as a Red node.
- Red-Black Tree properties are checked.
- If a violation occurs, rebalancing is performed.

## 10.2 Why Is New Node Red?

Inserting a red node does not immediately increase the black height of any path.

This reduces the number of properties that may need correction.

## 10.3 Main Insertion Cases

### Case 1: New Node Is Root

If the tree is empty:

- Insert the new node.
- Color it Black.

### Case 2: Parent Is Black

No Red-Black Tree property is violated.

No rotation or recoloring is required.

### Case 3: Parent Is Red and Uncle Is Red

- Parent becomes Black.
- Uncle becomes Black.
- Grandparent becomes Red.
- Continue checking from the grandparent.

### Case 4: Parent Is Red and Uncle Is Black

- Perform the required rotation.
- Recolor the relevant nodes.
- Restore Red-Black Tree properties.

---

# 11. Recoloring in Red-Black Tree

## 11.1 What is Recoloring?

Recoloring means changing node colors to restore Red-Black Tree properties.

## 11.2 Example: Red Uncle Case

Before:

```text
             20(B)
            /     \
         10(R)    30(R)
         /
       5(R)
```

Here:

- Parent = 10(R)
- Uncle = 30(R)
- Grandparent = 20(B)

After recoloring:

```text
             20(R)
            /     \
         10(B)    30(B)
         /
       5(R)
```

If the root becomes red, it is recolored black.

Final:

```text
             20(B)
            /     \
         10(B)    30(B)
         /
       5(R)
```

## 11.3 Important Rules

| Condition | Action |
|---|---|
| Parent Black | No correction needed |
| Parent Red + Uncle Red | Recolor |
| Parent Red + Uncle Black | Rotation and recoloring |

---

# 12. Internal Working of get()

## 12.1 What is get()?

The `get()` method retrieves the value associated with a key.

## 12.2 Example

```java
TreeMap<Integer, String> map = new TreeMap<>();

map.put(10, "Java");
map.put(20, "Python");
map.put(30, "SQL");

System.out.println(map.get(20));
```

Output:

```text
Python
```

## 12.3 Internal Working

1. Start from the root node.
2. Compare the requested key with the current node's key.
3. If both are equal according to ordering, return the value.
4. If the requested key is smaller, move left.
5. If greater, move right.
6. Repeat until the key is found or the search reaches null.
7. Return null if the key is absent.

## 12.4 Internal Flow

```text
             get(key)
                 |
              Root Node
                 |
             Compare Key
             /    |    \
         Smaller Equal Greater
            |      |      |
          Left   Return   Right
                 Value
```

## Complexity

- Time: O(log n)
- Space: O(1) auxiliary space for iterative search.

---

# 13. Internal Working of remove()

## 13.1 What is remove()?

The `remove()` method deletes a key-value entry from TreeMap.

## 13.2 Example

```java
TreeMap<Integer, String> map = new TreeMap<>();

map.put(10, "Java");
map.put(20, "Python");
map.put(30, "SQL");

map.remove(20);

System.out.println(map);
```

Output:

```text
{10=Java, 30=SQL}
```

## 13.3 Internal Working

1. Search for the requested key.
2. Find the corresponding node.
3. Check the number of children.
4. Apply the appropriate BST deletion case.
5. If required, use the successor node.
6. Remove the target node.
7. Perform Red-Black Tree rebalancing if required.
8. Restore all Red-Black Tree properties.

---

# 14. Deletion and Rebalancing

BST deletion has three main cases.

## Case 1: Node Has No Children

Simply remove the node.

Before:

```text
       20
      /  \
    10    30
```

Remove 10:

```text
       20
         \
          30
```

## Case 2: Node Has One Child

Replace the deleted node with its only child.

Before:

```text
       20
      /
    10
   /
  5
```

Remove 10:

```text
       20
      /
     5
```

## Case 3: Node Has Two Children

1. Find the in-order successor.
2. Copy or move the successor's key-value entry into the target position.
3. Remove the successor from its original position.
4. Perform rebalancing if required.

Before:

```text
         20
        /  \
      10    30
           /
          25
```

Remove 20:

```text
         25
        /  \
      10    30
```

**Important:** These diagrams show the BST deletion concept. Actual TreeMap deletion also maintains Red-Black Tree color properties.

---

# 15. Double Black Concept

## 15.1 What is Double Black?

Double Black is a conceptual condition used to explain certain Red-Black Tree deletion violations.

It can occur when a black node is removed and its replacement is also black or NIL.

This may reduce the black height of a path.

## 15.2 Why Does It Occur?

Red-Black Tree requires every path to have the same black height.

Removing a black node may violate this property.

## 15.3 How Is It Fixed?

Depending on the sibling's color and its children's colors, rebalancing may use:

- Recoloring.
- Left rotation.
- Right rotation.
- A combination of rotations and recoloring.

## 15.4 Important Point

Double Black is a conceptual explanation, not an actual third node color stored in TreeMap.

---

# 16. Internal Working of Navigation Methods

TreeMap implements `NavigableMap`, which provides navigation methods.

## 16.1 firstKey()

Returns the smallest key.

```java
map.firstKey();
```

Internally, TreeMap locates the leftmost node.

## 16.2 lastKey()

Returns the largest key.

```java
map.lastKey();
```

Internally, TreeMap locates the rightmost node.

## 16.3 higherKey()

Returns the smallest key strictly greater than the given key.

```java
map.higherKey(20);
```

## 16.4 lowerKey()

Returns the largest key strictly smaller than the given key.

```java
map.lowerKey(20);
```

## 16.5 ceilingKey()

Returns the smallest key greater than or equal to the given key.

## 16.6 floorKey()

Returns the largest key smaller than or equal to the given key.

## 16.7 Example

```java
TreeMap<Integer, String> map = new TreeMap<>();

map.put(10, "A");
map.put(20, "B");
map.put(30, "C");
map.put(40, "D");

System.out.println(map.firstKey());
System.out.println(map.lastKey());
System.out.println(map.higherKey(20));
System.out.println(map.lowerKey(20));
System.out.println(map.ceilingKey(25));
System.out.println(map.floorKey(25));
```

Output:

```text
10
40
30
10
30
20
```

## 16.8 Complexity

| Method | Time Complexity |
|---|---|
| firstKey() | O(log n) worst case |
| lastKey() | O(log n) worst case |
| higherKey() | O(log n) |
| lowerKey() | O(log n) |
| ceilingKey() | O(log n) |
| floorKey() | O(log n) |

---

# 17. Comparator Internal Working

## 17.1 What is Comparator?

Comparator defines custom ordering for TreeMap keys.

By default, TreeMap uses natural ordering.

## 17.2 Example: Descending Order

```java
TreeMap<Integer, String> map =
    new TreeMap<>(Comparator.reverseOrder());

map.put(10, "Java");
map.put(30, "Python");
map.put(20, "SQL");

System.out.println(map);
```

Output:

```text
{30=Python, 20=SQL, 10=Java}
```

## 17.3 Internal Working

When a new key is inserted:

1. TreeMap calls the Comparator's `compare()` method.
2. The result determines whether to move left or right.
3. A negative result means the new key comes before the current key.
4. A positive result means the new key comes after the current key.
5. A zero result means both keys are treated as the same key for ordering.
6. If comparison returns zero, the existing value is replaced.

## 17.4 Important Interview Point

TreeMap uses Comparator or Comparable to determine key ordering.

It does not use `hashCode()` to locate keys.

---

# 18. Time and Space Complexity

TreeMap uses a self-balancing Red-Black Tree.

| Operation | Time Complexity |
|---|---|
| put() | O(log n) |
| get() | O(log n) |
| remove() | O(log n) |
| containsKey() | O(log n) |
| containsValue() | O(n) |
| firstKey() | O(log n) worst case |
| lastKey() | O(log n) worst case |
| higherKey() | O(log n) |
| lowerKey() | O(log n) |
| Iteration | O(n) |
| size() | O(1) |

## Space Complexity

- Storage: O(n)
- Each node stores key, value, child references, parent reference and color.
- Auxiliary space for iterative search: O(1).

---

# 19. HashMap vs TreeMap Internal Working

| Feature | HashMap | TreeMap |
|---|---|---|
| Internal Structure | Hash Table | Red-Black Tree |
| Ordering | No guaranteed order | Sorted order |
| Hashing | Uses hashCode() | Does not use hashing |
| Equality | Uses hashCode() and equals() | Uses compareTo() or Comparator |
| Duplicate Keys | Not allowed | Not allowed |
| Null Key | One null key allowed | Not allowed with natural ordering |
| Null Values | Allowed | Allowed |
| put() | Average O(1) | O(log n) |
| get() | Average O(1) | O(log n) |
| remove() | Average O(1) | O(log n) |
| Navigation | Not directly supported | Supported |
| Thread Safety | Not synchronized | Not synchronized |

## When to Use HashMap?

Use HashMap when:

- Fast average lookup is required.
- Sorted keys are not needed.
- Key-value storage is the primary requirement.

## When to Use TreeMap?

Use TreeMap when:

- Sorted keys are required.
- Range-based operations are needed.
- Navigation methods are required.
- Predictable O(log n) worst-case basic operations are preferred.

---

# 20. Edge Cases and Important Interview Points

## 20.1 Duplicate Keys

- TreeMap does not allow duplicate keys.
- Inserting an existing key replaces its value.

## 20.2 Comparator Returns Zero

If Comparator returns zero for two keys, TreeMap treats them as the same key.

The previous value gets replaced.

## 20.3 Null Keys

- Natural ordering does not support null keys.
- A custom Comparator may support a null key if it explicitly handles null comparisons.

## 20.4 Null Values

TreeMap allows null values.

## 20.5 Mutable Keys

Changing fields that affect key ordering after insertion can break the expected search and ordering behavior.

Avoid modifying comparison-related key fields while they are stored in TreeMap.

## 20.6 Fail-Fast Iterator

TreeMap iterators are fail-fast on a best-effort basis.

Structural modification during iteration may cause `ConcurrentModificationException`.

Use `Iterator.remove()` for safe removal during iteration.

## 20.7 Thread Safety

TreeMap is not synchronized.

For concurrent sorted-map operations, consider `ConcurrentSkipListMap`.

---

# Important Interview Points

1. TreeMap internally uses a Red-Black Tree.
2. Red-Black Tree is a self-balancing Binary Search Tree.
3. Every node is either Red or Black.
4. The root is always Black.
5. Every conceptual NIL leaf is Black.
6. Red nodes cannot have Red children.
7. Every path must maintain equal black height.
8. New nodes are initially inserted as Red, except the root.
9. TreeMap uses rotations and recoloring to maintain balance.
10. LL imbalance is corrected using right rotation in the basic rotation model.
11. RR imbalance is corrected using left rotation in the basic rotation model.
12. TreeMap uses Comparator or Comparable for key ordering.
13. Comparator returning zero means keys are equivalent for TreeMap ordering.
14. TreeMap does not use hashCode() for searching.
15. Basic operations have O(log n) worst-case complexity.
16. TreeMap does not guarantee thread safety.
17. TreeMap provides navigation methods through NavigableMap.

---

# Final Revision Checklist

- [ ] TreeMap Internal Structure
- [ ] Red-Black Tree
- [ ] Five Red-Black Tree Properties
- [ ] BST Working
- [ ] Left Rotation
- [ ] Right Rotation
- [ ] LR and RL Rotations
- [ ] Internal Working of put()
- [ ] Insertion and Rebalancing
- [ ] Recoloring
- [ ] Internal Working of get()
- [ ] Internal Working of remove()
- [ ] Deletion Cases
- [ ] Double Black Concept
- [ ] Navigation Methods
- [ ] Comparator Internal Working
- [ ] Time and Space Complexity
- [ ] HashMap vs TreeMap
- [ ] Edge Cases

---

# Conclusion

TreeMap internally uses a Red-Black Tree to maintain sorted key-value pairs.

Its self-balancing mechanism ensures O(log n) worst-case complexity for insertion, searching and deletion.

Understanding rotations, recoloring, insertion, deletion and navigation methods is important for Java technical interviews.