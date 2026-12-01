# Java Data Types – Complete Notes

## 1. Introduction to Data Types

A data type specifies what kind of value a variable can store.

Java is a statically typed language, which means every variable must have a declared type.

### Categories of Data Types

Java data types are divided into two categories:

1. Primitive Data Types
2. Non-Primitive (Reference) Data Types

### Primitive Data Types
- Store simple values directly.
- Java has 8 primitive data types.
- Examples: `int`, `char`, `boolean`, `double`.

### Non-Primitive Data Types
- Store references to objects.
- Can have methods and properties.
- Examples: `String`, Arrays, Classes, Interfaces.

### Example

```java
int age = 18;
String name = "Tanisha";
```

### Important Interview Points

1. Java has exactly 8 primitive data types.
2. String is not a primitive data type.
3. Java is a statically typed language.
4. Every variable must have a declared type, except when using local variable type inference with `var`.

---

## 2. Integer Primitive Data Types

Java has four integer primitive data types:

### byte
- Size: 8 bits (1 byte)
- Range: -128 to 127
- Example: `byte age = 18;`

### short
- Size: 16 bits (2 bytes)
- Range: -32,768 to 32,767
- Example: `short number = 30000;`

### int
- Size: 32 bits (4 bytes)
- Range: -2^31 to 2^31 - 1
- Example: `int population = 1000000;`

### long
- Size: 64 bits (8 bytes)
- Range: -2^63 to 2^63 - 1
- Example: `long population = 9000000000L;`

### Important Interview Points

1. `int` is Java's default integer literal type.
2. `long` literals can use the `L` suffix.
3. All four types store whole numbers.
4. Integer types use signed two's-complement representation.
5. The range formula for an n-bit signed integer is:
   - Minimum: -2^(n-1)
   - Maximum: 2^(n-1) - 1.

---

## 3. Floating-Point Data Types

Java has two floating-point primitive data types.

### float
- Size: 32 bits (4 bytes)
- Precision: Approximately 6–7 decimal digits
- Example: `float price = 99.5f;`

### double
- Size: 64 bits (8 bytes)
- Precision: Approximately 15–16 decimal digits
- Example: `double salary = 45000.75;`

### Important Interview Points

1. `double` is Java's default floating-point literal type.
2. Float literals require the `f` or `F` suffix.
3. Both types follow IEEE 754 floating-point representation.
4. Floating-point arithmetic may produce precision errors.
5. Use `BigDecimal` when exact decimal arithmetic is required, such as financial calculations.

---

## 4. Character Data Type

The `char` data type stores a single 16-bit UTF-16 code unit.

### Properties
- Size: 16 bits (2 bytes)
- Range: 0 to 65,535
- Uses single quotes.
- Stores a UTF-16 code unit.

### Example

```java
char grade = 'A';
char symbol = '$';
char number = '7';
```

### Unicode Example

```java
char letter = '\u0041';
System.out.println(letter);
```

Output:
```text
A
```

### Important Interview Points

1. `char` is an unsigned 16-bit primitive data type.
2. Character literals use single quotes.
3. String literals use double quotes.
4. A `char` can represent a UTF-16 code unit, not necessarily an entire Unicode character.
5. `char` participates in arithmetic operations through numeric promotion.

---

## 5. Boolean Data Type

The `boolean` data type stores only two possible values.

### Values
- `true`
- `false`

### Example

```java
boolean isJavaEasy = true;
boolean isLoggedIn = false;
```

### Important Interview Points

1. Boolean variables represent logical conditions.
2. Java does not allow integers to be used directly as boolean values.
3. Boolean expressions are commonly used in `if`, `while`, and `for` statements.
4. Java does not specify the exact memory size of a boolean.

---

## 6. Default Values of Data Types

Java automatically assigns default values to instance and static variables.

### Default Values

| Data Type | Default Value |
|---|---|
| byte | 0 |
| short | 0 |
| int | 0 |
| long | 0L |
| float | 0.0f |
| double | 0.0d |
| char | '\u0000' |
| boolean | false |
| Reference | null |

### Example

```java
class Student {
    int age;
    boolean isActive;
    String name;

    void display() {
        System.out.println(age);
        System.out.println(isActive);
        System.out.println(name);
    }
}
```

### Important Interview Points

1. Instance variables receive default values.
2. Static variables receive default values.
3. Local variables do not receive default values.
4. A local variable must be initialized before it is used.
5. Reference variables have `null` as their default value when they are instance or static fields.

---

## 7. Type Casting in Java

Type casting means converting a value from one data type to another.

Java supports two main types of primitive type conversion.

### 1. Widening Casting

Converting a smaller compatible primitive type into a larger type.

- Done automatically.
- Generally does not lose range.
- May lose precision when converting an integer to a floating-point type.

Example:

```java
int number = 100;
double result = number;
```

### 2. Narrowing Casting

Converting a larger primitive type into a smaller type.

- Requires explicit casting.
- May lose information.
- Can cause overflow or truncation.

Example:

```java
double price = 99.99;
int result = (int) price;
```

Output:
```text
99
```

### Important Interview Points

1. Widening casting is generally automatic.
2. Narrowing casting requires explicit casting.
3. Narrowing a floating-point value to an integer removes the fractional part; it does not round.
4. Narrowing can cause data loss.
5. Type casting changes the value's type, not the original variable's declared type.

---

## 8. Type Promotion in Java

Type promotion means automatically converting smaller numeric types into larger numeric types during arithmetic operations.

### Rules

1. `byte`, `short`, and `char` are promoted to `int` during most arithmetic operations.
2. If one operand is `long`, the result is generally `long`.
3. If one operand is `float`, the result is generally `float`.
4. If one operand is `double`, the result is generally `double`.

### Example 1

```java
byte a = 10;
byte b = 20;

int result = a + b;
```

### Example 2

```java
int a = 10;
double b = 5.5;

double result = a + b;
```

### Important Interview Points

1. `byte + byte` produces an `int`.
2. `short + short` produces an `int`.
3. `char + char` produces an `int`.
4. Arithmetic operations involving smaller integer types generally promote them to `int`.
5. Compound assignment operators perform an implicit narrowing conversion.

Example:

```java
byte number = 10;
number += 5;
```

---

## 9. Wrapper Classes

Wrapper classes convert primitive data types into objects.

Java provides one wrapper class for every primitive data type.

### Primitive and Wrapper Classes

| Primitive | Wrapper Class |
|---|---|
| byte | Byte |
| short | Short |
| int | Integer |
| long | Long |
| float | Float |
| double | Double |
| char | Character |
| boolean | Boolean |

### Example

```java
int number = 100;

Integer obj = Integer.valueOf(number);
```

### Important Interview Points

1. Every primitive type has a corresponding wrapper class.
2. Wrapper classes are immutable.
3. Wrapper objects can store `null`.
4. Wrapper classes provide useful methods for conversion and parsing.
5. Collections such as `ArrayList` store objects, not primitive values.

---

## 10. Autoboxing and Unboxing

Java automatically converts between primitive types and their corresponding wrapper classes.

### Autoboxing

Converting a primitive value into its wrapper object automatically.

Example:

```java
int number = 100;
Integer obj = number;
```

### Unboxing

Converting a wrapper object into its primitive value automatically.

Example:

```java
Integer obj = 100;
int number = obj;
```

### Important Interview Points

1. Autoboxing converts primitives into wrapper objects.
2. Unboxing converts wrapper objects into primitives.
3. Java performs these conversions automatically.
4. Unboxing a `null` wrapper object causes `NullPointerException`.
5. Repeated boxing and unboxing can create unnecessary overhead.

---

## 11. The var Keyword

The `var` keyword allows Java to infer the type of a local variable from its initializer.

Introduced in Java 10.

### Example

```java
var name = "Tanisha";
var age = 18;
var salary = 45000.50;
```

The compiler infers:
- `name` as String
- `age` as int
- `salary` as double

### Important Interview Points

1. `var` was introduced in Java 10.
2. It is used for local variable type inference.
3. Java remains statically typed when using `var`.
4. A `var` variable must be initialized when declared.
5. `var` cannot be used for instance fields, method parameters, or return types.
6. `var` cannot be initialized with only `null`.

---

## 12. The final Keyword with Variables

The `final` keyword prevents a variable from being reassigned after initialization.

### Example

```java
final int AGE = 18;
```

Reassigning it causes a compilation error.

### Final Reference Variables

A final reference cannot point to another object after assignment, but the object's internal state may still change if it is mutable.

Example:

```java
final StringBuilder name = new StringBuilder("Java");

name.append(" Programming");
```

This is valid because the reference is unchanged.

### Important Interview Points

1. A final variable can be assigned only once.
2. A blank final variable is declared without initialization and must be assigned before use.
3. A final reference cannot be reassigned.
4. A final reference does not automatically make the referenced object immutable.
5. `final` variables are not all compile-time constants.

---

## 13. Constants in Java

A constant is a value that should not change during program execution.

Java commonly uses `static final` to declare class-level constants.

### Example

```java
class Student {
    static final double PI = 3.14159;
}
```

### Naming Convention

- Constant names are generally written in uppercase.
- Multiple words are separated using underscores.

Example:

```java
static final int MAX_SIZE = 100;
```

### Important Interview Points

1. `final` prevents reassignment.
2. `static final` is commonly used for class-level constants.
3. Compile-time constants must meet specific rules, including having a constant expression initializer.
4. Not every `static final` reference is a compile-time constant.
5. Constants are generally declared using uppercase naming conventions.

---

## 14. Variable Scope and Lifetime

Scope defines where a variable can be accessed.

Lifetime defines how long a variable exists during program execution.

### Local Variables
- Declared inside a method, constructor, or block.
- Accessible only within their scope.
- Must be initialized before use.

### Instance Variables
- Declared inside a class but outside methods.
- Belong to an object.
- Each object has its own instance variables.
- Receive default values.

### Static Variables
- Declared using the `static` keyword.
- Belong to the class rather than individual objects.
- Shared among instances of the class.
- Receive default values.

### Example

```java
class Student {
    int age = 18;
    static String college = "ABC College";

    void display() {
        int marks = 90;
        System.out.println(marks);
    }
}
```

### Important Interview Points

1. Local variables belong to methods or blocks.
2. Instance variables belong to objects.
3. Static variables belong to classes.
4. Local variables do not receive default values.
5. Instance and static variables receive default values.
6. A local variable's scope ends when its enclosing block finishes.

---

## 15. Primitive Types vs Reference Types

Java variables can hold primitive values or references to objects.

### Primitive Types
- Store values directly.
- Have fixed primitive types.
- Cannot be assigned `null`.
- Examples: `int`, `double`, `char`, `boolean`.

### Reference Types
- Store references to objects.
- Can refer to objects or be `null`.
- Can have methods and fields.
- Examples: `String`, Arrays, Classes.

### Example

```java
int number = 100;
String name = "Java";
```

### Important Interview Points

1. Primitive types are not objects.
2. Reference types refer to objects.
3. A reference variable can contain `null`.
4. Strings are reference types.
5. Java passes all arguments by value, including object references.
6. Passing an object reference copies the reference value, not the object itself.

---

## 16. Integer Overflow

Integer overflow occurs when an arithmetic result exceeds the range of a fixed-width integer type.

### Example

```java
int number = Integer.MAX_VALUE;
number = number + 1;

System.out.println(number);
```

Output:

```text
-2147483648
```

### Important Interview Points

1. Java integer arithmetic does not automatically throw an exception on overflow.
2. Integer values wrap around within their fixed-width representation.
3. `Integer.MAX_VALUE` is the maximum value of an int.
4. `Integer.MIN_VALUE` is the minimum value of an int.
5. Use a larger type or checked arithmetic methods when overflow must be detected.

---

## 17. Null in Java

`null` represents the absence of an object reference.

### Example

```java
String name = null;
```

### Important Interview Points

1. `null` can be assigned to reference variables.
2. Primitive variables cannot store `null`.
3. Calling an instance method through a null reference causes `NullPointerException`.
4. Unboxing a null wrapper object causes `NullPointerException`.
5. The `null` literal does not have a normal object type.

---

## 18. == Operator vs equals() Method

Both can be used for comparisons, but they have different purposes.

### == Operator
- Compares primitive values.
- For reference variables, compares whether both references point to the same object.

### equals() Method
- Used to compare object equality.
- Its behavior depends on the class implementation.
- Classes such as String override it to compare content.

### Example

```java
String a = new String("Java");
String b = new String("Java");

System.out.println(a == b);
System.out.println(a.equals(b));
```

Output:

```text
false
true
```

### Important Interview Points

1. `==` compares primitive values.
2. `==` compares object references when used with reference types.
3. `equals()` checks logical equality according to the class implementation.
4. String overrides `equals()` to compare content.
5. Use `equals()` when comparing wrapper object values.

---

## 19. Integer Caching

Java caches certain Integer objects to reduce object creation.

### Example

```java
Integer a = 100;
Integer b = 100;

System.out.println(a == b);
```

Output:

```text
true
```

### Cache Range

- Java guarantees caching for Integer values from -128 to 127.
- Additional values may be cached depending on the implementation or configuration.

### Important Interview Points

1. Integer caching is a feature of wrapper classes.
2. The guaranteed Integer cache range is -128 to 127.
3. `==` may return true for cached Integer objects.
4. Do not use `==` to compare wrapper values.
5. Use `equals()` to compare wrapper values.

---

## 20. Important Numeric Conversion Rules

Java follows specific rules when performing numeric conversions.

### Rules

1. Assigning an integer literal to a byte, short, or char is allowed when the value is a compile-time constant within the target type's range.
2. Arithmetic operations on byte, short, and char generally produce int.
3. Assigning a double value to an int requires explicit casting.
4. Assigning a long value to an int requires explicit casting.
5. Widening from long to float is allowed, but may lose precision.

### Example

```java
byte number = 100; // Valid

// byte value = 200; // Compilation error

int result = 10 + 20;
```

### Important Interview Points

1. Numeric conversions follow Java's type conversion rules.
2. Compile-time constant narrowing has special rules.
3. Arithmetic promotion can change the result type.
4. A valid widening conversion does not always guarantee exact precision.

---

# End of Java Data Types