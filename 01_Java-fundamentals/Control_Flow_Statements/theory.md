# Control Flow Statements in Java

## 1. Introduction to Control Flow Statements

Control flow statements determine the order in which statements are executed in a Java program.

By default, Java executes statements sequentially, from top to bottom. Control flow statements allow us to make decisions, repeat statements, or change the normal execution order.

### Types of Control Flow Statements

Java has three main categories:

1. Decision-Making Statements
2. Looping Statements
3. Jump Statements

---

## 2. Decision-Making Statements

Decision-making statements execute different blocks of code depending on whether a condition is true or false.

### 2.1 if Statement

The `if` statement executes a block of code only when the given condition is true.

**Syntax:**

```java
if (condition) {
    // Executes when condition is true
}
```

**Example:**

```java
int age = 20;

if (age >= 18) {
    System.out.println("Eligible to vote");
}
```

**Output:**
```text
Eligible to vote
```

### 2.2 if-else Statement

The `if-else` statement executes one block when the condition is true and another block when it is false.

**Syntax:**

```java
if (condition) {
    // Executes when true
} else {
    // Executes when false
}
```

**Example:**

```java
int number = 7;

if (number % 2 == 0) {
    System.out.println("Even");
} else {
    System.out.println("Odd");
}
```

**Output:**
```text
Odd
```

### 2.3 else-if Ladder

An else-if ladder checks multiple conditions in sequence.

The first condition that evaluates to true has its block executed. The remaining conditions are skipped.

**Syntax:**

```java
if (condition1) {
    // Code
} else if (condition2) {
    // Code
} else if (condition3) {
    // Code
} else {
    // Default block
}
```

**Example:**

```java
int marks = 85;

if (marks >= 90) {
    System.out.println("Grade A");
} else if (marks >= 75) {
    System.out.println("Grade B");
} else if (marks >= 60) {
    System.out.println("Grade C");
} else {
    System.out.println("Grade D");
}
```

**Output:**
```text
Grade B
```

### 2.4 Nested if Statement

An if statement written inside another if statement is called a nested if statement.

**Example:**

```java
int age = 22;
boolean hasLicense = true;

if (age >= 18) {
    if (hasLicense) {
        System.out.println("Can drive");
    }
}
```

**Output:**
```text
Can drive
```

### Important Points

- Java conditions must evaluate to boolean values.
- Curly braces `{}` define a block of statements.
- An if statement can exist without an else statement.
- Only the first true branch of an if-else ladder executes.
- Nested if statements are useful when one condition depends on another.

---

## 3. Switch Statement

The `switch` statement selects one execution path from multiple alternatives based on the value of an expression.

**Syntax:**

```java
switch (expression) {
    case value1:
        // Code
        break;

    case value2:
        // Code
        break;

    default:
        // Default code
}
```

### Example

```java
int day = 2;

switch (day) {
    case 1:
        System.out.println("Monday");
        break;

    case 2:
        System.out.println("Tuesday");
        break;

    case 3:
        System.out.println("Wednesday");
        break;

    default:
        System.out.println("Invalid day");
}
```

**Output:**
```text
Tuesday
```

### Important Switch Concepts

**1. case**

Defines a possible matching value.

**2. break**

Terminates the switch block and prevents execution from falling through to subsequent cases.

**3. default**

Executes when no case matches. It is optional.

**4. Fall-through**

When a traditional switch case does not contain a break, execution continues into subsequent case labels until a break or the end of the switch is reached.

### Example of Fall-through

```java
int number = 1;

switch (number) {
    case 1:
        System.out.println("One");

    case 2:
        System.out.println("Two");
        break;

    default:
        System.out.println("Other");
}
```

**Output:**
```text
One
Two
```

### Supported Switch Types

Traditional Java switch statements support:

- byte
- short
- char
- int
- Their corresponding wrapper types
- String
- enum types

They do not support long, float, double, or boolean as switch selectors.

---

## 4. Modern Switch Expressions

Modern Java supports switch expressions, which can return a value.

Arrow syntax (`->`) was introduced in Java 14 as a permanent feature.

### Example

```java
int day = 2;

String result = switch (day) {
    case 1 -> "Monday";
    case 2 -> "Tuesday";
    case 3 -> "Wednesday";
    default -> "Invalid day";
};

System.out.println(result);
```

**Output:**
```text
Tuesday
```

### Benefits

- Less code.
- No accidental fall-through between arrow cases.
- Can return values directly.
- Improves readability.

### Using yield

The `yield` keyword returns a value from a switch expression block.

```java
int number = 2;

String result = switch (number) {
    case 1 -> "One";

    case 2 -> {
        System.out.println("Matched case 2");
        yield "Two";
    }

    default -> "Other";
};

System.out.println(result);
```

**Output:**
```text
Matched case 2
Two
```

---

## 5. Looping Statements

Loops execute a block of code repeatedly as long as a condition is satisfied or for a specified number of iterations.

Java provides four main types of loops:

1. for loop
2. while loop
3. do-while loop
4. Enhanced for loop

---

## 6. for Loop

A for loop is generally used when the number of iterations is known in advance.

**Syntax:**

```java
for (initialization; condition; update) {
    // Code
}
```

### Components

- Initialization: Executes once at the beginning.
- Condition: Checked before each iteration.
- Update: Executes after each iteration.

### Example

```java
for (int i = 1; i <= 5; i++) {
    System.out.println(i);
}
```

**Output:**
```text
1
2
3
4
5
```

### Execution Flow

1. Initialize `i = 1`.
2. Check `i <= 5`.
3. Execute the loop body.
4. Increment `i`.
5. Repeat until the condition becomes false.

---

## 7. while Loop

A while loop executes repeatedly as long as its condition remains true.

It is generally used when the number of iterations is not known in advance.

**Syntax:**

```java
while (condition) {
    // Code
}
```

### Example

```java
int i = 1;

while (i <= 5) {
    System.out.println(i);
    i++;
}
```

**Output:**
```text
1
2
3
4
5
```

### Important Points

- The condition is checked before executing the body.
- If the condition is initially false, the loop body never executes.
- A missing update can cause an infinite loop.

---

## 8. do-while Loop

A do-while loop executes its body at least once because the condition is checked after execution.

**Syntax:**

```java
do {
    // Code
} while (condition);
```

### Example

```java
int i = 1;

do {
    System.out.println(i);
    i++;
} while (i <= 5);
```

**Output:**
```text
1
2
3
4
5
```

### Important Points

- The body executes before the condition is checked.
- It always executes at least once.
- A semicolon is required after the while condition.

---

## 9. Enhanced for Loop (For-each Loop)

The enhanced for loop is used to traverse arrays and iterable collections without manually managing an index.

**Syntax:**

```java
for (dataType variable : collection) {
    // Code
}
```

### Example

```java
int[] numbers = {10, 20, 30, 40};

for (int number : numbers) {
    System.out.println(number);
}
```

**Output:**
```text
10
20
30
40
```

### Important Points

- It simplifies array and collection traversal.
- No manual index management is needed.
- It is convenient when only reading elements.
- It does not directly provide the current index.
- Assigning a new value to the loop variable does not replace the corresponding primitive array element.

---

## 10. Nested Loops

A loop written inside another loop is called a nested loop.

The inner loop completes its iterations for every iteration of the outer loop.

### Example

```java
for (int i = 1; i <= 3; i++) {

    for (int j = 1; j <= 2; j++) {
        System.out.println(i + " " + j);
    }
}
```

**Output:**
```text
1 1
1 2
2 1
2 2
3 1
3 2
```

### Important Points

- Nested loops are useful for matrices and pattern problems.
- The number of iterations is often the product of the outer and inner loop iterations.
- Two loops each running n times generally result in O(n²) time complexity.

---

## 11. Jump Statements

Jump statements change the normal execution flow of a program.

Java provides:

1. break
2. continue
3. return

---

## 12. break Statement

The break statement immediately terminates the nearest enclosing loop or switch statement.

### Example

```java
for (int i = 1; i <= 5; i++) {

    if (i == 3) {
        break;
    }

    System.out.println(i);
}
```

**Output:**
```text
1
2
```

### Important Points

- Terminates the nearest enclosing loop or switch.
- Execution continues with the statement after the terminated structure.
- Can be used in for, while, do-while, and switch statements.
- Java also supports labeled break to exit an outer loop.

---

## 13. continue Statement

The continue statement skips the remaining statements in the current loop iteration and moves to the next iteration.

### Example

```java
for (int i = 1; i <= 5; i++) {

    if (i == 3) {
        continue;
    }

    System.out.println(i);
}
```

**Output:**
```text
1
2
4
5
```

### Important Points

- Skips only the current iteration.
- Does not terminate the entire loop.
- Can be used in for, while, and do-while loops.
- Java also supports labeled continue for an outer loop.

---

## 14. return Statement

The return statement exits the current method and optionally sends a value back to the caller.

### Example

```java
public class Main {

    static int calculate() {
        return 10;
    }

    public static void main(String[] args) {
        int result = calculate();
        System.out.println(result);
    }
}
```

**Output:**
```text
10
```

### Important Points

- In a void method, `return;` exits without returning a value.
- In a non-void method, return provides a value compatible with the method's return type.
- It terminates the current method, not merely the nearest loop.

---

## 15. Labeled break and continue

Java allows labels to control an outer loop from inside a nested loop.

### Labeled break Example

```java
outer:
for (int i = 1; i <= 3; i++) {

    for (int j = 1; j <= 3; j++) {

        if (i == 2 && j == 2) {
            break outer;
        }

        System.out.println(i + " " + j);
    }
}
```

**Output:**
```text
1 1
1 2
1 3
2 1
```

### Labeled continue Example

```java
outer:
for (int i = 1; i <= 3; i++) {

    for (int j = 1; j <= 3; j++) {

        if (j == 2) {
            continue outer;
        }

        System.out.println(i + " " + j);
    }
}
```

**Output:**
```text
1 1
2 1
3 1
```

---

## 16. Infinite Loops

An infinite loop is a loop that never terminates because its condition never becomes false or it has no terminating condition.

### Example: for loop

```java
for (;;) {
    System.out.println("Running");
}
```

### Example: while loop

```java
while (true) {
    System.out.println("Running");
}
```

### Common Causes

- Missing update statement.
- Incorrect loop condition.
- Updating the wrong variable.
- Accidentally creating a condition that always evaluates to true.

---

## 17. Choosing the Right Loop

| Loop | Best Use |
|---|---|
| for | Known number of iterations |
| while | Condition-based repetition |
| do-while | Body must execute at least once |
| Enhanced for | Traversing arrays and collections |

---

## 18. Important Differences

### if-else vs switch

| if-else | switch |
|---|---|
| Supports complex boolean conditions | Matches an expression against case labels |
| Supports ranges and multiple comparisons | Traditional cases use constant labels |
| Useful for complex decision-making | Useful for multiple discrete choices |

### while vs do-while

| while | do-while |
|---|---|
| Entry-controlled loop | Exit-controlled loop |
| Checks condition first | Checks condition after execution |
| May execute zero times | Executes at least once |

### break vs continue

| break | continue |
|---|---|
| Terminates the nearest loop | Skips the current iteration |
| Moves outside the loop | Moves to the next iteration |
| Also works in switch | Does not work in switch by itself |

---

## 19. Common Interview Points

1. Java conditions must evaluate to boolean.
2. A do-while loop executes at least once.
3. A traditional switch statement can fall through without break.
4. Modern arrow-style switch cases do not fall through.
5. break terminates the nearest enclosing loop or switch.
6. continue skips the current iteration.
7. return exits the current method.
8. Enhanced for loops are useful for traversing arrays and collections.
9. Nested loops can increase time complexity significantly.
10. An infinite loop can be created using `while(true)` or `for(;;)`.
11. A switch expression can return a value.
12. The yield keyword returns a value from a switch expression block.
13. Labeled break and continue can control outer loops.
14. An unreachable statement after an unconditional break or return may cause a compile-time error.

---

## 20. Summary

Control flow statements control the execution order of Java programs.

### Decision-Making
- if
- if-else
- else-if
- Nested if
- switch
- Switch expressions

### Looping
- for
- while
- do-while
- Enhanced for
- Nested loops

### Jump Statements
- break
- continue
- return
- Labeled break and continue

Understanding control flow is essential before learning methods, arrays, recursion, and problem-solving with DSA.