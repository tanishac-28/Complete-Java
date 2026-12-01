# Java Data Types – Complete Interview Questions and Answers

## 1. Basic Concepts

### Q1. What are data types in Java?
Data types define what kind of values a variable can store.

### Q2. How many categories of data types are there in Java?
Two:
1. Primitive data types
2. Non-primitive (reference) data types

### Q3. How many primitive data types does Java have?
Eight: byte, short, int, long, float, double, char and boolean.

### Q4. Is String a primitive data type?
No. String is a reference type.

### Q5. What is the difference between primitive and reference types?
Primitive variables store primitive values. Reference variables store references to objects or arrays.

### Q6. Can a reference variable store null?
Yes. Primitive variables cannot store null.

---

## 2. Primitive Data Types

### Q7. What is the size of each primitive data type?

| Type | Size |
|---|---:|
| byte | 8 bits |
| short | 16 bits |
| int | 32 bits |
| long | 64 bits |
| float | 32 bits |
| double | 64 bits |
| char | 16 bits |
| boolean | Not specified |

### Q8. What is the range of byte?
-128 to 127.

### Q9. What is the range of short?
-32,768 to 32,767.

### Q10. What is the range of int?
-2³¹ to 2³¹ - 1.

### Q11. What is the range of long?
-2⁶³ to 2⁶³ - 1.

### Q12. What is the difference between float and double?
Float uses 32 bits, while double uses 64 bits. Double generally provides greater precision.

### Q13. Why do we write f after a float value?
Decimal literals are double by default. The suffix f makes the literal a float.

```java
float price = 10.5f;
```

### Q14. Why do we write L after a long value?
Integer literals are int by default. L makes the literal a long.

```java
long number = 100000L;
```

### Q15. What is the default type of an integer literal?
int.

### Q16. What is the default type of a decimal literal?
double.

### Q17. What are the default values of primitive instance variables?

| Type | Default |
|---|---|
| byte, short, int, long | 0 |
| float, double | 0.0 |
| char | '\u0000' |
| boolean | false |

### Q18. Do local variables get default values?
No. Local variables must be initialized before use.

### Q19. What is the size of boolean in Java?
The Java language does not specify a fixed memory size for boolean.

### Q20. Is char an integer type?
char is an unsigned 16-bit UTF-16 code unit. It can participate in arithmetic operations.

---

## 3. Type Casting and Type Promotion

### Q21. What is type casting?
Converting a value from one data type to another.

### Q22. What are the two types of type casting?
1. Widening casting
2. Narrowing casting

### Q23. What is widening casting?
Converting a smaller compatible numeric type into a larger numeric type. It is generally automatic.

```java
int number = 100;
double value = number;
```

### Q24. What is narrowing casting?
Converting a larger numeric type into a smaller numeric type. It requires explicit casting and may lose information.

```java
double value = 10.75;
int number = (int) value;
```

### Q25. What is type promotion?
Java automatically promotes byte, short and char operands to int during most arithmetic operations.

### Q26. What is the result type of byte + byte?
int.

### Q27. What is the result type of short + short?
int.

### Q28. What is the result type of char + char?
int.

### Q29. Why does byte + byte produce int?
Java performs binary numeric promotion, converting both operands to int before arithmetic.

### Q30. What happens when int and double are added?
The int is promoted to double, and the result is double.

---

## 4. Wrapper Classes

### Q31. What are wrapper classes?
Wrapper classes represent primitive values as objects.

### Q32. Name all eight wrapper classes.

| Primitive | Wrapper |
|---|---|
| byte | Byte |
| short | Short |
| int | Integer |
| long | Long |
| float | Float |
| double | Double |
| char | Character |
| boolean | Boolean |

### Q33. What is autoboxing?
Automatic conversion of a primitive value into its corresponding wrapper object.

```java
Integer number = 10;
```

### Q34. What is unboxing?
Automatic conversion of a wrapper object into its primitive value.

```java
Integer number = 10;
int value = number;
```

### Q35. What is the difference between int and Integer?
int is a primitive type. Integer is a wrapper class and a reference type.

### Q36. Can wrapper objects be null?
Yes.

### Q37. What happens when null is unboxed?
A NullPointerException occurs.

```java
Integer number = null;
int value = number; // NullPointerException
```

### Q38. Why are wrapper classes useful?
They are useful in collections, generics and APIs that require objects.

```java
ArrayList<Integer> numbers = new ArrayList<>();
```

---

## 5. var, final and Constants

### Q39. What is var in Java?
var allows the compiler to infer a local variable's type from its initializer. It was introduced in Java 10.

### Q40. Is var dynamically typed?
No. Java determines its type at compile time.

### Q41. Can var be used without initialization?
No.

### Q42. Can var be used for instance variables?
No. It is restricted to local variable declarations.

### Q43. What is the final keyword?
It prevents reassignment of a variable after initialization.

### Q44. Can a final object be modified?
Yes, if the object is mutable. The reference cannot be reassigned, but the object's state may change.

### Q45. What is a constant in Java?
A value intended not to change. A common declaration is static final.

```java
static final double PI = 3.14159;
```

### Q46. What is the difference between final and static final?
final prevents reassignment. static final additionally makes a field belong to the class rather than individual objects.

---

## 6. Scope and Lifetime

### Q47. What is variable scope?
Scope defines where a variable can be accessed.

### Q48. What is variable lifetime?
Lifetime describes how long a variable's associated storage or value exists during execution.

### Q49. What are the three common types of variables in Java?
1. Local variables
2. Instance variables
3. Static variables

### Q50. What is an instance variable?
A variable declared inside a class but outside methods, constructors and blocks. Each object gets its own instance variable.

### Q51. What is a static variable?
A variable declared using static. It belongs to the class and is shared among its instances.

### Q52. Can a static method directly access an instance variable?
No. It needs an object reference to access an instance variable.

---

## 7. Tricky Interview Questions

### Q53. Can we store a decimal value in an int?
Not directly. Explicit narrowing casting is required.

### Q54. What happens when an integer overflows?
Java integer arithmetic wraps around according to fixed-width two's complement representation. It does not automatically throw an exception.

### Q55. Can we assign a char to an int?
Yes. A char can be widened to int.

```java
char letter = 'A';
int value = letter; // 65
```

### Q56. Can we assign an int to a char?
Yes, with explicit casting.

```java
int value = 65;
char letter = (char) value; // 'A'
```

### Q57. Are arrays primitive or reference types?
Arrays are reference types, even when they store primitive values.

### Q58. Is Java pass-by-value or pass-by-reference?
Java is always pass-by-value. For objects, the copied value is the object reference.

### Q59. Can a primitive variable be null?
No.

### Q60. Can two reference variables refer to the same object?
Yes.

### Q61. Is a final variable always a constant?
No. A final reference may point to a mutable object. A compile-time constant has additional requirements.

### Q62. Can we change the value of a static final variable after initialization?
No. It cannot be reassigned after initialization.

### Q63. Why is double preferred over float for general decimal calculations?
Double offers greater precision and is Java's default floating-point literal type. For exact financial calculations, BigDecimal is generally more appropriate.

### Q64. Does Java support unsigned integer primitive types?
No. Java's byte, short, int and long are signed. Some wrapper APIs provide unsigned operations.

### Q65. What is the difference between == and equals() for wrapper objects?
For wrapper objects, == compares references, while equals() compares represented values.

### Q66. What is the Integer cache?
Java caches certain Integer objects, including values from -128 to 127 as required by the specification.

Example:

```java
Integer a = 100;
Integer b = 100;

System.out.println(a == b); // true
```

However, do not rely on == for wrapper value comparison. Use equals().

---

## Final Revision Checklist

- [ ] Primitive data types
- [ ] Data type sizes and ranges
- [ ] Default values
- [ ] Type casting
- [ ] Type promotion
- [ ] Wrapper classes
- [ ] Autoboxing and unboxing
- [ ] var keyword
- [ ] final keyword
- [ ] Constants
- [ ] Scope and lifetime
- [ ] Primitive vs reference types
- [ ] Integer overflow
- [ ] Integer cache
- [ ] == vs equals()
- [ ] Java pass-by-value
