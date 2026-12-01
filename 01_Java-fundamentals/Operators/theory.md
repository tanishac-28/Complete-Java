# Java Operators – Complete Notes

## 1. Introduction to Operators

Operators are special symbols used to perform operations on variables and values.

### Example

```java
int a = 10;
int b = 5;

int result = a + b;
System.out.println(result);
```

Output:
```text
15
```

### Categories of Java Operators

1. Arithmetic Operators
2. Unary Operators
3. Relational Operators
4. Logical Operators
5. Assignment Operators
6. Compound Assignment Operators
7. Bitwise Operators
8. Shift Operators
9. Ternary Operator
10. instanceof Operator

### Important Interview Points

1. Operators perform operations on operands.
2. An operand is a value or variable on which an operator works.
3. Java operators can be unary, binary or ternary depending on the number of operands.

---

## 2. Arithmetic Operators

Arithmetic operators perform mathematical operations.

### Operators

| Operator | Meaning | Example |
|---|---|---|
| + | Addition | a + b |
| - | Subtraction | a - b |
| * | Multiplication | a * b |
| / | Division | a / b |
| % | Modulus (remainder) | a % b |

### Example

```java
int a = 10;
int b = 3;

System.out.println(a + b);
System.out.println(a - b);
System.out.println(a * b);
System.out.println(a / b);
System.out.println(a % b);
```

Output:
```text
13
7
30
3
1
```

### Important Interview Points

1. `/` performs division.
2. `%` returns the remainder.
3. Integer division removes the fractional part.
4. Division by zero using integer operands causes ArithmeticException.
5. Floating-point division by zero produces infinity or NaN, depending on the operation.
6. `+` is also used for String concatenation.

### String Concatenation Example

```java
System.out.println("Java " + "Programming");
System.out.println("Age: " + 18);
```

Output:
```text
Java Programming
Age: 18
```

---

## 3. Unary Operators

Unary operators work with only one operand.

### Operators

| Operator | Meaning |
|---|---|
| + | Unary plus |
| - | Unary minus |
| ++ | Increment |
| -- | Decrement |
| ! | Logical NOT |
| ~ | Bitwise complement |

### Increment Operator (++)

Increases the value by 1.

Example:

```java
int a = 10;
a++;

System.out.println(a);
```

Output:
```text
11
```

### Decrement Operator (--)

Decreases the value by 1.

Example:

```java
int a = 10;
a--;

System.out.println(a);
```

Output:
```text
9
```

### Pre-Increment (++a)

First increases the value, then uses it.

```java
int a = 10;
int b = ++a;

System.out.println(a);
System.out.println(b);
```

Output:
```text
11
11
```

### Post-Increment (a++)

First uses the current value, then increases it.

```java
int a = 10;
int b = a++;

System.out.println(a);
System.out.println(b);
```

Output:
```text
11
10
```

### Important Interview Points

1. `++a` is pre-increment.
2. `a++` is post-increment.
3. Pre-increment updates before the value is used.
4. Post-increment uses the old value before updating.
5. Incrementing a variable does not change its declared data type.

---

## 4. Relational Operators

Relational operators compare two values and return a boolean result.

### Operators

| Operator | Meaning |
|---|---|
| == | Equal to |
| != | Not equal to |
| > | Greater than |
| < | Less than |
| >= | Greater than or equal to |
| <= | Less than or equal to |

### Example

```java
int a = 10;
int b = 20;

System.out.println(a == b);
System.out.println(a != b);
System.out.println(a > b);
System.out.println(a < b);
System.out.println(a >= b);
System.out.println(a <= b);
```

Output:
```text
false
true
false
true
false
true
```

### Important Interview Points

1. Relational operators return `true` or `false`.
2. `==` compares primitive values.
3. For reference types, `==` compares object references.
4. `equals()` is generally used to compare object content when the class implements it appropriately.
5. `=` is assignment, whereas `==` is comparison.

---

## 5. Logical Operators

Logical operators combine or reverse boolean expressions.

### Operators

| Operator | Meaning |
|---|---|
| && | Logical AND |
| || | Logical OR |
| ! | Logical NOT |

### Logical AND (&&)

Returns true only when both conditions are true.

| A | B | A && B |
|---|---|---|
| true | true | true |
| true | false | false |
| false | true | false |
| false | false | false |

Example:

```java
int age = 20;

System.out.println(age >= 18 && age <= 30);
```

Output:
```text
true
```

### Logical OR (||)

Returns true when at least one condition is true.

| A | B | A || B |
|---|---|---|
| true | true | true |
| true | false | true |
| false | true | true |
| false | false | false |

Example:

```java
int age = 16;

System.out.println(age < 18 || age > 60);
```

Output:
```text
true
```

### Logical NOT (!)

Reverses a boolean value.

Example:

```java
boolean isJavaEasy = true;

System.out.println(!isJavaEasy);
```

Output:
```text
false
```

### Important Interview Points

1. `&&` means both conditions must be true.
2. `||` means at least one condition must be true.
3. `!` reverses a boolean value.
4. Logical AND and OR use short-circuit evaluation.
5. `&&` skips the second condition if the first is false.
6. `||` skips the second condition if the first is true.

---

## 6. Assignment Operators

Assignment operators assign values to variables.

### Operators

| Operator | Example | Meaning |
|---|---|---|
| = | a = 10 | Assign |
| += | a += 5 | Add and assign |
| -= | a -= 5 | Subtract and assign |
| *= | a *= 5 | Multiply and assign |
| /= | a /= 5 | Divide and assign |
| %= | a %= 5 | Remainder and assign |

### Example

```java
int a = 10;

a += 5;
System.out.println(a);

a -= 3;
System.out.println(a);

a *= 2;
System.out.println(a);

a /= 4;
System.out.println(a);

a %= 3;
System.out.println(a);
```

Output:
```text
15
12
24
6
0
```

### Important Interview Points

1. `=` assigns a value.
2. Compound assignment operators perform an operation and assign the result.
3. Compound assignments include an implicit conversion to the variable's type.

---

## 7. Compound Assignment Operators

Compound assignment operators combine an arithmetic or bitwise operation with assignment.

### Examples

```java
int number = 10;

number += 5;  // number = number + 5
number -= 3;  // number = number - 3
number *= 2;  // number = number * 2
number /= 4;  // number = number / 4
number %= 3;  // number = number % 3
```

### Important Interview Point

Compound assignment can perform an implicit narrowing conversion.

Example:

```java
byte number = 10;

number += 5; 
```

This is valid.

But:

```java
byte number = 10;

// number = number + 5; // Compilation error
```

Why?

- `number + 5` produces an `int`.
- Assigning an `int` directly to a `byte` requires narrowing.
- `+=` includes the implicit conversion.

---

## 8. Bitwise Operators

Bitwise operators perform operations on individual bits of integer values.

### Operators

| Operator | Meaning |
|---|---|
| & | Bitwise AND |
| \| | Bitwise OR |
| ^ | Bitwise XOR |
| ~ | Bitwise complement |

### Example

Consider:

```text
A = 5  = 0101
B = 3  = 0011
```

### Bitwise AND (&)

Returns 1 only when both bits are 1.

```text
0101
0011
----
0001
```

Result: 1

### Bitwise OR (|)

Returns 1 when at least one bit is 1.

```text
0101
0011
----
0111
```

Result: 7

### Bitwise XOR (^)

Returns 1 when the two bits are different.

```text
0101
0011
----
0110
```

Result: 6

### Bitwise NOT (~)

Reverses every bit.

Example:

```java
int a = 5;
System.out.println(~a);
```

Output:
```text
-6
```

### Java Example

```java
int a = 5;
int b = 3;

System.out.println(a & b);
System.out.println(a | b);
System.out.println(a ^ b);
System.out.println(~a);
```

Output:
```text
1
7
6
-6
```

### Important Interview Points

1. Bitwise operators work on integer types: `byte`, `short`, `char`, `int`, and `long`.
2. Smaller integer types are promoted to `int` during these operations.
3. `&` is bitwise AND.
4. `|` is bitwise OR.
5. `^` is bitwise XOR.
6. `~` flips all bits.
7. Java uses two's-complement representation for signed integer values.

---

## 9. Shift Operators

Shift operators move the bits of an integer left or right.

### Operators

| Operator | Meaning |
|---|---|
| << | Left shift |
| >> | Signed right shift |
| >>> | Unsigned right shift |

### Left Shift (<<)

Moves bits to the left and fills the empty right positions with zeros.

Example:

```java
int a = 5;

System.out.println(a << 1);
System.out.println(a << 2);
```

Output:
```text
10
20
```

### Signed Right Shift (>>)

Moves bits to the right and preserves the sign bit.

Example:

```java
int a = 8;

System.out.println(a >> 1);
System.out.println(a >> 2);
```

Output:
```text
4
2
```

### Unsigned Right Shift (>>>)

Moves bits to the right and fills empty left positions with zeros.

Example:

```java
int a = -8;

System.out.println(a >> 1);
System.out.println(a >>> 1);
```

Output:
```text
-4
2147483644
```

### Important Interview Points

1. `<<` shifts bits to the left.
2. `>>` preserves the sign bit.
3. `>>>` fills left positions with zeros.
4. Shift distances are masked according to the operand width: 5 bits for `int` and 6 bits for `long`.
5. Left shift can cause overflow.
6. Left shift is not always equivalent to multiplication when overflow occurs.

---

## 10. Ternary Operator

The ternary operator is a shorthand for an if-else expression.

It uses three operands.

### Syntax

```java
condition ? expression1 : expression2;
```

- If the condition is true, expression1 is selected.
- If the condition is false, expression2 is selected.

### Example 1

```java
int age = 20;

String result = (age >= 18) ? "Adult" : "Minor";

System.out.println(result);
```

Output:
```text
Adult
```

### Example 2

```java
int a = 10;
int b = 20;

int maximum = (a > b) ? a : b;

System.out.println(maximum);
```

Output:
```text
20
```

### Important Interview Points

1. Ternary is the only operator in Java that uses three operands.
2. It is commonly used as a shorter alternative to simple if-else statements.
3. Both result expressions must be compatible with the required result type.
4. Nested ternary expressions can reduce readability.

---

## 11. instanceof Operator

The `instanceof` operator checks whether an object is an instance of a particular class, subclass, or implementation of an interface.

It returns a boolean result.

### Example

```java
String name = "Java";

System.out.println(name instanceof String);
System.out.println(name instanceof Object);
```

Output:
```text
true
true
```

### Example with Inheritance

```java
class Animal {
}

class Dog extends Animal {
}

public class Main {
    public static void main(String[] args) {

        Dog dog = new Dog();

        System.out.println(dog instanceof Dog);
        System.out.println(dog instanceof Animal);
    }
}
```

Output:
```text
true
true
```

### Important Interview Points

1. `instanceof` checks an object's type compatibility.
2. It returns a boolean value.
3. It works with reference types, not primitive values.
4. It can check classes, subclasses, and interfaces.
5. Checking a null reference using `instanceof` returns false.
6. Modern Java supports pattern matching with `instanceof`.

### Pattern Matching Example

```java
Object value = "Java";

if (value instanceof String text) {
    System.out.println(text.length());
}
```

Output:
```text
4
```

---

## 12. Operator Precedence and Associativity

Operator precedence determines which operator is evaluated first in an expression.

Associativity determines the evaluation direction when operators have the same precedence.

### Basic Precedence Order (High to Low)

| Priority | Operators |
|---|---|
| 1 | Postfix: `expr++`, `expr--` |
| 2 | Unary: `++`, `--`, `+`, `-`, `!`, `~` |
| 3 | Multiplicative: `*`, `/`, `%` |
| 4 | Additive: `+`, `-` |
| 5 | Shift: `<<`, `>>`, `>>>` |
| 6 | Relational: `<`, `>`, `<=`, `>=`, `instanceof` |
| 7 | Equality: `==`, `!=` |
| 8 | Bitwise AND: `&` |
| 9 | Bitwise XOR: `^` |
| 10 | Bitwise OR: `|` |
| 11 | Logical AND: `&&` |
| 12 | Logical OR: `||` |
| 13 | Ternary: `?:` |
| 14 | Assignment: `=`, `+=`, `-=`, etc. |

### Example

```java
int result = 10 + 5 * 2;

System.out.println(result);
```

Output:
```text
20
```

Multiplication is performed before addition.

### Associativity Example

```java
int result = 20 / 5 * 2;

System.out.println(result);
```

Output:
```text
8
```

Multiplication and division have the same precedence and are evaluated from left to right.

### Important Interview Points

1. Multiplication has higher precedence than addition.
2. Parentheses can change the evaluation order.
3. Most binary arithmetic operators are left-associative.
4. Assignment operators are right-associative.
5. Precedence determines grouping, not necessarily the order in which every operand is evaluated.

---

# End of Java Operators