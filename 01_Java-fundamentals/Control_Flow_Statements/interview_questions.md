# Control Flow Statements – Interview Questions

## Section 1: Basic Questions (1–10)

### Q1. What are control flow statements in Java?

**Answer:**

Control flow statements control the order in which statements execute in a Java program.

They are divided into three categories:

1. Decision-making statements
2. Looping statements
3. Jump statements

### Q2. What are the different types of decision-making statements?

**Answer:**

Java provides:

- if
- if-else
- else-if ladder
- Nested if
- switch

### Q3. What is the difference between if and if-else?

**Answer:**

- `if` executes a block only when the condition is true.
- `if-else` executes one block when true and another when false.

### Q4. What is an else-if ladder?

**Answer:**

An else-if ladder checks multiple conditions sequentially.

The first condition that evaluates to true executes its block. Remaining conditions are skipped.

### Q5. What is a nested if statement?

**Answer:**

An if statement written inside another if statement is called a nested if statement.

It is useful when one condition depends on another.

### Q6. What is a switch statement?

**Answer:**

A switch statement selects one execution path from multiple alternatives based on the value of an expression.

### Q7. What is the purpose of the default keyword in switch?

**Answer:**

The default block executes when none of the case labels match.

It is optional.

### Q8. What is the purpose of break in switch?

**Answer:**

The break statement terminates the switch block and prevents execution from falling through into subsequent cases.

### Q9. What are the different types of loops in Java?

**Answer:**

Java provides four main loops:

1. for loop
2. while loop
3. do-while loop
4. Enhanced for loop

### Q10. What is an infinite loop?

**Answer:**

An infinite loop is a loop that never terminates because its condition never becomes false.

Example:

```java
while (true) {
    System.out.println("Running");
}
```

---

## Section 2: Intermediate Questions (11–20)

### Q11. What is the difference between while and do-while?

**Answer:**

| while | do-while |
|---|---|
| Entry-controlled loop | Exit-controlled loop |
| Checks condition first | Checks condition after execution |
| May execute zero times | Executes at least once |

### Q12. What is the difference between for and while?

**Answer:**

- A for loop is generally used when the number of iterations is known.
- A while loop is generally used when repetition depends on a condition.

### Q13. What is an enhanced for loop?

**Answer:**

An enhanced for loop, also called a for-each loop, is used to traverse arrays and iterable collections without manually managing an index.

### Q14. Can we use break inside a loop?

**Answer:**

Yes. The break statement immediately terminates the nearest enclosing loop.

### Q15. Can we use continue inside a switch statement?

**Answer:**

No, not by itself.

Continue is used with loops. It can appear inside a switch nested within a loop to continue that enclosing loop.

### Q16. What is the difference between break and continue?

**Answer:**

- `break` terminates the nearest enclosing loop.
- `continue` skips the remaining statements of the current iteration and moves to the next iteration.

### Q17. Can we use multiple break statements inside a loop?

**Answer:**

Yes. A loop can contain multiple break statements. However, only the break statement reached during execution will execute.

### Q18. Can a switch statement use String values?

**Answer:**

Yes. Java supports String values in switch statements.

Example:

```java
String language = "Java";

switch (language) {
    case "Java":
        System.out.println("Programming Language");
        break;

    default:
        System.out.println("Other");
}
```

### Q19. What is fall-through in switch?

**Answer:**

Fall-through occurs when a traditional switch case executes without a break statement, causing execution to continue into subsequent cases.

### Q20. What is a switch expression?

**Answer:**

A switch expression is a modern switch construct that returns a value.

Arrow syntax (`->`) became a permanent feature in Java 14.

Example:

```java
int day = 1;

String result = switch (day) {
    case 1 -> "Monday";
    case 2 -> "Tuesday";
    default -> "Invalid";
};
```

---

## Section 3: Tricky Output-Based Questions (21–32)

### Q21. What is the output?

```java
public class Main {
    public static void main(String[] args) {

        int x = 10;

        if (x > 5)
            System.out.println("A");

        System.out.println("B");
    }
}
```

**Answer:**

```text
A
B
```

**Explanation:**

Both statements execute because only the first print statement belongs to the if statement.

### Q22. What is the output?

```java
public class Main {
    public static void main(String[] args) {

        int number = 5;

        if (number > 10) {
            System.out.println("A");
        } else if (number > 3) {
            System.out.println("B");
        } else {
            System.out.println("C");
        }
    }
}
```

**Answer:**

```text
B
```

**Explanation:**

The first condition is false, but the second condition is true.

### Q23. What is the output?

```java
public class Main {
    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {

            if (i == 3) {
                break;
            }

            System.out.println(i);
        }
    }
}
```

**Answer:**

```text
1
2
```

**Explanation:**

When i becomes 3, break terminates the loop.

### Q24. What is the output?

```java
public class Main {
    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {

            if (i == 3) {
                continue;
            }

            System.out.println(i);
        }
    }
}
```

**Answer:**

```text
1
2
4
5
```

**Explanation:**

The iteration where i equals 3 is skipped.

### Q25. What is the output?

```java
public class Main {
    public static void main(String[] args) {

        int i = 1;

        while (i <= 3) {
            System.out.println(i);
            i++;
        }
    }
}
```

**Answer:**

```text
1
2
3
```

### Q26. What is the output?

```java
public class Main {
    public static void main(String[] args) {

        int i = 5;

        do {
            System.out.println(i);
            i++;
        } while (i < 5);
    }
}
```

**Answer:**

```text
5
```

**Explanation:**

The do-while loop executes once before checking the condition.

### Q27. What is the output?

```java
public class Main {
    public static void main(String[] args) {

        int i = 1;

        for (; i <= 3; ) {
            System.out.println(i);
            i++;
        }
    }
}
```

**Answer:**

```text
1
2
3
```

**Explanation:**

Initialization and update expressions are optional in a for loop.

### Q28. What is the output?

```java
public class Main {
    public static void main(String[] args) {

        int number = 2;

        switch (number) {
            case 1:
                System.out.println("One");

            case 2:
                System.out.println("Two");

            case 3:
                System.out.println("Three");
                break;

            default:
                System.out.println("Other");
        }
    }
}
```

**Answer:**

```text
Two
Three
```

**Explanation:**

There is no break after case 2, so execution falls through to case 3.

### Q29. What is the output?

```java
public class Main {
    public static void main(String[] args) {

        int i = 1;

        while (i <= 5) {
            i++;

            if (i == 3) {
                continue;
            }

            System.out.println(i);
        }
    }
}
```

**Answer:**

```text
2
4
5
6
```

**Explanation:**

The value is incremented before the condition is checked. When i becomes 3, that iteration is skipped.

### Q30. What is the output?

```java
public class Main {
    public static void main(String[] args) {

        for (int i = 1; i <= 3; i++) {

            for (int j = 1; j <= 2; j++) {
                System.out.println(i + " " + j);
            }
        }
    }
}
```

**Answer:**

```text
1 1
1 2
2 1
2 2
3 1
3 2
```

**Explanation:**

For every outer loop iteration, the inner loop completes both iterations.

### Q31. What is the output?

```java
public class Main {
    public static void main(String[] args) {

        int x = 10;

        if (x > 5) {
            if (x < 15) {
                System.out.println("Java");
            }
        }
    }
}
```

**Answer:**

```text
Java
```

**Explanation:**

Both nested conditions are true.

### Q32. What is the output?

```java
public class Main {
    public static void main(String[] args) {

        int i = 1;

        for (;;) {
            System.out.println(i);

            if (i == 3) {
                break;
            }

            i++;
        }
    }
}
```

**Answer:**

```text
1
2
3
```

**Explanation:**

The for loop has no condition, so it runs indefinitely until break terminates it.

---

## Section 4: Advanced and MAANG-Level Questions (33–40)

### Q33. What is the difference between a switch statement and a switch expression?

**Answer:**

| Switch Statement | Switch Expression |
|---|---|
| Primarily controls execution flow | Produces a value |
| Traditionally uses case labels and break | Supports arrow syntax |
| Can fall through | Arrow cases do not fall through |
| Does not need to return a value | Must produce a value on all possible paths |

### Q34. What is the yield keyword in Java?

**Answer:**

The yield keyword returns a value from a block inside a switch expression.

Example:

```java
int number = 2;

String result = switch (number) {
    case 1 -> "One";

    case 2 -> {
        yield "Two";
    }

    default -> "Other";
};
```

### Q35. Can we use long, float, double, or boolean in a traditional switch statement?

**Answer:**

No.

Traditional Java switch selectors support:

- byte
- short
- char
- int
- Their corresponding wrapper types
- String
- enum

They do not support long, float, double, or boolean.

### Q36. What happens if break is omitted from a traditional switch case?

**Answer:**

Execution falls through into subsequent case labels until a break or the end of the switch is reached.

### Q37. What are labeled break and labeled continue?

**Answer:**

They allow us to control an outer loop from inside a nested loop.

- Labeled break terminates the labeled statement.
- Labeled continue skips the current iteration of the labeled loop.

### Q38. What is the time complexity of two nested loops?

**Answer:**

If both loops execute n times, the time complexity is generally O(n²).

Example:

```java
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        System.out.println(i + " " + j);
    }
}
```

The inner statement executes n × n times.

### Q39. Can a loop execute zero times?

**Answer:**

Yes.

Entry-controlled loops such as for and while can execute zero times if their initial condition is false.

A do-while loop always executes at least once.

### Q40. What is the difference between break, continue, and return?

**Answer:**

| Statement | Function |
|---|---|
| break | Terminates the nearest enclosing loop or switch |
| continue | Skips the current loop iteration |
| return | Exits the current method, optionally returning a value |

---
