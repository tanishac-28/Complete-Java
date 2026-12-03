# Java Input/Output & Math – Complete Theory

## 1. Introduction to Input/Output in Java

Input/Output (I/O) refers to the process of receiving data from a source and displaying or sending processed information to a destination.

Java provides built-in classes and streams to perform input and output operations.

### Types of Input/Output Operations

1. **Input:** Receiving data from the user or another source.
2. **Output:** Displaying or sending data to the console or another destination.

### Standard Input and Output Streams

Java provides three standard streams through the `System` class.

| Stream | Type | Purpose |
|---|---|---|
| `System.in` | InputStream | Receives input |
| `System.out` | PrintStream | Displays normal output |
| `System.err` | PrintStream | Displays error messages |

### Example

```java
public class Main {
    public static void main(String[] args) {

        System.out.println("Hello Java");
        System.err.println("This is an error message");
    }
}
```

**Output:**

```text
Hello Java
This is an error message
```

**Important Points**

- `System.in` is generally connected to keyboard input.
- `System.out` is used for normal output.
- `System.err` is used for error output.
- These streams can also be redirected to other sources or destinations.

---

## 2. Output in Java

Java provides different methods to display information on the console.

### 2.1 print() Method

The `print()` method displays output without moving the cursor to the next line.

**Syntax:**

```java
System.out.print(value);
```

**Example:**

```java
System.out.print("Hello ");
System.out.print("Java");
```

**Output:**

```text
Hello Java
```

### 2.2 println() Method

The `println()` method displays output and then moves the cursor to the next line.

**Syntax:**

```java
System.out.println(value);
```

**Example:**

```java
System.out.println("Hello");
System.out.println("Java");
```

**Output:**

```text
Hello
Java
```

### 2.3 printf() Method

The `printf()` method is used to display formatted output using format specifiers.

**Syntax:**

```java
System.out.printf("format string", values);
```

**Example:**

```java
String name = "Tanisha";
int age = 18;
double percentage = 85.5678;

System.out.printf("Name: %s%n", name);
System.out.printf("Age: %d%n", age);
System.out.printf("Percentage: %.2f%n", percentage);
```

**Output:**

```text
Name: Tanisha
Age: 18
Percentage: 85.57
```

### Common Format Specifiers

| Specifier | Description | Example |
|---|---|---|
| `%d` | Integer | `%d` |
| `%f` | Floating-point number | `%f` |
| `%.2f` | Two decimal places | `%.2f` |
| `%s` | String | `%s` |
| `%c` | Character | `%c` |
| `%b` | Boolean | `%b` |
| `%x` | Hexadecimal integer | `%x` |
| `%n` | Platform-independent line separator | `%n` |
| `%%` | Literal percentage symbol | `%%` |

### Important Points

- `%d` is used for integer values.
- `%f` is used for floating-point values.
- `%.2f` displays exactly two digits after the decimal point.
- `%s` is used for strings.
- `%c` is used for characters.
- `%b` displays the boolean representation.
- `%n` inserts a platform-independent line separator.
- `%%` prints a literal percentage symbol.
- An incompatible conversion can cause `IllegalFormatConversionException`.

---

## 3. Difference Between print(), println(), and printf()

| Feature | print() | println() | printf() |
|---|---|---|---|
| Purpose | Displays output | Displays output with a new line | Displays formatted output |
| New line | No | Yes | Only when specified |
| Formatting | No format specifiers | No format specifiers | Supports format specifiers |
| Example | `print("Java")` | `println("Java")` | `printf("%s", "Java")` |

---

## 4. Input Using Scanner Class

The `Scanner` class is used to read input from different sources, including the keyboard.

It belongs to the `java.util` package.

### Importing Scanner

```java
import java.util.Scanner;
```

### Creating a Scanner Object

```java
Scanner sc = new Scanner(System.in);
```

- `Scanner` is the class name.
- `sc` is the reference variable.
- `new Scanner(System.in)` creates a Scanner object connected to standard input.

### Common Scanner Methods

| Method | Description |
|---|---|
| `next()` | Reads the next token |
| `nextLine()` | Reads the remaining current line |
| `nextInt()` | Reads an integer |
| `nextLong()` | Reads a long integer |
| `nextFloat()` | Reads a float |
| `nextDouble()` | Reads a double |
| `nextBoolean()` | Reads a boolean |
| `nextShort()` | Reads a short |
| `nextByte()` | Reads a byte |
| `hasNext()` | Checks whether another token exists |
| `hasNextInt()` | Checks whether the next token is an integer |

### 4.1 Taking Integer Input

**Example:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.println("Age: " + age);
    }
}
```

**Input:**

```text
18
```

**Output:**

```text
Enter your age: 18
Age: 18
```

### 4.2 Taking String Input Using next()

The `next()` method reads only the next token and stops at whitespace.

**Example:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.next();

        System.out.println("Name: " + name);
    }
}
```

**Input:**

```text
Tanisha Choyal
```

**Output:**

```text
Enter your name: Tanisha
Name: Tanisha
```

### 4.3 Taking Complete Line Input Using nextLine()

The `nextLine()` method reads the remaining part of the current line, including spaces, and returns it as a String.

**Example:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your full name: ");
        String name = sc.nextLine();

        System.out.println("Name: " + name);
    }
}
```

**Input:**

```text
Tanisha Choyal
```

**Output:**

```text
Enter your full name: Tanisha Choyal
Name: Tanisha Choyal
```

### 4.4 Taking Multiple Inputs

**Example:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.print("Enter your percentage: ");
        double percentage = sc.nextDouble();

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Percentage: " + percentage);
    }
}
```

**Input:**

```text
Tanisha Choyal
18
85.5
```

**Output:**

```text
Enter your name: Enter your age: Enter your percentage: Name: Tanisha Choyal
Age: 18
Percentage: 85.5
```

---

## 5. Difference Between next() and nextLine()

Both methods are used to read String input, but they behave differently.

| Feature | next() | nextLine() |
|---|---|---|
| Reads | Next token | Remaining current line |
| Spaces | Stops at whitespace | Includes spaces |
| New line | Does not consume the entire line | Consumes the line separator |
| Return type | String | String |

### Example

```java
Scanner sc = new Scanner(System.in);

String first = sc.next();
String second = sc.nextLine();

System.out.println(first);
System.out.println(second);
```

**Input:**

```text
Hello Java Programming
```

**Output:**

```text
Hello
 Java Programming
```

**Explanation**

- `next()` reads `Hello`.
- `nextLine()` reads the remaining part of the same line.
- The remaining String begins with a space.

---

## 6. Common nextInt() and nextLine() Problem

One common issue occurs when `nextLine()` is used immediately after methods such as `nextInt()`.

### Why Does This Problem Occur?

- `nextInt()` reads the integer token.
- It does not consume the remaining line separator.
- The next `nextLine()` consumes the remaining part of that current line.
- Therefore, it may return an empty String.

### Example of the Problem

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.println("Age: " + age);
        System.out.println("Name: " + name);
    }
}
```

**Input:**

```text
18
Tanisha
```

**Output:**

```text
Enter age: Enter name: Age: 18
Name:
```

### Solution

Use an additional `nextLine()` after reading the integer to consume the remaining part of the current line.

**Correct Example:**

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.println("Age: " + age);
        System.out.println("Name: " + name);
    }
}
```

**Input:**

```text
18
Tanisha Choyal
```

**Output:**

```text
Enter age: Enter name: Age: 18
Name: Tanisha Choyal
```

---

## 7. InputMismatchException

`InputMismatchException` occurs when Scanner receives input that does not match the expected data type.

It belongs to the `java.util` package.

### Example

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = sc.nextInt();

        System.out.println(number);
    }
}
```

**Input:**

```text
Hello
```

**Output:**

```text
Exception in thread "main" java.util.InputMismatchException
```

### Handling InputMismatchException

We can handle this exception using a try-catch block.

**Example:**

```java
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");
            int number = sc.nextInt();

            System.out.println("Number: " + number);

        } catch (InputMismatchException e) {
            System.out.println("Please enter a valid integer.");
        }
    }
}
```

**Input:**

```text
Hello
```

**Output:**

```text
Enter an integer: Please enter a valid integer.
```

---

## 8. Input Using BufferedReader

`BufferedReader` is a character-based input class available in the `java.io` package.

It reads text efficiently by using an internal buffer.

### Importing BufferedReader

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
```

### Creating a BufferedReader Object

```java
BufferedReader br = new BufferedReader(
    new InputStreamReader(System.in)
);
```

### Important Methods

| Method | Description |
|---|---|
| `read()` | Reads one character and returns its integer value |
| `readLine()` | Reads a complete line as a String |
| `close()` | Closes the reader |

### 8.1 Taking String Input

**Example:**

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        System.out.print("Enter your name: ");
        String name = br.readLine();

        System.out.println("Name: " + name);
    }
}
```

**Input:**

```text
Tanisha Choyal
```

**Output:**

```text
Enter your name: Tanisha Choyal
Name: Tanisha Choyal
```

### 8.2 Taking Integer Input

BufferedReader reads input as a String. We need to convert it into an integer.

We use `Integer.parseInt()` for this conversion.

**Example:**

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        System.out.print("Enter a number: ");
        int number = Integer.parseInt(br.readLine());

        System.out.println("Number: " + number);
    }
}
```

**Input:**

```text
100
```

**Output:**

```text
Enter a number: Number: 100
```

### 8.3 Taking Double Input

**Example:**

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        System.out.print("Enter percentage: ");
        double percentage = Double.parseDouble(br.readLine());

        System.out.println("Percentage: " + percentage);
    }
}
```

**Input:**

```text
85.5
```

**Output:**

```text
Enter percentage: Percentage: 85.5
```

---

## 9. Difference Between Scanner and BufferedReader

Both classes are used for taking input, but their working mechanisms are different.

| Feature | Scanner | BufferedReader |
|---|---|---|
| Package | `java.util` | `java.io` |
| Input type | Token-based and parsed input | Character-based input |
| Reading String | `next()` and `nextLine()` | `readLine()` |
| Reading integer | `nextInt()` | `Integer.parseInt()` |
| Reading double | `nextDouble()` | `Double.parseDouble()` |
| Performance | Often slower for large input | Often faster for large input |
| Parsing | Built-in parsing methods | Manual conversion |
| Exception | `InputMismatchException` for invalid token | `IOException` and parsing exceptions |
| Ease of use | Easier for beginners | Requires additional conversion |

### When Should We Use Scanner?

- When taking normal user input.
- When reading different data types directly.
- When writing small programs.
- When convenience and readability are important.

### When Should We Use BufferedReader?

- When reading large amounts of text.
- When performance matters.
- When solving input-heavy programming problems.
- When reading complete lines efficiently.

---

## 10. Character Encoding and InputStreamReader

`InputStreamReader` converts bytes into characters using a character encoding.

It acts as a bridge between byte streams and character streams.

### Example

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in, StandardCharsets.UTF_8)
        );

        String text = br.readLine();

        System.out.println(text);
    }
}
```

### Important Points

- InputStreamReader belongs to `java.io`.
- It converts bytes into characters.
- Character encoding determines how bytes are interpreted.
- UTF-8 is a widely used character encoding.
- Explicitly specifying a charset helps avoid platform-dependent behavior.

---

## 11. Byte Streams and Character Streams

Java provides two major categories of streams.

### 11.1 Byte Streams

Byte streams process data in bytes.

Main classes:

- `InputStream`
- `OutputStream`

They are commonly used for binary data such as images, audio, and files.

### 11.2 Character Streams

Character streams process text as characters.

Main classes:

- `Reader`
- `Writer`

They are commonly used for reading and writing text.

### Difference Between Byte Streams and Character Streams

| Feature | Byte Streams | Character Streams |
|---|---|---|
| Data unit | Byte | Character |
| Main classes | InputStream, OutputStream | Reader, Writer |
| Common use | Binary data | Text data |
| Encoding | No character decoding by themselves | Designed for character data and encoding |

---

## 12. Exception Handling in Input/Output

Some input/output operations can fail because of invalid data, unavailable resources, or other I/O problems.

Java provides exceptions to handle such situations.

### Common I/O Exceptions

| Exception | Description |
|---|---|
| `IOException` | General input/output failure |
| `FileNotFoundException` | Requested file cannot be found |
| `InputMismatchException` | Scanner receives an incompatible token |
| `NumberFormatException` | String cannot be converted into a number |

### Example: Handling IOException

```java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        try {
            BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
            );

            String name = br.readLine();

            System.out.println(name);

        } catch (IOException e) {
            System.out.println("Input error occurred.");
        }
    }
}
```

### Important Points

- `IOException` is a checked exception.
- `NumberFormatException` is an unchecked exception.
- `InputMismatchException` is an unchecked exception.
- Input/output operations should handle possible failures appropriately.

---

## 13. Resource Management and Closing Streams

Input/output resources should be closed when they are no longer required.

Closing a resource releases the resources associated with it.

### Using close()

```java
Scanner sc = new Scanner(System.in);

// Read input

sc.close();
```

**Important Points**

- Closing a Scanner also closes its underlying input source.
- Closing a Scanner connected to `System.in` closes `System.in`.
- Avoid closing `System.in` if the program needs to read more input later.

### Try-with-resources

Java provides try-with-resources to close supported resources automatically.

**Example:**

```java
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        try (BufferedReader br = new BufferedReader(
                new FileReader("data.txt"))) {

            String line = br.readLine();

            System.out.println(line);

        } catch (IOException e) {
            System.out.println("File reading error.");
        }
    }
}
```

### Important Points

- Try-with-resources was introduced in Java 7.
- It automatically closes resources.
- Resources must implement `AutoCloseable`.
- It is especially useful for files and other closeable resources.

---

## 14. Introduction to the Math Class

The `Math` class provides built-in mathematical operations and constants.

It belongs to the `java.lang` package.

### Features of Math Class

- Provides mathematical methods.
- Provides mathematical constants.
- Most methods return numeric values.
- Its methods are static.
- It does not require object creation.
- No explicit import is required because `java.lang` is automatically available.

### Example

```java
public class Main {
    public static void main(String[] args) {

        System.out.println(Math.sqrt(25));
        System.out.println(Math.pow(2, 3));
        System.out.println(Math.abs(-10));
    }
}
```

**Output:**

```text
5.0
8.0
10
```

---

## 15. Mathematical Constants

The Math class provides two commonly used mathematical constants.

### 15.1 Math.PI

`Math.PI` represents the mathematical constant π (pi).

Its approximate value is 3.141592653589793.

**Example:**

```java
System.out.println(Math.PI);
```

**Output:**

```text
3.141592653589793
```

### 15.2 Math.E

`Math.E` represents Euler's number.

Its approximate value is 2.718281828459045.

**Example:**

```java
System.out.println(Math.E);
```

**Output:**

```text
2.718281828459045
```

### Important Points

- Both constants are `public static final double`.
- They cannot be reassigned.
- They can be accessed directly using the class name.

---

## 16. Absolute Value, Maximum, and Minimum

The Math class provides methods to perform common mathematical operations.

### 16.1 Math.abs()

Returns the absolute value of a number.

The absolute value represents the non-negative magnitude of a number.

**Example:**

```java
System.out.println(Math.abs(-10));
System.out.println(Math.abs(25));
```

**Output:**

```text
10
25
```

### 16.2 Math.max()

Returns the greater of two values.

**Example:**

```java
System.out.println(Math.max(10, 20));
```

**Output:**

```text
20
```

### 16.3 Math.min()

Returns the smaller of two values.

**Example:**

```java
System.out.println(Math.min(10, 20));
```

**Output:**

```text
10
```

---

## 17. Square Root, Cube Root, and Power

### 17.1 Math.sqrt()

Returns the square root of a number.

**Example:**

```java
System.out.println(Math.sqrt(64));
```

**Output:**

```text
8.0
```

### 17.2 Math.cbrt()

Returns the cube root of a number.

**Example:**

```java
System.out.println(Math.cbrt(27));
```

**Output:**

```text
3.0
```

### 17.3 Math.pow()

Returns the value of the first argument raised to the power of the second argument.

**Syntax:**

```java
Math.pow(base, exponent);
```

**Example:**

```java
System.out.println(Math.pow(2, 3));
System.out.println(Math.pow(5, 2));
```

**Output:**

```text
8.0
25.0
```

### Important Points

- `Math.sqrt()` returns a double.
- `Math.cbrt()` returns a double.
- `Math.pow()` returns a double.
- `Math.sqrt()` of a negative number returns `NaN`.
- `Math.cbrt()` can handle negative values.

---

## 18. Rounding Methods

Java provides different methods for rounding and adjusting decimal values.

### 18.1 Math.round()

Rounds a number to the nearest integer value.

**Example:**

```java
System.out.println(Math.round(10.4));
System.out.println(Math.round(10.5));
System.out.println(Math.round(10.8));
```

**Output:**

```text
10
11
11
```

### Important Return Types

| Method | Return Type |
|---|---|
| `Math.round(float)` | int |
| `Math.round(double)` | long |

### Negative Number Example

```java
System.out.println(Math.round(-10.5));
```

**Output:**

```text
-10
```

Java's rounding behavior is equivalent to applying `floor(value + 0.5)`.

### 18.2 Math.floor()

Returns the greatest integer-valued double that is less than or equal to the given number.

**Example:**

```java
System.out.println(Math.floor(10.9));
System.out.println(Math.floor(-10.2));
```

**Output:**

```text
10.0
-11.0
```

### 18.3 Math.ceil()

Returns the smallest integer-valued double that is greater than or equal to the given number.

**Example:**

```java
System.out.println(Math.ceil(10.1));
System.out.println(Math.ceil(-10.2));
```

**Output:**

```text
11.0
-10.0
```

### 18.4 Math.rint()

Returns the closest integer-valued double.

When the value is exactly halfway between two integers, it chooses the even integer.

**Example:**

```java
System.out.println(Math.rint(10.5));
System.out.println(Math.rint(11.5));
```

**Output:**

```text
10.0
12.0
```

### Difference Between Rounding Methods

| Method | Behavior |
|---|---|
| `round()` | Rounds using floor(value + 0.5) |
| `floor()` | Moves toward negative infinity |
| `ceil()` | Moves toward positive infinity |
| `rint()` | Rounds to nearest integer-valued double, ties to even |

---

## 19. Trigonometric Methods

The Math class provides trigonometric methods.

Common methods include:

- `Math.sin()`
- `Math.cos()`
- `Math.tan()`

**Important:** These methods take angles in radians, not degrees.

### 19.1 Math.sin()

Returns the sine of an angle.

**Example:**

```java
System.out.println(Math.sin(0));
```

**Output:**

```text
0.0
```

### 19.2 Math.cos()

Returns the cosine of an angle.

**Example:**

```java
System.out.println(Math.cos(0));
```

**Output:**

```text
1.0
```

### 19.3 Math.tan()

Returns the tangent of an angle.

**Example:**

```java
System.out.println(Math.tan(0));
```

**Output:**

```text
0.0
```

### 19.4 Converting Degrees and Radians

Java provides two conversion methods.

**Math.toRadians()**

Converts degrees into radians.

**Math.toDegrees()**

Converts radians into degrees.

**Example:**

```java
System.out.println(Math.toRadians(180));
System.out.println(Math.toDegrees(Math.PI));
```

**Output:**

```text
3.141592653589793
180.0
```

---

## 20. Logarithmic Methods

The Math class provides logarithmic operations.

### 20.1 Math.log()

Returns the natural logarithm of a number, using base e.

**Example:**

```java
System.out.println(Math.log(Math.E));
```

**Output:**

```text
1.0
```

### 20.2 Math.log10()

Returns the logarithm of a number using base 10.

**Example:**

```java
System.out.println(Math.log10(100));
```

**Output:**

```text
2.0
```

### Important Points

- `Math.log(x)` calculates logarithm with base e.
- `Math.log10(x)` calculates logarithm with base 10.
- `Math.log(0)` returns negative infinity.
- `Math.log()` of a negative number returns `NaN`.

---

## 21. Random Numbers in Java

Java provides multiple ways to generate random numbers.

### 21.1 Math.random()

`Math.random()` returns a pseudorandom double value in the range:

```text
0.0 <= value < 1.0
```

**Example:**

```java
double number = Math.random();

System.out.println(number);
```

**Possible Output:**

```text
0.735821
```

The output changes between executions.

### Generating Random Integers from 1 to 100

**Example:**

```java
int number = (int) (Math.random() * 100) + 1;

System.out.println(number);
```

**Possible Output:**

```text
47
```

### 21.2 Random Class

The `Random` class belongs to the `java.util` package.

It provides methods for generating pseudorandom values.

**Example:**

```java
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        Random random = new Random();

        int number = random.nextInt(100);

        System.out.println(number);
    }
}
```

**Possible Output:**

```text
73
```

`nextInt(100)` generates an integer from 0 to 99.

### Generating Random Integers from 1 to 100

```java
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        Random random = new Random();

        int number = random.nextInt(100) + 1;

        System.out.println(number);
    }
}
```

**Possible Output:**

```text
42
```

### 21.3 SecureRandom

`SecureRandom` belongs to the `java.security` package.

It is designed for cryptographically strong random values.

**Example:**

```java
import java.security.SecureRandom;

public class Main {
    public static void main(String[] args) {

        SecureRandom random = new SecureRandom();

        int number = random.nextInt(100);

        System.out.println(number);
    }
}
```

**Possible Output:**

```text
68
```

### Difference Between Math.random(), Random, and SecureRandom

| Feature | Math.random() | Random | SecureRandom |
|---|---|---|---|
| Package | `java.lang` | `java.util` | `java.security` |
| Output | double | Multiple data types | Multiple data types |
| Purpose | Basic random values | General pseudorandom values | Cryptographically strong random values |
| Security | Not suitable for security | Not suitable for security | Designed for security-sensitive use |

---

## 22. Integer Division and Floating-Point Division

Java performs division differently depending on the data types of the operands.

### Integer Division

When both operands are integers, the result is an integer.

The fractional part is discarded, and the result is truncated toward zero.

**Example:**

```java
int result = 10 / 3;

System.out.println(result);
```

**Output:**

```text
3
```

### Floating-Point Division

When at least one operand is a floating-point value, the division produces a floating-point result.

**Example:**

```java
double result = 10.0 / 3;

System.out.println(result);
```

**Output:**

```text
3.3333333333333335
```

### Important Points

- `10 / 3` produces `3`.
- `10.0 / 3` produces a double result.
- Integer division truncates toward zero.
- The remainder operator `%` returns the remainder.

---

## 23. Floating-Point Precision

Java uses floating-point representations for `float` and `double`.

Some decimal values cannot be represented exactly in binary floating-point format.

### Example

```java
double result = 0.1 + 0.2;

System.out.println(result);
```

**Possible Output:**

```text
0.30000000000000004
```

### Why Does This Happen?

- Computers represent floating-point values using binary fractions.
- Some decimal fractions have no exact finite binary representation.
- Small precision differences can appear during calculations.

### Important Points

- `float` uses 32-bit floating-point representation.
- `double` uses 64-bit floating-point representation.
- `double` generally provides more precision than `float`.
- Do not compare floating-point results using exact equality when rounding errors are possible.
- Use an appropriate tolerance when comparing approximate values.

### Example: Comparing Floating-Point Values

```java
double a = 0.1 + 0.2;
double b = 0.3;

double tolerance = 0.000001;

if (Math.abs(a - b) < tolerance) {
    System.out.println("Approximately equal");
}
```

**Output:**

```text
Approximately equal
```

---

## 24. BigDecimal for Precise Decimal Calculations

`BigDecimal` belongs to the `java.math` package.

It is used when decimal precision is important, such as financial calculations.

### Example

```java
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        BigDecimal a = new BigDecimal("0.1");
        BigDecimal b = new BigDecimal("0.2");

        BigDecimal result = a.add(b);

        System.out.println(result);
    }
}
```

**Output:**

```text
0.3
```

### Important Points

- BigDecimal supports arbitrary-precision decimal arithmetic.
- It is useful for financial calculations.
- Prefer constructing BigDecimal from a String or using `BigDecimal.valueOf()`.
- Avoid `new BigDecimal(double)` when exact decimal representation is required.
- BigDecimal is immutable.

---

## 25. Important Edge Cases in the Math Class

Some mathematical operations produce special results.

### 25.1 Square Root of a Negative Number

```java
System.out.println(Math.sqrt(-4));
```

**Output:**

```text
NaN
```

### 25.2 Logarithm of Zero

```java
System.out.println(Math.log(0));
```

**Output:**

```text
-Infinity
```

### 25.3 Absolute Value of Integer.MIN_VALUE

```java
System.out.println(Math.abs(Integer.MIN_VALUE));
```

**Output:**

```text
-2147483648
```

**Explanation:**

- The minimum integer value is `-2147483648`.
- Its positive counterpart cannot be represented by the `int` data type.
- Therefore, the result overflows and remains negative.

### 25.4 Trigonometric Precision

```java
System.out.println(Math.cos(Math.PI / 2));
```

**Possible Output:**

```text
6.123233995736766E-17
```

Mathematically, the expected value is zero. However, floating-point precision can produce a very small nonzero result.

---

## 26. Important Math Class Methods Summary

| Method | Purpose | Return Type |
|---|---|---|
| `Math.abs(x)` | Absolute value | Depends on argument type |
| `Math.max(a, b)` | Maximum value | Depends on argument type |
| `Math.min(a, b)` | Minimum value | Depends on argument type |
| `Math.sqrt(x)` | Square root | double |
| `Math.cbrt(x)` | Cube root | double |
| `Math.pow(a, b)` | Power | double |
| `Math.round(x)` | Rounding | int or long |
| `Math.floor(x)` | Floor value | double |
| `Math.ceil(x)` | Ceiling value | double |
| `Math.rint(x)` | Nearest integer-valued double | double |
| `Math.random()` | Random value from 0.0 inclusive to 1.0 exclusive | double |
| `Math.sin(x)` | Sine | double |
| `Math.cos(x)` | Cosine | double |
| `Math.tan(x)` | Tangent | double |
| `Math.toRadians(x)` | Degrees to radians | double |
| `Math.toDegrees(x)` | Radians to degrees | double |
| `Math.log(x)` | Natural logarithm | double |
| `Math.log10(x)` | Base-10 logarithm | double |

---

## 27. Best Practices for Input/Output and Math

1. Use Scanner for simple input operations.
2. Use BufferedReader when efficient line-based input is required.
3. Use `nextLine()` when the input contains spaces.
4. Be careful when mixing `nextInt()` and `nextLine()`.
5. Handle invalid input appropriately.
6. Use `printf()` when formatted output is required.
7. Use `%n` for platform-independent line separation in formatted output.
8. Specify a character encoding when reading text through InputStreamReader.
9. Close resources when they are no longer needed.
10. Avoid closing `System.in` if it is needed later.
11. Use Math methods instead of manually implementing common mathematical operations.
12. Remember that trigonometric methods use radians.
13. Be aware of integer overflow and floating-point precision.
14. Use BigDecimal when exact decimal arithmetic is required.
15. Use SecureRandom instead of Math.random() or Random for security-sensitive random values.

---

## 28. Summary

Java Input/Output and Math provide essential functionality for reading data, displaying results, and performing mathematical operations.

### Input
- Scanner
- BufferedReader
- InputStreamReader
- InputStream

### Output
- System.out
- System.err
- print()
- println()
- printf()

### Input/Output Concepts
- Byte streams
- Character streams
- Character encoding
- Exception handling
- Resource management

### Math Concepts
- Mathematical constants
- Absolute value
- Maximum and minimum
- Square root and cube root
- Power
- Rounding
- Trigonometry
- Logarithms
- Random number generation
- Floating-point precision
- BigDecimal

Understanding Input/Output and Math is important for writing interactive Java programs and solving programming problems efficiently.

---

# End of Java Input/Output & Math Theory