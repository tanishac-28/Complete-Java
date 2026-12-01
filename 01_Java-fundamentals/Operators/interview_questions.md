# Java Operators – Interview Questions and Answers

## 1. Basic Interview Questions

### Q1. What are operators in Java?
Operators are special symbols used to perform operations on variables and values.

### Q2. What are the different types of operators in Java?
1. Arithmetic
2. Unary
3. Relational
4. Logical
5. Assignment
6. Compound Assignment
7. Bitwise
8. Shift
9. Ternary
10. instanceof

### Q3. What is the difference between = and ==?
- `=` assigns a value.
- `==` compares values or object references.

### Q4. What is the difference between / and %?
- `/` returns the quotient.
- `%` returns the remainder.

### Q5. What is the difference between unary and binary operators?
- Unary operators work on one operand.
- Binary operators work on two operands.

### Q6. What is the increment operator?
The `++` operator increases a variable's value by 1.

### Q7. What is the decrement operator?
The `--` operator decreases a variable's value by 1.

### Q8. What is the ternary operator?
It is a conditional operator that uses three operands.

Syntax:
`condition ? expression1 : expression2`

### Q9. What does instanceof do?
It checks whether an object is compatible with a particular reference type.

### Q10. What is operator precedence?
It determines which operators are grouped first in an expression.

---

## 2. Intermediate Interview Questions

### Q11. What is the difference between pre-increment and post-increment?
- Pre-increment (`++a`): increments first, then uses the updated value.
- Post-increment (`a++`): uses the current value, then increments.

### Q12. What is short-circuit evaluation?
Java sometimes skips evaluating the second condition:
- `&&`: skips the second condition when the first is false.
- `||`: skips the second condition when the first is true.

### Q13. What is the difference between && and &?
- `&&` is logical AND and performs short-circuit evaluation.
- `&` can perform bitwise AND on integers or non-short-circuit boolean AND on booleans.

### Q14. What is the difference between || and |?
- `||` is logical OR with short-circuit evaluation.
- `|` performs bitwise OR on integers or non-short-circuit boolean OR on booleans.

### Q15. What is the difference between == and equals()?
- `==` compares primitive values or reference identity.
- `equals()` compares object content when appropriately overridden by the class.

### Q16. What are compound assignment operators?
They combine an operation with assignment.

Examples:
`+=`, `-=`, `*=`, `/=`, `%=`

### Q17. Why does byte += int work but byte = byte + int fail?
Because compound assignment includes an implicit conversion to the left-hand variable's type.

But `byte + int` produces an `int`, which cannot be assigned directly to a `byte` without an explicit cast.

### Q18. What are bitwise operators?
They perform operations on individual bits of integer values.

Examples:
`&`, `|`, `^`, `~`

### Q19. What is the difference between >> and >>>?
- `>>` preserves the sign bit.
- `>>>` fills the leftmost positions with zeros.

### Q20. What is the difference between logical and bitwise operators?
- Logical operators work with boolean expressions.
- Bitwise operators work with individual bits of integer values. `&`, `|`, and `^` can also operate on booleans.

---

## 3. Tricky Output-Based Questions

### Q21. What is the output?

```java
int a = 5;
System.out.println(a++);
System.out.println(a);
```

Answer:
```text
5
6
```

Explanation: Post-increment uses the old value before increasing it.

### Q22. What is the output?

```java
int a = 5;
System.out.println(++a);
System.out.println(a);
```

Answer:
```text
6
6
```

Explanation: Pre-increment increases the value before using it.

### Q23. What is the output?

```java
int a = 10;
int b = 20;

System.out.println(a++ + ++b);
```

Answer:
```text
31
```

Explanation:
- `a++` contributes 10, then `a` becomes 11.
- `++b` makes `b` 21 and contributes 21.
- Result = 10 + 21 = 31.

### Q24. What is the output?

```java
System.out.println(10 + 5 * 2);
```

Answer:
```text
20
```

Explanation: Multiplication has higher precedence than addition.

### Q25. What is the output?

```java
int a = 10;
System.out.println(a > 5 && a < 20);
```

Answer:
```text
true
```

### Q26. What is the output?

```java
int a = 10;
System.out.println(a < 5 || a == 10);
```

Answer:
```text
true
```

### Q27. What is the output?

```java
int a = 5;
System.out.println(a & 3);
```

Answer:
```text
1
```

Explanation:
```text
5 = 0101
3 = 0011
    ----
    0001
```

### Q28. What is the output?

```java
int a = 5;
System.out.println(a ^ 3);
```

Answer:
```text
6
```

### Q29. What is the output?

```java
System.out.println(~5);
```

Answer:
```text
-6
```

### Q30. What is the output?

```java
int a = 8;
System.out.println(a << 1);
System.out.println(a >> 1);
```

Answer:
```text
16
4
```

### Q31. What is the output?

```java
int a = 10;
int b = 3;

System.out.println(a / b);
System.out.println(a % b);
```

Answer:
```text
3
1
```

### Q32. What is the output?

```java
int a = 10;

System.out.println(a > 5 ? "Yes" : "No");
```

Answer:
```text
Yes
```

---

## 4. Advanced Interview Questions

### Q33. Why does 10 / 3 return 3 instead of 3.33?
Because both operands are integers. Integer division discards the fractional part.

### Q34. How can we get a decimal result from integer division?
Convert at least one operand to a floating-point type.

Example:
```java
System.out.println((double) 10 / 3);
```

Output:
```text
3.3333333333333335
```

### Q35. Can we use && and || with integer values?
No. Java requires boolean operands for logical AND and OR.

### Q36. Can we use == with String objects?
Yes, but it compares references, not String content. Use `equals()` for content comparison.

### Q37. Can we use instanceof with primitive data types?
No. `instanceof` works with reference types.

### Q38. What happens when we divide an integer by zero?
Java throws `ArithmeticException`.

### Q39. What happens when we divide a floating-point number by zero?
Positive or negative infinity may result. `0.0 / 0.0` results in NaN.

### Q40. Is the ternary operator a replacement for every if-else statement?
No. It is best for simple expressions. Complex logic is generally clearer with if-else.

### Q41. Does Java evaluate operands from left to right?
Java generally evaluates operands from left to right, even when operator precedence determines grouping.

### Q42. Can operator precedence be changed?
Yes. Parentheses can explicitly control grouping.

### Q43. What is the result of 5 + 2.5?
The result is `7.5` of type `double`, due to numeric promotion.

### Q44. What is the difference between precedence and associativity?
- Precedence determines which operators are grouped first.
- Associativity determines grouping direction when operators have equal precedence.

### Q45. What is the result of 10 - 5 - 2?
The result is `3` because subtraction is left-associative:
`(10 - 5) - 2 = 3`.

---

## 5. MAANG-Level Conceptual Questions

### Q46. Why is a++ not always equivalent to ++a?
Because they produce different expression values. Post-increment uses the old value, while pre-increment uses the updated value.

### Q47. What is short-circuit behavior in this example?

```java
int a = 10;
boolean result = a < 5 && ++a > 5;
System.out.println(a);
```

Answer:
```text
10
```

Explanation: The first condition is false, so Java skips the second condition. `a` is not incremented.

### Q48. What is the output?

```java
int a = 10;
boolean result = a > 5 || ++a > 10;
System.out.println(a);
```

Answer:
```text
10
```

Explanation: The first condition is true, so Java skips the second condition.

### Q49. What is the output?

```java
int a = 5;
int b = 2;

System.out.println(a / b * 2);
```

Answer:
```text
4
```

Explanation: Division and multiplication have equal precedence and are evaluated left to right.

### Q50. Why can left shift cause overflow?
Because bits shifted beyond the fixed width of an integer are discarded. The resulting value may differ from the mathematical multiplication result.

### Q51. What is the output?

```java
int a = -8;

System.out.println(a >> 1);
System.out.println(a >>> 1);
```

Answer:
```text
-4
2147483644
```

Explanation:
- `>>` preserves the sign.
- `>>>` fills the leftmost bit positions with zeros.

### Q52. What is the output?

```java
System.out.println(5 + 2 + "Java");
System.out.println("Java" + 5 + 2);
```

Answer:
```text
7Java
Java52
```

Explanation: String concatenation follows left-to-right evaluation.

### Q53. What is the output?

```java
int a = 5;
a += 2.5;

System.out.println(a);
```

Answer:
```text
7
```

Explanation: Compound assignment converts the result back to the left-hand type. The fractional part is discarded.

### Q54. What happens when we compare two objects using ==?
It checks whether both references point to the same object, not whether their contents are equal.

### Q55. Can a ternary operator return different data types?
Yes, but Java applies type rules to determine the resulting expression type. Some combinations require conversion or may fail compilation.

### Q56. Why should nested ternary operators be avoided?
They can make code difficult to read, understand and maintain.

---

# End of Java Operators Interview Questions