Arrays in Java — Interview Questions

Section 1: Basic Questions

Q1. What is an array in Java?

An array is a data structure that stores multiple values of the same declared type in a single variable.

Q2. Why do we use arrays?

Arrays allow us to store and manage multiple values efficiently using indexes.

Q3. What is the index of the first element?

The first element has index "0".

Q4. How do we find the length of an array?

Using the "length" property.

numbers.length;

Q5. Can an array change its size after creation?

No. Java arrays have a fixed length after creation.

Q6. Are arrays objects in Java?

Yes. Arrays are objects created dynamically in Java.

Q7. Where are arrays stored in Java?

Array objects are allocated on the heap. A local reference variable may be stored in a stack frame.

Q8. Can arrays store different data types?

An array has one declared component type. An "Object[]" can hold references to different object types, but primitive values are not stored directly in it.

Q9. What are the default values of array elements?

- Integer types: "0"
- Floating-point types: "0.0"
- char: "'\u0000'"
- boolean: "false"
- Reference types: "null"

Q10. What happens when we access an invalid array index?

Java throws "ArrayIndexOutOfBoundsException".

---

Section 2: Intermediate Questions

Q11. What are the different ways to declare an array?

int[] numbers;
int numbers[];

Both are valid, but "int[] numbers" is preferred.

Q12. What is the difference between declaration and initialization?

- Declaration creates an array reference variable.
- Initialization assigns an array object and its values.

Q13. What is the difference between these statements?

int[] a = new int[5];
int[] b = {10, 20, 30};

- "a" creates an array of five elements initialized with default values.
- "b" creates an array with three specified elements.

Q14. Can we initialize an array after declaration?

Yes.

int[] numbers;
numbers = new int[]{10, 20, 30};

Q15. What is a two-dimensional array?

A two-dimensional array is an array whose elements are references to other arrays. It is commonly used to represent rows and columns.

Q16. What is a jagged array?

A jagged array is a two-dimensional array in which different rows can have different lengths.

Q17. What is an array of objects?

It is an array that stores references to objects of a particular reference type.

Q18. What is the difference between a for loop and an enhanced for loop?

- A traditional for loop provides index access.
- An enhanced for loop directly accesses each element.

Q19. Can we return an array from a method?

Yes. A method can return an array reference.

Q20. Can we pass an array to a method?

Yes. Java passes a copy of the array reference to the method.

Q21. What happens when an object array is created?

Its elements initially contain "null". Individual objects must be created separately.

Q22. What is the Arrays class?

"java.util.Arrays" is a utility class that provides static methods for sorting, searching, comparing, filling and copying arrays.

Q23. What is the difference between length and length()?

- "length" is a property of arrays.
- "length()" is a method of String.

Q24. What is the difference between Arrays.toString() and Arrays.deepToString()?

- "toString()" is used for one-dimensional arrays.
- "deepToString()" is used to display nested arrays.

Q25. What is the difference between Arrays.equals() and Arrays.deepEquals()?

- "equals()" compares corresponding elements of arrays.
- "deepEquals()" compares nested array contents recursively.

---

Section 3: Tricky Output-Based Questions

Q26. What is the output?

int[] numbers = {10, 20, 30};

System.out.println(numbers[0]);
System.out.println(numbers[2]);

Answer:

10
30

Q27. What is the output?

int[] numbers = new int[4];

System.out.println(numbers[2]);

Answer:

0

Explanation: Integer array elements receive the default value "0".

Q28. What is the output?

int[] numbers = {10, 20, 30};

numbers[1] = 100;

System.out.println(numbers[1]);

Answer:

100

Q29. What happens here?

int[] numbers = {10, 20, 30};

System.out.println(numbers[3]);

Answer: "ArrayIndexOutOfBoundsException", because valid indexes are 0, 1 and 2.

Q30. What is the output?

int[] a = {10, 20};
int[] b = a;

b[0] = 100;

System.out.println(a[0]);

Answer:

100

Explanation: Both references point to the same array object.

Q31. What is the output?

int[] numbers = {1, 2, 3};

for (int number : numbers) {
    number = 100;
}

System.out.println(numbers[0]);

Answer:

1

Explanation: The enhanced for loop variable receives a copy of each primitive element. Assigning to it does not update the array.

Q32. What is the output?

int[][] matrix = {
    {10, 20},
    {30, 40, 50}
};

System.out.println(matrix.length);
System.out.println(matrix[1].length);

Answer:

2
3

Q33. What is the output?

int[] numbers = {5, 2, 8, 1};

Arrays.sort(numbers);

System.out.println(Arrays.toString(numbers));

Answer:

[1, 2, 5, 8]

Q34. What is the output?

int[] numbers = {10, 20, 30};

int[] copy = Arrays.copyOf(numbers, 5);

System.out.println(Arrays.toString(copy));

Answer:

[10, 20, 30, 0, 0]

Q35. What is the output?

int[] a = {10, 20};
int[] b = {10, 20};

System.out.println(a == b);
System.out.println(Arrays.equals(a, b));

Answer:

false
true

Explanation:

- "==" compares array reference identity.
- "Arrays.equals()" compares corresponding elements.

Q36. What is the output?

int[][] matrix = {
    {1, 2},
    {3, 4}
};

System.out.println(Arrays.toString(matrix));
System.out.println(Arrays.deepToString(matrix));

Answer:

- The first line displays the row array references, not their contents.
- The second line displays:

[[1, 2], [3, 4]]

---

Section 4: Advanced and MAANG-Level Questions

Q37. What is the time complexity of accessing an array element?

O(1), because an element can be accessed directly using its index.

Q38. What is the time complexity of traversing an array?

O(n), where n is the number of elements.

Q39. What is the time complexity of linear search?

O(n) in the worst case.

Q40. What is the time complexity of binary search?

O(log n), provided the array is sorted and supports efficient indexed access.

Q41. What is the time complexity of inserting an element at the beginning of an array?

O(n), if existing elements need to be shifted.

Q42. Why is array insertion expensive?

Because elements may need to be shifted to make room for the new element. A fixed-size array may also require creating a larger array.

Q43. What is the difference between an array and ArrayList?

Array| ArrayList
Fixed length| Dynamically resizable
Stores primitives or references| Stores objects (primitives use wrappers)
Has length property| Has size() method
Built into Java language| Part of Collections Framework

Q44. Are Java arrays covariant?

Yes. If "Dog" extends "Animal", then "Dog[]" is a subtype of "Animal[]".

However, assigning an incompatible object through an "Animal[]" reference can cause "ArrayStoreException" at runtime.

Q45. What is ArrayStoreException?

It occurs when an incompatible object is assigned to an array whose runtime component type does not allow that object.

Q46. How are multidimensional arrays represented internally?

As arrays of arrays. Each row is a separate array object and may have a different length.

Q47. What happens when an array is passed to a method and modified?

The method receives a copy of the array reference. It can modify the shared array elements, and those changes are visible to the caller.

Q48. Can an array contain null values?

Yes, arrays of reference types can contain null references.

Q49. How can we compare two multidimensional arrays?

Use "Arrays.deepEquals()" to compare nested array contents.

Q50. Why is binary search faster than linear search?

Binary search eliminates approximately half of the remaining search space at each step, while linear search checks elements one by one.

Q51. What is the auxiliary space complexity of in-place array reversal?

O(1), because it uses only a constant amount of extra memory.

Q52. What is the difference between shallow copy and deep copy?

- Shallow copy copies references to nested objects.
- Deep copy recursively creates independent copies of nested objects.

For primitive arrays, "Arrays.copyOf()" copies the primitive values.

Q53. Can we create an array with a negative size?

No. Attempting to create one at runtime throws "NegativeArraySizeException".

Q54. Can an array have zero elements?

Yes.

int[] numbers = new int[0];

Its length is zero.

Q55. What is the maximum size of an array in Java?

The Java language does not specify one universal maximum array length. It depends on the JVM implementation and available memory. Practical limits are generally lower than the maximum integer index.

Q56. Why are arrays useful in DSA?

Arrays provide O(1) indexed access and are foundational for searching, sorting, two pointers, sliding windows, prefix sums, matrices and many other algorithms.

---

Final Revision Checklist

- [ ] Array declaration and initialization
- [ ] Default values
- [ ] Indexing and updating
- [ ] Array traversal
- [ ] User input
- [ ] 2D arrays
- [ ] Jagged arrays
- [ ] Array of objects
- [ ] Arrays utility class
- [ ] Searching and sorting
- [ ] Time and space complexity
- [ ] Array vs ArrayList
- [ ] Array references and copying