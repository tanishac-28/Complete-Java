-Strings in Java

1. Introduction to Strings

A String is a sequence of characters used to represent text in Java.

Java provides the "String" class in the "java.lang" package.

String name = "Tanisha";

Important points:

- String is a class, not a primitive data type.
- String objects are immutable.
- String is a reference type.
- String belongs to "java.lang", so no import is required.
- Strings can contain letters, numbers, symbols, and spaces.

2. String Declaration and Initialization

There are multiple ways to create a String.

2.1 String Literal

String name = "Java";

- Uses the String Pool mechanism.
- Java can reuse an existing pooled String with the same contents.

2.2 Using the "new" Keyword

String name = new String("Java");

- Explicitly creates a new String object.
- Creates a separate object even if the same text exists in the pool.

2.3 Empty String

String name = "";

- A valid String with zero characters.
- Its length is "0".

2.4 Null String Reference

String name = null;

- The reference points to no object.
- Calling "name.length()" throws "NullPointerException".

3. String Immutability

Immutability means an object's state cannot be changed after its creation.

In Java, String objects are immutable.

Example:

String name = "Java";

name.concat(" Programming");

System.out.println(name);

Output:

Java

Why?

"concat()" creates a new String. It does not modify the original String.

To store the result:

name = name.concat(" Programming");

System.out.println(name);

Output:

Java Programming

Why Are Strings Immutable?

1. Security: Strings are commonly used for file paths, URLs, and credentials.
2. String Pool: Safe sharing of String objects.
3. Thread safety: Immutable objects can be shared without synchronization for their state.
4. Hashing: Their hash code can be cached because their contents do not change.

Important: The variable reference can be reassigned, but the original String object cannot be modified.

4. String Pool

The String Pool is a special storage area managed by the JVM for canonical String instances.

It allows identical String literals to share the same pooled object.

Example:

String a = "Java";
String b = "Java";

System.out.println(a == b);

Output:

true

Both references point to the same pooled String object.

Now consider:

String a = new String("Java");
String b = new String("Java");

System.out.println(a == b);

Output:

false

Each "new String()" expression creates a separate String object.

The "intern()" Method

Returns the canonical pooled representation of a String.

String a = new String("Java");
String b = a.intern();

System.out.println(b == "Java");

Output:

true

Interview point: The String Pool helps reduce duplicate String objects and can save memory.

5. String Comparison ("==" vs "equals()")

This is one of the most frequently asked Java interview questions.

"==" Operator

- Compares object references.
- Checks whether two references point to the same object.

"equals()" Method

- Compares String contents.
- Checks whether the character sequences are equal.

Example:

String a = new String("Java");
String b = new String("Java");

System.out.println(a == b);
System.out.println(a.equals(b));

Output:

false
true

"=="| "equals()"
Compares references| Compares contents for String
Checks object identity| Checks logical equality
Operator| Method

Important: Always use "equals()" when comparing String contents.

Case-Insensitive Comparison

String a = "JAVA";
String b = "java";

System.out.println(a.equalsIgnoreCase(b));

Output:

true

6. Important String Methods

Java provides many built-in methods to manipulate and inspect Strings.

Assume:

String text = "Hello Java";

Method| Purpose| Example Result
"length()"| Returns character count| "10"
"charAt(0)"| Returns character at index| "H"
"substring(0, 5)"| Extracts a portion| "Hello"
"toUpperCase()"| Converts to uppercase| "HELLO JAVA"
"toLowerCase()"| Converts to lowercase| "hello java"
"trim()"| Removes leading/trailing characters with code points ≤ U+0020| Depends on input
"strip()"| Removes leading/trailing Unicode whitespace| Depends on input
"contains("Java")"| Checks whether text exists| "true"
"startsWith("Hello")"| Checks prefix| "true"
"endsWith("Java")"| Checks suffix| "true"
"indexOf("Java")"| Returns first matching index| "6"
"lastIndexOf("a")"| Returns last matching index| "9"
"replace("Java", "World")"| Replaces matching text| "Hello World"
"isEmpty()"| Checks length equals zero| "false"
"isBlank()"| Checks empty or whitespace-only| "false"
"equals("Hello Java")"| Compares contents| "true"

Important points:

- String indexing starts at "0".
- "substring(start, end)" includes "start" but excludes "end".
- "charAt()" throws "StringIndexOutOfBoundsException" for an invalid index.
- "isBlank()" and "strip()" were introduced in Java 11.
- String methods generally return a new String when they produce modified text.

7. String Concatenation

Concatenation means joining two or more Strings.

7.1 Using the "+" Operator

String first = "Hello";
String second = "Java";

String result = first + " " + second;

Output:

Hello Java

7.2 Using "concat()"

String first = "Hello";
String result = first.concat(" Java");

Output:

Hello Java

7.3 Using "String.join()"

String result = String.join("-", "Java", "Python", "SQL");

Output:

Java-Python-SQL

Important:

- Concatenation with "+" creates a resulting String.
- Since String is immutable, the original Strings remain unchanged.
- Repeated concatenation inside a loop can create unnecessary temporary objects.

8. StringBuilder

"StringBuilder" is a mutable sequence of characters.

Unlike String, its contents can be modified without creating a new object for every operation.

Example:

StringBuilder sb = new StringBuilder("Java");

sb.append(" Programming");

System.out.println(sb);

Output:

Java Programming

Important StringBuilder Methods

Method| Purpose
"append()"| Adds text at the end
"insert()"| Inserts text at an index
"replace()"| Replaces a range
"delete()"| Deletes a range
"reverse()"| Reverses contents
"length()"| Returns character count
"capacity()"| Returns allocated capacity
"charAt()"| Reads a character
"setCharAt()"| Updates a character
"toString()"| Converts to String

Example:

StringBuilder sb = new StringBuilder("Java");

sb.append(" Code");
sb.insert(0, "Learn ");
sb.reverse();

System.out.println(sb);

Output:

edoC avaJ nraeL

Important:

- Mutable.
- Not synchronized.
- Generally preferred for single-threaded String modification.
- Introduced in Java 5.

9. StringBuffer

"StringBuffer" is also a mutable sequence of characters.

Its methods are synchronized, making its individual method operations thread-safe.

Example:

StringBuffer sb = new StringBuffer("Java");

sb.append(" Programming");

System.out.println(sb);

Output:

Java Programming

Important:

- Mutable.
- Synchronized methods.
- Thread-safe for individual method operations.
- Often slower than StringBuilder due to synchronization overhead.
- Introduced in Java 1.0.

Important distinction: Synchronization of individual methods does not automatically make a multi-step operation atomic.

10. String vs StringBuilder vs StringBuffer

Feature| String| StringBuilder| StringBuffer
Mutability| Immutable| Mutable| Mutable
Thread safety| Safe to share immutable state| Not synchronized| Synchronized methods
Performance for repeated modifications| Usually poor| Generally faster| Synchronization overhead
Memory behavior| New String when modified| Modifies same builder| Modifies same buffer
Best use| Fixed text| Frequent modifications, usually single-threaded| Shared mutable text requiring synchronized methods

Which One Should You Use?

- Fixed text: String.
- Frequent modifications in one thread: StringBuilder.
- Shared mutable text where synchronized methods are needed: StringBuffer, with care about compound operations.

11. Common String Operations

These are common operations used in development and interviews.

11.1 Reverse a String

StringBuilder sb = new StringBuilder("Java");
String reversed = sb.reverse().toString();

Result: "avaJ"

11.2 Count Characters

String text = "Java";
System.out.println(text.length());

Result: "4"

11.3 Convert to Character Array

String text = "Java";
char[] characters = text.toCharArray();

11.4 Split a String

String text = "Java,Python,SQL";
String[] languages = text.split(",");

Resulting elements: "Java", "Python", "SQL"

11.5 Remove Spaces at Both Ends

String text = "  Java  ";
System.out.println(text.strip());

Result: "Java"

11.6 Check Whether a String Contains a Value

String text = "Java Backend";
System.out.println(text.contains("Backend"));

Result: "true"

Note: Java String indexing and "length()" operate on UTF-16 code units, not necessarily user-perceived characters. Some Unicode characters use two code units.

12. String Performance and Complexity

Let "n" represent the number of UTF-16 code units in a String.

Operation| Typical Time Complexity
"length()"| O(1)
"charAt()"| O(1)
"equals()"| O(n) worst case
"contains()"| Depends on search algorithm and input
"substring()"| O(n) in modern Java
"toUpperCase()"| O(n)
"concat()"| O(n + m) for result length
"StringBuilder.append()"| Amortized O(1) per appended unit
"StringBuilder.reverse()"| O(n)

Important:

- Repeated String concatenation in a loop can lead to O(n²) total copying in common implementations.
- StringBuilder reduces repeated intermediate String creation.
- StringBuilder capacity grows when required.
- Complexity can depend on input size, implementation, and character encoding details.

Important Java String Interview Points

1. String is immutable.
2. String is a reference type.
3. String literals use the String Pool.
4. "==" compares references.
5. "equals()" compares String contents.
6. "intern()" returns a canonical pooled String.
7. StringBuilder is mutable and not synchronized.
8. StringBuffer is mutable and has synchronized methods.
9. "substring()" uses an exclusive end index.
10. "String" belongs to "java.lang".
11. "length()" returns the number of UTF-16 code units.
12. Strings are commonly used in APIs, databases, and backend applications.

Summary

By completing this topic, you should understand:

- String creation and initialization.
- String immutability.
- String Pool and "intern()".
- String comparison.
- Built-in String methods.
- Concatenation.
- StringBuilder and StringBuffer.
- Common operations.
- Performance and complexity.