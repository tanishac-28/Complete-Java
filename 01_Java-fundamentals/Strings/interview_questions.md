Java Strings – Interview Questions and Answers

Section 1: Basic Questions (1–15)

Q1. What is a String in Java?

Answer: A String is an object representing a sequence of characters. Java provides the "String" class in the "java.lang" package.

Q2. Is String a primitive or reference type?

Answer: String is a reference type because it is a class in Java.

Q3. Why is String immutable in Java?

Answer: String is immutable for security, safe sharing through the String Pool, thread safety of its state, and reliable hash code caching.

Q4. What is String Pool?

Answer: String Pool is a JVM-managed pool of canonical String instances. It allows identical String literals to share the same object.

Q5. What is the difference between String literal and "new String()"?

Answer:

- String literal uses the String Pool mechanism.
- "new String()" explicitly creates a separate String object.

Q6. What is the difference between "==" and "equals()" for Strings?

Answer:

- "==" compares references.
- "equals()" compares String contents.

Q7. What does the "intern()" method do?

Answer: It returns the canonical pooled representation of a String.

Q8. Can we modify a String object?

Answer: No. String is immutable. Methods such as "concat()" return a new String instead of modifying the original.

Q9. What is an empty String?

Answer: An empty String is a valid String containing zero characters.

String text = "";

Its length is "0".

Q10. What is a null String?

Answer: A null String is a reference that does not point to any String object.

String text = null;

Calling a method on it causes "NullPointerException".

Q11. What is the default value of a String instance variable?

Answer: "null".

Q12. Why don't we need to import String?

Answer: String belongs to the "java.lang" package, which is automatically imported.

Q13. What is the difference between "length()" and "length"?

Answer:

- String uses the "length()" method.
- Arrays use the "length" field.

Q14. What does "charAt()" do?

Answer: It returns the character at a specified index in a String.

Q15. What is the difference between "isEmpty()" and "isBlank()"?

Answer:

- "isEmpty()" checks whether the length is zero.
- "isBlank()" checks whether the String is empty or contains only Java whitespace characters.

"isBlank()" was introduced in Java 11.

---

Section 2: Intermediate Questions (16–30)

Q16. What is String immutability?

Answer: Once a String object is created, its character contents cannot be changed.

Q17. Why is String commonly used as a HashMap key?

Answer: String is immutable and has stable equality and hash code behavior, making it suitable as a HashMap key.

Q18. What happens when we concatenate two Strings?

Answer: A resulting String is created. The original String objects remain unchanged.

Q19. What is the difference between "concat()" and "+"?

Answer:

- "concat()" is a String method.
- "+" is the concatenation operator.
- Both produce a resulting String.

Q20. What is StringBuilder?

Answer: StringBuilder is a mutable sequence of characters used for efficient String modification, especially in single-threaded code.

Q21. What is StringBuffer?

Answer: StringBuffer is a mutable sequence of characters whose methods are synchronized.

Q22. What is the difference between StringBuilder and StringBuffer?

Answer:

- StringBuilder is not synchronized.
- StringBuffer has synchronized methods.
- StringBuilder generally has less synchronization overhead.

Q23. Is StringBuilder thread-safe?

Answer: No. Its methods are not synchronized.

Q24. Is StringBuffer completely thread-safe?

Answer: Its synchronized methods protect individual method operations. However, multiple method calls forming one logical operation may still need external synchronization.

Q25. What is the difference between "substring()" and "subSequence()"?

Answer:

- "substring()" returns a String.
- "subSequence()" returns a "CharSequence".

Q26. What does "compareTo()" do?

Answer: It compares two Strings lexicographically and returns:

- Zero if equal.
- A negative value if the first String is smaller.
- A positive value if the first String is greater.

Q27. What is the difference between "trim()" and "strip()"?

Answer:

- "trim()" removes leading and trailing characters with code points up to U+0020.
- "strip()" uses Unicode whitespace classification.

Q28. What does "split()" do?

Answer: It splits a String into an array using a regular expression as the delimiter.

Q29. What is the difference between "replace()" and "replaceAll()"?

Answer:

- "replace()" performs literal character or sequence replacement.
- "replaceAll()" uses a regular expression.

Q30. Why is StringBuilder preferred for repeated concatenation inside loops?

Answer: It avoids repeatedly creating intermediate immutable String objects and is generally more efficient.

---

Section 3: Tricky Output-Based Questions (31–45)

Q31. Predict the output.

String a = "Java";
String b = "Java";

System.out.println(a == b);

Answer:

true

Both references point to the same pooled String.

Q32. Predict the output.

String a = new String("Java");
String b = new String("Java");

System.out.println(a == b);
System.out.println(a.equals(b));

Answer:

false
true

Different objects, same contents.

Q33. Predict the output.

String a = "Hello";
a.concat(" Java");

System.out.println(a);

Answer:

Hello

The returned String was not assigned.

Q34. Predict the output.

String a = "Hello";
a = a.concat(" Java");

System.out.println(a);

Answer:

Hello Java

The reference now points to the resulting String.

Q35. Predict the output.

String a = "Java";
String b = "Ja" + "va";

System.out.println(a == b);

Answer:

true

The concatenation of compile-time constant Strings is evaluated at compile time.

Q36. Predict the output.

String a = "Java";
String b = "Ja";
String c = b + "va";

System.out.println(a == c);

Answer:

false

The runtime concatenation produces a separate String object.

Q37. Predict the output.

String a = new String("Java");
String b = a.intern();

System.out.println(a == b);

Answer:

false

"intern()" returns the canonical pooled String, not the separately created object.

Q38. Predict the output.

String text = "Java";

System.out.println(text.length());
System.out.println(text.charAt(2));

Answer:

4
v

Q39. Predict the output.

String text = "Java";

System.out.println(text.substring(1, 3));

Answer:

av

The ending index is exclusive.

Q40. Predict the output.

String a = "JAVA";
String b = "java";

System.out.println(a.equalsIgnoreCase(b));

Answer:

true

Q41. Predict the output.

StringBuilder sb = new StringBuilder("Java");

sb.append(" Code");

System.out.println(sb);

Answer:

Java Code

StringBuilder is mutable.

Q42. Predict the output.

StringBuilder sb = new StringBuilder("Java");

sb.reverse();

System.out.println(sb);

Answer:

avaJ

Q43. Predict the output.

StringBuffer sb = new StringBuffer("Hello");

sb.append(" World");

System.out.println(sb.length());

Answer:

11

Q44. Predict the output.

String text = "Java";

System.out.println(text.isEmpty());
System.out.println("   ".isBlank());

Answer:

false
true

Q45. Predict the output.

String text = "Java";

System.out.println(text.replace("a", "o"));
System.out.println(text);

Answer:

Jovo
Java

The original String remains unchanged.

---

Section 4: Advanced Java Questions (46–60)

Q46. Where are String objects stored in Java?

Answer: String objects are allocated on the heap. Canonical String instances are maintained in the String Pool, which is also heap-managed in modern Java.

Q47. Is String Pool part of Heap memory?

Answer: Yes. Since Java 7, the String Pool has been located in the heap rather than PermGen.

Q48. What happens internally when we create a String literal?

Answer: The JVM uses the String Pool to obtain a canonical String instance. If an equivalent pooled String already exists, it can be reused.

Q49. Why is String immutable important for HashMap?

Answer: HashMap relies on stable hash codes and equality behavior for keys. String immutability prevents its contents from changing after insertion.

Q50. What is the difference between shallow copying and deep copying a String?

Answer: Strings are immutable. Sharing a String reference is safe because its contents cannot be modified. A separate String object is generally unnecessary.

Q51. Why is StringBuilder faster than StringBuffer in many cases?

Answer: StringBuilder does not use synchronized methods, so it avoids synchronization overhead.

Q52. What is the default capacity of StringBuilder?

Answer: The default capacity is 16 characters when created using the no-argument constructor.

Q53. What happens when StringBuilder capacity is exceeded?

Answer: Its internal storage grows automatically to accommodate additional characters. The exact growth policy is an implementation detail.

Q54. What is the difference between String length and capacity?

Answer:

- "length()" returns the number of characters currently stored.
- "capacity()" returns the currently allocated character storage capacity.

Q55. Can we use String as a switch expression?

Answer: Yes. Java supports String in switch statements and switch expressions.

Q56. Why is String declared as final?

Answer: The String class is final, preventing subclasses from changing its behavior and preserving its immutability guarantees.

Q57. What is the difference between "String.valueOf()" and "toString()"?

Answer:

- "String.valueOf()" converts values into Strings and safely returns ""null"" for a null object reference.
- Calling "toString()" directly on a null reference throws "NullPointerException".

Q58. What is the difference between "String.intern()" and String literal creation?

Answer: Both can provide a canonical pooled String reference. "intern()" explicitly requests the canonical representation of an existing String.

Q59. Why can repeated String concatenation cause performance problems?

Answer: Since Strings are immutable, repeated concatenation can create many temporary objects and repeatedly copy character data. StringBuilder is generally more efficient for repeated modifications.

Q60. Is String thread-safe?

Answer: String objects are immutable, so their state can safely be shared across threads without synchronization. This does not automatically make every operation involving a String or its surrounding variables thread-safe.

---

Section 5: MAANG-Level Conceptual Questions (61–70)

Q61. Why does Java use UTF-16 representation for String?

Answer: Java's String API is based on UTF-16 code units. A character outside the Basic Multilingual Plane may require a surrogate pair, meaning two "char" values.

Q62. Does "String.length()" return the number of Unicode characters?

Answer: No. It returns the number of UTF-16 code units. Some Unicode code points require two code units.

Q63. How can we count Unicode code points in a String?

Answer: Use "codePointCount()".

String text = "Java";

System.out.println(text.codePointCount(0, text.length()));

Output:

4

Q64. What is the difference between "charAt()" and "codePointAt()"?

Answer:

- "charAt()" returns one UTF-16 code unit as a "char".
- "codePointAt()" returns a Unicode code point as an "int".

Q65. Is String concatenation at compile time always optimized?

Answer: Compile-time constant concatenations can be folded by the compiler. Runtime concatenation may be implemented using different mechanisms depending on the Java version and compiler.

Q66. What is "invokedynamic" in String concatenation?

Answer: Since Java 9, the Java compiler commonly uses "invokedynamic" with the "StringConcatFactory" mechanism for dynamic String concatenation.

Q67. Does "substring()" create a new String object?

Answer: In modern Java, a non-empty substring generally creates a new String object with its own backing storage rather than sharing the original String's backing array.

Q68. Can two different String objects have the same hash code?

Answer: Yes. Different Strings can have identical hash codes. Hash code equality does not guarantee object or content equality.

Q69. Why is "String" a good candidate for immutable objects in concurrent applications?

Answer: Its state cannot change after creation, so multiple threads can safely read the same String without synchronization for its contents.

Q70. What is the difference between a Unicode code point and a grapheme cluster?

Answer:

- A code point represents a Unicode value.
- A grapheme cluster represents a user-perceived character and may contain multiple code points.

For example, an accented character may be represented by a base character followed by a combining mark.

---

Final Revision Checklist

- [ ] String fundamentals
- [ ] String declaration and initialization
- [ ] String immutability
- [ ] String Pool and "intern()"
- [ ] "==" vs "equals()"
- [ ] Important String methods
- [ ] String concatenation
- [ ] StringBuilder
- [ ] StringBuffer
- [ ] String performance
- [ ] Tricky output questions
- [ ] Unicode and JVM internals

Total: 70 Questions

Goal: Understand the reasoning behind each answer instead of memorizing definitions.