# Java Data Types

## 1. What are Data Types?

A data type specifies the type of value a variable can store.

It tells the compiler:
- What kind of data can be stored.
- What operations can be performed.
- How the value should be interpreted.

### Example

```java
int age = 18;
double salary = 45000.50;
char grade = 'A';
boolean isEligible = true;
```

Here:
- `int` stores integer values.
- `double` stores decimal values.
- `char` stores a single character.
- `boolean` stores true or false.

## 2. Types of Data Types in Java

Java data types are divided into two main categories:

### A. Primitive Data Types

Java has exactly 8 primitive data types.

| Data Type |   Size        |   Example       |
|           |               |                 |
| byte      | 8 bits        |     100         |
| short     | 16 bits       |     2000        |
| int       | 32 bits       |     50000       |
| long      | 64 bits       |     90000L      |
| float     | 32 bits       |     10.5f       |
| double    | 64 bits       |     99.99       | 
| char      | 16 bits       |     'A'         |
| boolean   | JVM-dependent |     true        |

### B. Non-Primitive (Reference) Data Types

These represent references to objects.

Examples:
- String
- Arrays
- Classes
- Interfaces
- Enums

## 3. Primitive vs Non-Primitive

|           Primitive       |        Non-Primitive              |
|                           |                                   |
| 8 built-in types          | Many reference types              |
| Stores a value directly   | Stores a reference to an object   |
| Cannot be null            | Can be null                       |
| Does not have methods     | Objects can have methods          |
| Example: int              | Example: String                   |

## 4. Important Points

1. Java has 8 primitive data types.
2. String is not a primitive data type.
3. `char` uses single quotes, for example `'A'`.
4. String uses double quotes, for example `"Java"`.
5. `long` literals can use the `L` suffix.
6. `float` literals require the `f` or `F` suffix.
7. `boolean` accepts only `true` or `false`.


## 5. Integer Primitive Data Types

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
   - Maximum: 2^(n-1) - 1


## 6. Floating-Point Data Types

### float
- Size: 32 bits (4 bytes)
- Precision: Approximately 6–7 decimal digits.
- Requires `f` or `F` suffix for decimal literals.
- Example: `float price = 99.5f;`

### double
- Size: 64 bits (8 bytes)
- Precision: Approximately 15–16 decimal digits.
- Default type for decimal literals.
- Example: `double salary = 45000.75;`

## 7. Character Data Type

### char
- Size: 16 bits (2 bytes).
- Stores a single UTF-16 code unit.
- Range: 0 to 65,535.
- Uses single quotes.
- Example: `char grade = 'A';`

Note: Some Unicode characters require two char values (a surrogate pair).

## 8. Boolean Data Type

### boolean
- Stores only true or false.
- No fixed memory size is specified by the Java language.
- Example: `boolean isLoggedIn = true;`

## 9. Important Interview Points

1. `float` requires an `f` suffix for decimal literals.
2. `double` is the default decimal literal type.
3. `char` uses single quotes.
4. `String` uses double quotes.
5. Java does not specify the exact memory size of boolean.
6. `char` is an unsigned 16-bit UTF-16 code unit.
7. `float` and `double` use IEEE 754 floating-point representation.


## 10. Default Values in Java

Java automatically assigns default values to instance variables, static variables, and array elements.

| Data Type      | Default Value |
|                |               |
| byte           | 0             |
| short          | 0             |
| int            | 0             |
| long           | 0L            |
| float          | 0.0f          |
| double         | 0.0d          |
| char           | '\u0000'      |
| boolean        | false         |
| Reference types| null          |

### Local Variables vs Instance Variables

**Instance Variables:**
- Declared inside a class but outside methods, constructors, and blocks.
- Automatically receive default values.

**Static Variables:**
- Declared using the static keyword.
- Automatically receive default values.

**Local Variables:**
- Declared inside methods, constructors, or blocks.
- Must be initialized before being read.
- Do not receive automatically usable default values.

### Important Interview Points

1. Java does not allow reading an uninitialized local variable.
2. Instance variables receive default values.
3. Static variables receive default values.
4. Array elements receive default values.
5. Reference-type fields receive null by default.
6. Default values are different from explicitly initialized values.


## 11. Type Casting and Type Conversion

Type conversion means converting a value from one data type to another.

Java supports two main types of primitive conversions.

### A. Widening Casting (Implicit)

- Converts a smaller compatible primitive type into a larger type.
- Usually performed automatically by Java.
- Generally preserves the value.

Examples:

```java
int number = 100;
double result = number;
```

Common widening conversions:

- byte -> short, int, long, float, double
- short -> int, long, float, double
- char -> int, long, float, double
- int -> long, float, double
- long -> float, double
- float -> double

### B. Narrowing Casting (Explicit)

- Converts a larger primitive type into a smaller compatible type.
- Requires explicit casting.
- May cause loss of information.

Example:

```java
double price = 99.99;
int result = (int) price;
```

Result: 99

The fractional part is discarded; it is not rounded.

### Difference Between Widening and Narrowing
| Widening                          | Narrowing                         |
|                                   |                                   |
| Usually automatic                 | Explicit cast required            |
| Smaller to larger compatible type | Larger to smaller compatible type |
| Generally preserves value         | May lose information              |

### Important Interview Points

1. Java performs widening conversions automatically.
2. Narrowing conversions require explicit casting.
3. Casting double to int removes the fractional part.
4. Narrowing an int to byte can produce an unexpected negative value.
5. Casting does not necessarily mean rounding.
6. Not every primitive type can be directly converted to every other primitive type.


## 12. Type Promotion in Java

Type promotion is the automatic conversion of smaller numeric types into larger numeric types during expression evaluation.

### Rule 1: byte, short and char

In most arithmetic operations, byte, short and char are promoted to int.

Example:

```java
byte a = 10;
byte b = 20;

// byte result = a + b; // Compilation error
int result = a + b;
```

The expression `a + b` produces an int.

### Rule 2: Mixed Numeric Types

When different numeric types are used in an arithmetic expression, Java promotes operands to a common type.

| Expression    | Result Type   |
|               |               |
| byte + byte   |      int      |
| short + short |      int      |
| char + char   |      int      |
| byte + short  |      int      |
| int + long    |      long     |
| int + float   |      float    |
| long + double |      double   |

### Rule 3: Explicit Casting

A promoted result can be assigned to a smaller type only with explicit casting.

```java
byte a = 10;
byte b = 20;
byte result = (byte) (a + b);
```

### Important Interview Points

1. byte + byte produces int.
2. short + short produces int.
3. char + char produces int.
4. Arithmetic promotion can cause compilation errors during assignment.
5. Explicit casting can convert the result back to a smaller type, but may lose information.
6. Type promotion applies to numeric expressions, not every Java operator.


## 13. Wrapper Classes in Java

Wrapper classes represent primitive data types as objects.

### Primitive and Wrapper Mapping

| Primitive | Wrapper   |
|           |           |
| byte      | Byte      |
| short     | Short     |
| int       | Integer   |
| long      | Long      |
| float     | Float     |
| double    | Double    |
| char      | Character |
| boolean   | Boolean   |

### Why Wrapper Classes?

1. Java Collections and Generics require reference types.
2. Wrapper classes provide useful conversion and utility methods.
3. Wrapper objects can represent null.
4. They allow primitive values to be used where objects are required.

Example:

```java
ArrayList<Integer> numbers = new ArrayList<>();
numbers.add(10);
```

`ArrayList<int>` is invalid because generic type arguments cannot be primitive types.

### Autoboxing

Automatic conversion of a primitive value into its corresponding wrapper object.

```java
int number = 10;
Integer object = number;
```

### Unboxing

Automatic conversion of a wrapper object into its corresponding primitive value.

```java
Integer object = 20;
int number = object;
```

### Important Interview Points

1. Integer is the wrapper class of int.
2. Character is the wrapper class of char.
3. Autoboxing converts primitive to wrapper object.
4. Unboxing converts wrapper object to primitive.
5. Unboxing a null wrapper reference throws NullPointerException.
6. Wrapper classes are immutable.
7. Wrapper classes are useful in Collections and Generics.


## 14. var Keyword in Java (Local Variable Type Inference)

The `var` keyword was introduced in Java 10. It allows the compiler to infer the data type of a local variable from its initializer.

### Example

Without var:

```java
int age = 18;
String name = "Tanisha";
double salary = 45000.50;
```

With var:

```java
var age = 18;
var name = "Tanisha";
var salary = 45000.50;
```

The compiler infers the types as int, String, and double respectively.

### Important Rules

1. `var` can only be used for local variables.
2. A variable declared with `var` must be initialized.
3. The inferred type is fixed at compile time.
4. `var` cannot be used for instance or static fields.
5. `var` cannot be used as a method parameter or return type.
6. `var` cannot be initialized with null alone.
7. `var` is not dynamic typing.

### Example: Type Cannot Change

```java
var number = 10;

number = 20;       // Valid
number = "Hello";  // Compilation error
```

### Example: Invalid Declarations

```java
var age;            // Invalid: no initializer
var value = null;   // Invalid: type cannot be inferred
```

### Interview Points

- Introduced in Java 10.
- Also known as local variable type inference.
- Type inference happens at compile time.
- It does not make Java a dynamically typed language.

## 15. final Keyword with Variables

The `final` keyword is used to restrict reassignment of a variable.

Once a final variable is initialized, its value cannot be reassigned.

### Example

```java
public class Main {
    public static void main(String[] args) {

        final int age = 18;

        System.out.println(age);

        // age = 20; // Compilation error
    }
}
```

### Important Rules

1. A final variable can be initialized only once.
2. A final local variable must be initialized before it is used.
3. A final instance variable can be initialized at declaration or through a constructor.
4. A final static variable can be initialized at declaration or inside a static initialization block.
5. A final reference variable cannot refer to another object after initialization.
6. However, the object's internal state may still be modified if the object is mutable.

### Final Reference Example

```java
final StringBuilder name = new StringBuilder("Java");

name.append(" Programming"); // Valid

// name = new StringBuilder("Python"); // Compilation error
```

The reference cannot be reassigned, but the existing StringBuilder object can be modified.

### Interview Points

- `final` prevents reassignment.
- A final variable is not automatically a compile-time constant.
- A final reference does not necessarily make the referenced object immutable.

---

## 16. Constants in Java

A constant is a value that should not change during program execution.

In Java, constants are commonly declared using `static final`.

### Syntax

```java
static final dataType CONSTANT_NAME = value;
```

### Example

```java
public class Main {

    static final double PI = 3.14159;

    public static void main(String[] args) {

        System.out.println(PI);

    }
}
```

### Naming Convention

Constants are generally written in uppercase letters.

Examples:

```java
static final int MAX_SIZE = 100;
static final double TAX_RATE = 0.18;
static final String COMPANY_NAME = "Google";
```

### Why Use Constants?

1. Prevent accidental modification.
2. Improve code readability.
3. Avoid repeating fixed values.
4. Make maintenance easier.

### Important Difference

|           final           |       static final        |
|                           |                           |
| Prevents reassignment     | Prevents reassignment     |
| Can be instance or local  | Belongs to the class      |
| Not necessarily shared    | Shared across instances   |

### Interview Point

A `static final` variable is commonly used to represent a class-level constant.

---

## 17. Scope and Lifetime of Variables

Scope determines where a variable can be accessed.

Lifetime determines how long a variable exists during program execution.

Java variables commonly have the following scopes.

### 1. Local Variable

Declared inside a method, constructor, or block.

```java
public class Main {

    public static void main(String[] args) {

        int age = 18;

        System.out.println(age);
    }
}
```

- Accessible only within its declared scope.
- No default value.
- Exists while its execution context is active.

### 2. Instance Variable

Declared inside a class but outside methods, constructors, and blocks.

```java
class Student {

    int age = 18;

    void display() {
        System.out.println(age);
    }
}
```

- Each object has its own instance variable.
- Gets a default value if not explicitly initialized.
- Its lifetime is associated with the object's existence.

### 3. Static Variable

Declared using the `static` keyword inside a class.

```java
class Student {

    static String college = "Acropolis";

}
```

- Belongs to the class.
- Shared among all instances of that class.
- Gets a default value if not explicitly initialized.
- Exists while its class remains loaded.

### Comparison

|    Feature    |       Local               | Instance      |       Static              |
|               |                           |               |                           |
| Declared      | Inside method/block       | Inside class  | Inside class with static  |
| Belongs to    | Block/execution context   | Object        | Class                     |
| Default value | No                        | Yes           | Yes                       |
| Shared        | No                        | No            | Yes                       |

### Important Interview Point

Local variables must be initialized before use, whereas instance and static variables receive default values.

---

## 18. Memory Representation of Primitive Data Types

Primitive data types store simple values directly.

Java defines the sizes of its numeric primitive types.

| Data Type | Size          | Representation            |
|           |               |                           |
| byte      | 8 bits        | Signed integer            |
| short     | 16 bits       | Signed integer            |
| int       | 32 bits       | Signed integer            |
| long      | 64 bits       | Signed integer            |
| float     | 32 bits       | IEEE 754 floating point   |
| double    | 64 bits       | IEEE 754 floating point   |
| char      | 16 bits       | UTF-16 code unit          |
| boolean   | Not specified | true or false             |

### Integer Representation

Java uses two's complement representation for signed integer types.

For example:

```java
byte number = 10;
```

A byte uses 8 bits and can represent values from -128 to 127.

### Floating-Point Representation

`float` and `double` follow the IEEE 754 floating-point standard.

Example:

```java
float price = 10.5f;
double salary = 45000.75;
```

Important:
- `float` uses 32 bits.
- `double` uses 64 bits.
- Floating-point values may have precision limitations.

### Character Representation

Java's `char` uses 16-bit UTF-16 code units.

```java
char letter = 'A';
```

A single `char` can represent a UTF-16 code unit. Some Unicode characters require two `char` values (a surrogate pair).

### Boolean Representation

```java
boolean isActive = true;
```

A boolean can store only `true` or `false`.

The Java language does not specify a fixed memory size for boolean.

### Interview Points

- Java integer types use two's complement.
- `float` and `double` use IEEE 754.
- `char` is 16 bits.
- Boolean size is not specified by the Java language.
- Floating-point calculations can have precision errors.

---

## 19. Primitive vs Non-Primitive Data Types

Java data types are divided into two broad categories:

1. Primitive data types
2. Reference (non-primitive) data types

### Primitive Data Types

Primitive types represent simple values.

Examples:

```java
int age = 18;
double salary = 45000.50;
char grade = 'A';
boolean isActive = true;
```

Java has eight primitive data types:

- byte
- short
- int
- long
- float
- double
- char
- boolean

### Reference Data Types

Reference types refer to objects or arrays.

Examples:

```java
String name = "Tanisha";

int[] numbers = {10, 20, 30};

Student student = new Student();
```

Common reference types include:

- Classes
- Objects
- Strings
- Arrays
- Interfaces
- Enums
- Records

### Comparison

|               Primitive           |                Reference                  |
|                                   |                                           |
| Eight built-in types              | Many reference types                      |
| Stores primitive values           | Stores references to objects or arrays    |
| Cannot be null                    | Can be null                               | 
| Has no methods                    | Objects can provide methods               |
| Has no wrapper-object identity    | Refers to an object or array              |
| Example: int                      | Example: String                           |

### Example

```java
public class Main {

    public static void main(String[] args) {

        int number = 100;

        String name = "Java";

        System.out.println(number);
        System.out.println(name.length());
    }
}
```

### Important Interview Points

1. String is a reference type, not a primitive type.
2. Arrays are reference types, even when they contain primitive values.
3. Reference variables can contain null.
4. Primitive types have corresponding wrapper classes.
5. Java passes arguments by value, including when the value is an object reference.
6. A reference variable does not mean the object itself is stored directly in that variable.

---

## Data Types: Final Revision Checklist

- Primitive data types
- Non-primitive data types
- Integer types
- Floating-point types
- Character and boolean
- Default values
- Local vs instance variables
- Type casting
- Widening and narrowing
- Type promotion
- Wrapper classes
- Autoboxing and unboxing
- `var` keyword
- `final` keyword
- Constants
- Scope and lifetime
- Primitive memory representation
- Primitive vs reference types
-