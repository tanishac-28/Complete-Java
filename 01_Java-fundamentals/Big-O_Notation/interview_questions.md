# Big-O Notation – Interview Questions

## 1. Basic Interview Questions

### Q1. What is Big-O Notation?

Big-O Notation is a mathematical notation used to describe the asymptotic upper bound of an algorithm's growth rate in terms of time or space complexity.

### Q2. What is Time Complexity?

Time Complexity describes how the number of operations performed by an algorithm grows as the input size increases.

### Q3. What is Space Complexity?

Space Complexity describes how the memory requirements of an algorithm grow as the input size increases.

### Q4. Why do we use Big-O Notation?

We use Big-O Notation to:
- Analyze algorithm efficiency.
- Compare different algorithms.
- Understand performance for large inputs.
- Identify inefficient solutions.
- Optimize code.

### Q5. Does Big-O measure actual execution time?

No. Big-O describes the growth rate of an algorithm, not its actual execution time in seconds.

### Q6. What does n represent in Big-O Notation?

`n` represents the size of the input provided to an algorithm.

### Q7. What is O(1) Complexity?

O(1) represents constant time complexity. The number of operations remains approximately constant regardless of input size.

### Q8. What is O(n) Complexity?

O(n) represents linear time complexity. The number of operations grows proportionally with input size.

### Q9. What is O(log n) Complexity?

O(log n) represents logarithmic time complexity. The problem size is reduced by a constant factor in each step.

### Q10. What is O(n²) Complexity?

O(n²) represents quadratic time complexity. It commonly occurs when two nested loops depend on the input size.

---

## 2. Intermediate Interview Questions

### Q11. What is the difference between Time Complexity and Space Complexity?

| Time Complexity | Space Complexity |
|---|---|
| Measures growth in operations | Measures growth in memory usage |
| Focuses on computational work | Focuses on memory requirements |
| Describes execution growth | Describes memory growth |

### Q12. What are the three cases of algorithm analysis?

1. Best Case
2. Average Case
3. Worst Case

### Q13. What is Best Case Complexity?

Best Case Complexity describes the minimum number of operations required for an input of a given size.

Example: Finding an element at the first position using Linear Search takes O(1).

### Q14. What is Average Case Complexity?

Average Case Complexity describes the expected number of operations for typical inputs under an assumed input distribution.

Example: Linear Search has O(n) average-case complexity.

### Q15. What is Worst Case Complexity?

Worst Case Complexity describes the maximum number of operations required for an input of a given size.

Example: Linear Search has O(n) worst-case complexity.

### Q16. What is O(n log n) Complexity?

It is called linearithmic complexity.

It commonly appears in efficient sorting algorithms such as:
- Merge Sort
- Heap Sort
- Average-case Quick Sort

### Q17. What is O(2ⁿ) Complexity?

O(2ⁿ) represents exponential complexity.

The number of operations can double when the input size increases by one.

Example: Naive recursive Fibonacci.

### Q18. What is O(n!) Complexity?

O(n!) represents factorial complexity.

It commonly occurs when generating all permutations of n distinct elements.

### Q19. What is Auxiliary Space Complexity?

Auxiliary Space Complexity measures the extra memory used by an algorithm, excluding the input storage itself.

### Q20. What is a Time-Space Trade-Off?

It means using additional memory to reduce execution time or using less memory at the cost of additional computation.

Example: Using a HashMap in Two Sum reduces expected time complexity from O(n²) to O(n), while requiring O(n) auxiliary space.

### Q21. What is Amortized Time Complexity?

Amortized Time Complexity calculates the average cost per operation over a sequence of operations.

Example: ArrayList insertion at the end has amortized O(1) complexity.

### Q22. What is the difference between O(n) and O(log n)?

- O(n): Processes input elements proportionally to input size.
- O(log n): Repeatedly reduces the problem size by a constant factor.

Example:
- Linear Search: O(n)
- Binary Search: O(log n)

### Q23. Why do we ignore constants in Big-O?

Because Big-O focuses on the asymptotic growth rate rather than constant factors.

Example:

```text
O(5n) = O(n)
```

### Q24. Why do we ignore lower-order terms?

Because the highest-growth term dominates as input size becomes sufficiently large.

Example:

```text
O(n² + n + 10) = O(n²)
```

### Q25. What is the difference between consecutive loops and nested loops?

- Consecutive loops are generally added.
- Nested loops are generally multiplied.

Example:

```java
// Consecutive loops: O(n)
for (int i = 0; i < n; i++) {
    System.out.println(i);
}

for (int j = 0; j < n; j++) {
    System.out.println(j);
}
```

```java
// Nested loops: O(n²)
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        System.out.println(i + " " + j);
    }
}
```

---

## 3. Tricky Output-Based and Code Analysis Questions

### Q26. What is the time complexity of this code?

```java
for (int i = 0; i < n; i++) {
    System.out.println(i);
}
```

**Answer:** O(n)

### Q27. What is the time complexity of this code?

```java
for (int i = 0; i < n; i++) {
    System.out.println(i);
}

for (int j = 0; j < n; j++) {
    System.out.println(j);
}
```

**Answer:** O(n)

Explanation: O(n + n) = O(2n) = O(n).

### Q28. What is the time complexity of this code?

```java
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        System.out.println(i + " " + j);
    }
}
```

**Answer:** O(n²)

### Q29. What is the time complexity of this code?

```java
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        for (int k = 0; k < n; k++) {
            System.out.println(i + " " + j + " " + k);
        }
    }
}
```

**Answer:** O(n³)

### Q30. What is the time complexity of this code?

```java
int i = 1;

while (i < n) {
    i = i * 2;
}
```

**Answer:** O(log n)

### Q31. What is the time complexity of this code?

```java
int i = n;

while (i > 1) {
    i = i / 2;
}
```

**Answer:** O(log n)

### Q32. What is the time complexity of this code?

```java
for (int i = 0; i < n; i++) {
    for (int j = 0; j < 10; j++) {
        System.out.println(i + " " + j);
    }
}
```

**Answer:** O(n)

Explanation: The inner loop executes a fixed 10 times.

### Q33. What is the time complexity of this code?

```java
for (int i = 0; i < n; i++) {
    for (int j = 0; j < i; j++) {
        System.out.println(i + " " + j);
    }
}
```

**Answer:** O(n²)

Explanation: The total number of iterations is approximately n(n - 1) / 2.

### Q34. What is the time complexity of this code?

```java
for (int i = 0; i < n; i++) {
    for (int j = 1; j < n; j = j * 2) {
        System.out.println(i + " " + j);
    }
}
```

**Answer:** O(n log n)

### Q35. What is the time complexity of this code?

```java
System.out.println(nums[2]);
```

**Answer:** O(1), assuming `nums` is an array and the index is valid.

### Q36. What is the time complexity of this code?

```java
for (int i = 0; i < n; i++) {
    System.out.println(i);
}

for (int j = 0; j < n * n; j++) {
    System.out.println(j);
}
```

**Answer:** O(n²)

Explanation: O(n + n²) = O(n²).

### Q37. What is the time complexity of this code?

```java
int i = 1;

while (i < n) {
    i = i * 3;
}
```

**Answer:** O(log n)

### Q38. What is the time complexity of this code?

```java
for (int i = 0; i < n; i++) {
    System.out.println(i);
}

System.out.println("Done");
```

**Answer:** O(n)

Explanation: The additional print statement takes O(1), so O(n + 1) = O(n).

### Q39. What is the time complexity of this recursive function?

```java
static void printNumbers(int n) {

    if (n == 0) {
        return;
    }

    System.out.println(n);

    printNumbers(n - 1);
}
```

**Answer:** O(n)

Auxiliary Space Complexity: O(n), because of the recursive call stack.

### Q40. What is the time complexity of this recursive function?

```java
static int fibonacci(int n) {

    if (n <= 1) {
        return n;
    }

    return fibonacci(n - 1) + fibonacci(n - 2);
}
```

**Answer:** O(2ⁿ) as a commonly used upper bound.

Auxiliary Space Complexity: O(n).

---

## 4. Advanced Interview Questions

### Q41. What is the difference between Big-O, Big-Omega, and Big-Theta?

| Notation | Meaning |
|---|---|
| O | Asymptotic upper bound |
| Ω | Asymptotic lower bound |
| Θ | Asymptotically tight bound |

### Q42. Is Big-O always the worst-case complexity?

No.

Big-O describes an asymptotic upper bound. It is commonly used to express worst-case complexity, but the two concepts are not identical.

### Q43. Can an algorithm have O(1) time complexity and O(n) space complexity?

Yes.

An algorithm can perform a constant number of operations while allocating an additional data structure that grows with input size.

### Q44. What is the time complexity of Binary Search?

- Best Case: O(1)
- Average Case: O(log n)
- Worst Case: O(log n)

Binary Search requires sorted data.

### Q45. What is the time complexity of Linear Search?

- Best Case: O(1)
- Average Case: O(n)
- Worst Case: O(n)

### Q46. What is the time complexity of Merge Sort?

- Best Case: O(n log n)
- Average Case: O(n log n)
- Worst Case: O(n log n)

Auxiliary Space Complexity: O(n) for the standard array implementation.

### Q47. What is the time complexity of Quick Sort?

- Best Case: O(n log n)
- Average Case: O(n log n)
- Worst Case: O(n²)

The worst case can occur when partitioning repeatedly produces highly unbalanced partitions.

### Q48. What is the time complexity of Heap Sort?

- Best Case: O(n log n)
- Average Case: O(n log n)
- Worst Case: O(n log n)

### Q49. What is the time complexity of accessing an ArrayList element?

O(1), because ArrayList supports direct indexed access.

### Q50. What is the time complexity of searching an element in an ArrayList?

O(n), because a linear search may inspect every element.

### Q51. What is the average time complexity of HashMap operations?

The average or expected time complexity of `get()`, `put()`, and `remove()` is O(1).

Worst-case behavior can be O(n).

### Q52. What is the time complexity of searching in a LinkedList?

O(n), because elements must be traversed sequentially.

### Q53. What is the time complexity of inserting an element at the beginning of a LinkedList?

O(1), using `addFirst()`.

### Q54. What is the time complexity of inserting an element at the end of an ArrayList?

Amortized O(1).

An occasional resizing operation takes O(n).

### Q55. What is the time complexity of TreeMap operations?

O(log n) for operations such as `get()`, `put()`, and `remove()`.

### Q56. What is the difference between O(n²) and O(2ⁿ)?

- O(n²) grows quadratically.
- O(2ⁿ) grows exponentially.

Exponential complexity grows much faster for sufficiently large n.

---

## 5. FAANG/MAANG-Level Conceptual Interview Questions

### Q57. How do you calculate the time complexity of nested loops with different conditions?

Analyze the number of iterations of each loop and calculate the total work.

Example:

```java
for (int i = 0; i < n; i++) {
    for (int j = 1; j < n; j = j * 2) {
        System.out.println(i + " " + j);
    }
}
```

- Outer loop: O(n)
- Inner loop: O(log n)

Final Time Complexity: O(n log n).

### Q58. What is the difference between O(log n) and O(n log n)?

- O(log n): Logarithmic growth.
- O(n log n): Linear work multiplied by logarithmic work.

Example:
- Binary Search: O(log n).
- Merge Sort: O(n log n).

### Q59. How do you analyze the time complexity of recursive algorithms?

Consider:

1. Number of recursive calls.
2. Work performed in each call.
3. Recursion depth.
4. Whether subproblems overlap.

Recursion trees and recurrence relations can help determine complexity.

### Q60. What is a recurrence relation?

A recurrence relation expresses the running time of a recursive algorithm in terms of smaller input sizes.

Example:

```text
T(n) = T(n - 1) + O(1)
```

This represents a linear recursive process with O(n) time complexity.

### Q61. What is the Master Theorem?

The Master Theorem is a method for solving certain divide-and-conquer recurrence relations.

General form:

```text
T(n) = aT(n/b) + f(n)
```

Where:
- a = Number of recursive subproblems.
- b = Factor by which input size is reduced.
- f(n) = Work performed outside recursive calls.

### Q62. What is the time complexity of generating all subsets of an array?

There are 2ⁿ possible subsets of an array containing n elements.

Time Complexity: O(n × 2ⁿ) when explicitly constructing and outputting every subset.

### Q63. What is the time complexity of generating all permutations?

There are n! permutations of n distinct elements.

The total time is at least O(n × n!) when explicitly constructing each permutation.

### Q64. Can an O(n²) algorithm be faster than an O(n) algorithm?

Yes, for small inputs, implementation overhead and constant factors can make an O(n²) algorithm faster in practice.

However, O(n) generally scales better as input size grows.

### Q65. What is the difference between worst-case and amortized complexity?

- Worst-case complexity measures the maximum cost of an individual operation for a given input size.
- Amortized complexity measures the average cost per operation over a sequence of operations.

### Q66. How can you optimize an algorithm from O(n²) to O(n)?

Possible techniques include:

- Using HashMap or HashSet.
- Using two pointers.
- Using prefix sums.
- Using sorting and binary search where appropriate.
- Avoiding repeated calculations.
- Using sliding window techniques.

### Q67. Why is HashMap useful for optimizing algorithms?

HashMap provides expected O(1) lookup and insertion.

It can replace repeated linear searches and reduce some algorithms from O(n²) to O(n), at the cost of additional memory.

### Q68. What is the difference between in-place and auxiliary-space algorithms?

- In-place algorithms use a constant amount of extra space, or a very small amount independent of input size.
- Algorithms using auxiliary data structures may require O(n) or more additional space.

### Q69. How do you analyze the space complexity of recursive functions?

Count the maximum number of simultaneously active recursive calls and the additional memory used by each call.

Example:

```java
static void printNumbers(int n) {

    if (n == 0) {
        return;
    }

    printNumbers(n - 1);
}
```

Auxiliary Space Complexity: O(n), due to the recursion stack.

### Q70. Why is complexity analysis important in FAANG/MAANG interviews?

It helps interviewers evaluate whether a candidate can:

- Choose efficient algorithms.
- Analyze time and space requirements.
- Optimize solutions.
- Handle large input sizes.
- Explain technical trade-offs.
- Make informed engineering decisions.

---

## 6. Important Complexity Revision Table

| Algorithm / Operation | Time Complexity |
|---|---|
| Array Access | O(1) |
| Linear Search | O(n) |
| Binary Search | O(log n) |
| Bubble Sort | O(n²) worst case |
| Selection Sort | O(n²) |
| Insertion Sort | O(n²) worst case |
| Merge Sort | O(n log n) |
| Quick Sort | O(n log n) average |
| Heap Sort | O(n log n) |
| HashMap Lookup | O(1) expected |
| TreeMap Lookup | O(log n) |
| BFS | O(V + E) |
| DFS | O(V + E) |

---

## 7. Interview Preparation Checklist

- [ ] Explain Big-O Notation.
- [ ] Explain Time and Space Complexity.
- [ ] Understand best, average, and worst cases.
- [ ] Identify all common complexity classes.
- [ ] Analyze single and nested loops.
- [ ] Analyze recursive algorithms.
- [ ] Understand recurrence relations.
- [ ] Learn the Master Theorem.
- [ ] Analyze sorting algorithms.
- [ ] Analyze searching algorithms.
- [ ] Understand Java Collections complexity.
- [ ] Explain time-space trade-offs.
- [ ] Solve tricky code-analysis questions.
- [ ] Practise FAANG/MAANG-level complexity questions.

---

**Final Goal:** Be able to analyze any Java code, calculate its time and space complexity, justify your answer, and identify opportunities for optimization.