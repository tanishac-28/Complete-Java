# Big-O Notation – Complete Theory

## 1. Introduction to Algorithm Analysis

Algorithm analysis is the process of evaluating the efficiency of an algorithm in terms of time and space.

It helps us understand how an algorithm performs as the input size increases.

There are two major types of complexity:

1. Time Complexity
2. Space Complexity

### Why Do We Need Algorithm Analysis?

- To measure algorithm efficiency.
- To compare different solutions to the same problem.
- To identify inefficient code.
- To optimize programs.
- To understand how programs behave with large inputs.
- To prepare for technical interviews.

---

## 2. What is Time Complexity?

Time Complexity describes how the number of operations performed by an algorithm grows with respect to the input size.

It does not directly measure the actual execution time in seconds.

### Example

```java
public class TimeComplexity {

    public static void main(String[] args) {

        int number = 10;

        System.out.println(number);
    }
}
```

**Explanation:**

- The program performs a fixed number of operations.
- The number of operations does not depend on an input collection.
- Therefore, its time complexity is O(1).

---

## 3. What is Space Complexity?

Space Complexity describes how the memory requirements of an algorithm grow with respect to the input size.

It includes memory used by variables, data structures, and other operations.

### Example

```java
public class SpaceComplexity {

    public static void main(String[] args) {

        int number = 10;

        System.out.println(number);
    }
}
```

**Explanation:**

- Only a fixed amount of extra memory is used.
- Memory usage does not grow with the input size.
- Therefore, auxiliary space complexity is O(1).

---

## 4. What is Big-O Notation?

Big-O Notation is a mathematical notation used to describe the upper bound of an algorithm's growth rate.

It helps us understand how an algorithm's time or space requirements grow as input size increases.

### General Representation

```text
O(f(n))
```

Where:

- O represents Big-O Notation.
- n represents the input size.
- f(n) represents the growth function.

### Example

```java
public class BigOExample {

    public static void main(String[] args) {

        int[] nums = {10, 20, 30, 40, 50};

        for (int i = 0; i < nums.length; i++) {

            System.out.println(nums[i]);
        }
    }
}
```

**Explanation:**

- The loop executes once for every array element.
- If the array contains 5 elements, the loop executes 5 times.
- If the array contains 100 elements, the loop executes 100 times.
- The number of operations grows linearly with input size.

Therefore, time complexity is O(n).

---

## 5. Best Case, Average Case, and Worst Case

Algorithm performance can be analyzed under three different conditions.

### 5.1 Best Case

Best Case describes the minimum number of operations required by an algorithm for an input of a given size.

Example: Linear Search

```java
public class BestCase {

    public static void main(String[] args) {

        int[] nums = {10, 20, 30, 40, 50};

        int target = 10;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == target) {

                System.out.println("Element Found");
                break;
            }
        }
    }
}
```

**Explanation:**

- The target is present at the first position.
- The loop executes only once.
- Best-case time complexity is O(1).

### 5.2 Average Case

Average Case describes the expected number of operations for typical inputs, under an assumed input distribution.

**Explanation:**

- The target may be located anywhere in the array.
- On average, approximately half the elements may need to be checked.
- Average-case time complexity of linear search is O(n).

### 5.3 Worst Case

Worst Case describes the maximum number of operations required for an input of a given size.

**Explanation:**

- The target may be at the last position or absent.
- The algorithm may examine every element.
- Worst-case time complexity is O(n).

---

## 6. Types of Time Complexity

The following are common complexity classes.

### 6.1 O(1) – Constant Time Complexity

Constant Time means the number of operations remains approximately constant regardless of input size.

Example:

```java
public class ConstantTime {

    public static void main(String[] args) {

        int[] nums = {10, 20, 30, 40, 50};

        System.out.println(nums[2]);
    }
}
```

**Explanation:**

- Accessing an array element using its index takes constant time.
- The array size does not change the number of operations for direct access.

**Time Complexity: O(1)**

### 6.2 O(log n) – Logarithmic Time Complexity

Logarithmic Time means the problem size is reduced by a constant factor at each step.

Example: Binary Search

```java
public class LogarithmicTime {

    public static void main(String[] args) {

        int[] nums = {10, 20, 30, 40, 50, 60, 70};

        int target = 50;

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {

                System.out.println("Element Found");
                break;

            } else if (nums[mid] < target) {

                left = mid + 1;

            } else {

                right = mid - 1;
            }
        }
    }
}
```

**Explanation:**

- Binary Search works on a sorted array.
- It eliminates approximately half of the remaining search space in each iteration.
- The number of steps grows logarithmically.

**Time Complexity: O(log n)**

### 6.3 O(n) – Linear Time Complexity

Linear Time means the number of operations grows proportionally with the input size.

Example:

```java
public class LinearTime {

    public static void main(String[] args) {

        int[] nums = {10, 20, 30, 40, 50};

        for (int i = 0; i < nums.length; i++) {

            System.out.println(nums[i]);
        }
    }
}
```

**Explanation:**

- The loop visits every element.
- If input size doubles, the number of iterations also doubles.

**Time Complexity: O(n)**

### 6.4 O(n log n) – Linearithmic Time Complexity

Linearithmic Time commonly appears in efficient sorting algorithms.

Example: Merge Sort

**Explanation:**

- Merge Sort divides the array into smaller halves.
- It recursively sorts each half.
- It then merges the sorted halves.
- Its time complexity is O(n log n) in best, average, and worst cases.

### 6.5 O(n²) – Quadratic Time Complexity

Quadratic Time commonly occurs when two nested loops each depend on the input size.

Example:

```java
public class QuadraticTime {

    public static void main(String[] args) {

        int[] nums = {10, 20, 30, 40};

        for (int i = 0; i < nums.length; i++) {

            for (int j = 0; j < nums.length; j++) {

                System.out.println(nums[i] + " " + nums[j]);
            }
        }
    }
}
```

**Explanation:**

- The outer loop executes n times.
- The inner loop executes n times for every outer iteration.
- Total operations are n × n.

**Time Complexity: O(n²)**

### 6.6 O(n³) – Cubic Time Complexity

Cubic Time commonly occurs when three nested loops each depend on the input size.

Example:

```java
public class CubicTime {

    public static void main(String[] args) {

        int n = 3;

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                for (int k = 0; k < n; k++) {

                    System.out.println(i + " " + j + " " + k);
                }
            }
        }
    }
}
```

**Explanation:**

- The first loop executes n times.
- The second loop executes n times for each first-loop iteration.
- The third loop executes n times for each second-loop iteration.
- Total operations are n × n × n.

**Time Complexity: O(n³)**

### 6.7 O(2ⁿ) – Exponential Time Complexity

Exponential Time means the number of operations can double when the input size increases by one.

Example: Naive Recursive Fibonacci

```java
public class ExponentialTime {

    static int fibonacci(int n) {

        if (n <= 1) {
            return n;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {

        System.out.println(fibonacci(5));
    }
}
```

**Explanation:**

- Each recursive call can generate two additional calls.
- Many subproblems are calculated repeatedly.
- The naive recursive Fibonacci algorithm has exponential time complexity.

**Time Complexity: O(2ⁿ)** as a commonly used upper bound.

### 6.8 O(n!) – Factorial Time Complexity

Factorial Time occurs when the number of operations grows according to the factorial of the input size.

Example: Generating All Permutations

For n distinct elements, the total number of permutations is:

```text
n!
```

**Explanation:**

- Every possible ordering is generated.
- The number of possible arrangements grows very quickly.
- For 3 elements, there are 6 permutations.
- For 4 elements, there are 24 permutations.
- For 5 elements, there are 120 permutations.

**Time Complexity: O(n!)** for generating all permutations, excluding additional output-processing costs.

---

## 7. Complexity Growth Comparison

The following table shows common complexity classes.

| Complexity | Name | Growth |
|---|---|---|
| O(1) | Constant | Very slow |
| O(log n) | Logarithmic | Slow |
| O(n) | Linear | Proportional |
| O(n log n) | Linearithmic | Moderate |
| O(n²) | Quadratic | Fast |
| O(n³) | Cubic | Very fast |
| O(2ⁿ) | Exponential | Extremely fast |
| O(n!) | Factorial | Extremely fast |

**Important:** For sufficiently large input sizes, lower growth rates generally scale better.

---

## 8. Rules for Calculating Time Complexity

### Rule 1: Ignore Constants

Example:

```java
for (int i = 0; i < n; i++) {

    System.out.println(i);
}

for (int i = 0; i < n; i++) {

    System.out.println(i);
}
```

- First loop: O(n)
- Second loop: O(n)
- Total: O(2n)
- Ignore the constant 2.

**Final Complexity: O(n)**

### Rule 2: Ignore Lower-Order Terms

Example:

```text
O(n² + n + 10)
```

The highest-growth term dominates for large n.

**Final Complexity: O(n²)**

### Rule 3: Consecutive Loops Are Added

Example:

```java
for (int i = 0; i < n; i++) {

    System.out.println(i);
}

for (int j = 0; j < n; j++) {

    System.out.println(j);
}
```

- First loop: O(n)
- Second loop: O(n)
- Total: O(n + n)

**Final Complexity: O(n)**

### Rule 4: Nested Loops Are Multiplied

Example:

```java
for (int i = 0; i < n; i++) {

    for (int j = 0; j < n; j++) {

        System.out.println(i + " " + j);
    }
}
```

- Outer loop: O(n)
- Inner loop: O(n)
- Total: O(n × n)

**Final Complexity: O(n²)**

### Rule 5: Input Size Is Halved

Example:

```java
int n = 100;

while (n > 1) {

    n = n / 2;
}
```

- Each iteration divides the input by 2.
- The number of iterations grows logarithmically.

**Final Complexity: O(log n)**

---

## 9. Big-O, Big-Omega, and Big-Theta

These are mathematical notations used to describe algorithm growth.

### 9.1 Big-O Notation – O

Big-O describes an asymptotic upper bound on an algorithm's growth.

It is commonly used to discuss worst-case complexity.

Example:

```text
O(n²)
```

### 9.2 Big-Omega Notation – Ω

Big-Omega describes an asymptotic lower bound on an algorithm's growth.

Example:

```text
Ω(n)
```

### 9.3 Big-Theta Notation – Θ

Big-Theta describes a tight asymptotic bound when the upper and lower bounds have the same growth rate.

Example:

```text
Θ(n)
```

### Comparison

| Notation | Meaning |
|---|---|
| O | Upper bound |
| Ω | Lower bound |
| Θ | Tight bound |

**Important:** Big-O is not automatically the same as worst-case complexity. It describes an upper bound. Worst-case analysis is a separate way of analyzing an algorithm.

---

## 10. What is Auxiliary Space?

Auxiliary Space is the extra memory used by an algorithm, excluding the input storage itself.

### Example 1: Constant Auxiliary Space

```java
public class AuxiliarySpace {

    public static void main(String[] args) {

        int number = 10;

        int square = number * number;

        System.out.println(square);
    }
}
```

**Auxiliary Space Complexity: O(1)**

### Example 2: Linear Auxiliary Space

```java
public class LinearAuxiliarySpace {

    public static void main(String[] args) {

        int n = 5;

        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {

            nums[i] = i + 1;
        }

        System.out.println(nums[0]);
    }
}
```

**Auxiliary Space Complexity: O(n)**

The newly created array grows with n.

---

## 11. Recursive Algorithm Complexity

Recursive algorithms call themselves to solve smaller versions of a problem.

Their complexity depends on:

- Number of recursive calls.
- Work performed in each call.
- Depth of the recursion tree.
- Whether subproblems are repeated.

### Example: Factorial

```java
public class RecursiveFactorial {

    static int factorial(int n) {

        if (n == 0 || n == 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    public static void main(String[] args) {

        System.out.println(factorial(5));
    }
}
```

**Explanation:**

- Each call reduces n by 1.
- There are approximately n recursive calls.
- Each call performs constant additional work.

**Time Complexity: O(n)**

**Auxiliary Space Complexity: O(n)** because of the recursive call stack.

---

## 12. Time and Space Trade-Off

A Time-Space Trade-Off means using more memory to reduce execution time, or using less memory at the cost of additional computation.

### Example: Two Sum

**Approach 1: Brute Force**

- Uses two nested loops.
- Does not require an additional data structure.
- Time Complexity: O(n²).
- Auxiliary Space Complexity: O(1).

**Approach 2: HashMap**

- Stores previously visited numbers.
- Uses additional memory.
- Average Time Complexity: O(n).
- Auxiliary Space Complexity: O(n).

**Conclusion:** The HashMap approach uses more memory but improves the expected running time.

---

## 13. Common Java Data Structures Complexity

The following are typical complexity values for Java collections.

| Data Structure / Operation | Average or Typical Time |
|---|---|
| Array access by index | O(1) |
| Array search | O(n) |
| Array insertion at end | O(1), if capacity is available |
| Array insertion in middle | O(n) |
| Array deletion in middle | O(n) |
| ArrayList get(index) | O(1) |
| ArrayList add at end | Amortized O(1) |
| ArrayList contains() | O(n) |
| LinkedList get(index) | O(n) |
| LinkedList addFirst() | O(1) |
| LinkedList addLast() | O(1) |
| HashMap get() | Expected O(1) |
| HashMap put() | Expected O(1) |
| HashSet contains() | Expected O(1) |
| TreeMap get() | O(log n) |
| TreeSet contains() | O(log n) |
| PriorityQueue peek() | O(1) |
| PriorityQueue offer() | O(log n) |
| PriorityQueue poll() | O(log n) |

**Important:**

- HashMap and HashSet operations have O(n) worst-case behavior under collision-heavy conditions.
- ArrayList insertion at the end is amortized O(1), but occasional resizing takes O(n).
- Actual performance also depends on implementation details and input characteristics.

---

## 14. Common Complexity Patterns

| Code Pattern | Time Complexity |
|---|---|
| Single statement | O(1) |
| Single loop | O(n) |
| Two independent loops | O(n) |
| Two nested loops | O(n²) |
| Three nested loops | O(n³) |
| Loop dividing n by 2 | O(log n) |
| Loop multiplying counter by 2 | O(log n) |
| Sorting using Merge Sort | O(n log n) |
| Binary Search | O(log n) |
| Linear Search | O(n) |
| Naive recursive Fibonacci | Exponential |

---

## 15. Important Interview Concepts

### 15.1 Does Big-O Measure Actual Execution Time?

No. Big-O describes the growth rate of an algorithm, not its actual execution time in seconds.

### 15.2 Can Two Algorithms Have the Same Big-O but Different Performance?

Yes. Constant factors, implementation details, memory access patterns, and hardware can affect actual execution time.

### 15.3 Is O(n) Always Better Than O(n²)?

For sufficiently large input sizes, O(n) generally scales better than O(n²). For small inputs, actual performance can differ.

### 15.4 What is Amortized Time Complexity?

Amortized analysis calculates the average cost per operation over a sequence of operations, even when individual operations have different costs.

Example:

- ArrayList insertion at the end has amortized O(1) complexity.
- Resizing occasionally requires O(n) time.

### 15.5 What is Recursion Stack Space?

It is the memory occupied by active recursive function calls.

Example:

- Recursive factorial has O(n) stack space.
- Binary Search implemented recursively has O(log n) stack space.

---

## 16. Important Formulas for Revision

| Concept | Complexity |
|---|---|
| Constant operations | O(1) |
| Single loop | O(n) |
| Nested double loop | O(n²) |
| Nested triple loop | O(n³) |
| Halving input repeatedly | O(log n) |
| Divide-and-conquer sorting | Often O(n log n) |
| Generate all subsets | O(2ⁿ) outputs |
| Generate all permutations | O(n!) outputs |

---

## 17. Interview Preparation Checklist

- [ ] Understand algorithm analysis.
- [ ] Understand time complexity.
- [ ] Understand space complexity.
- [ ] Understand Big-O Notation.
- [ ] Understand best, average, and worst cases.
- [ ] Learn O(1), O(log n), and O(n).
- [ ] Learn O(n log n), O(n²), and O(n³).
- [ ] Understand exponential and factorial complexity.
- [ ] Analyze single loops.
- [ ] Analyze nested loops.
- [ ] Analyze consecutive loops.
- [ ] Analyze recursive functions.
- [ ] Understand auxiliary space.
- [ ] Understand recursion stack space.
- [ ] Learn Big-O, Big-Omega, and Big-Theta.
- [ ] Understand Java Collections complexity.
- [ ] Understand time-space trade-offs.
- [ ] Practise complexity analysis questions.

---

**Final Goal:** Be able to look at any Java code, identify its time and space complexity, explain the reasoning, and suggest a more efficient approach when possible.