Arrays in Java

1. Introduction to Arrays

An array is a data structure that stores multiple values of the same data type in a single variable.

Important Properties

- Arrays store elements of the same declared type.
- Arrays have a fixed size after creation.
- Array indexing starts from 0.
- Arrays are objects in Java.
- Arrays are created dynamically using the "new" keyword.
- The "length" property returns the number of elements.

Example

int[] numbers = {10, 20, 30, 40, 50};

Here:

- "int[]" → Array data type
- "numbers" → Reference variable
- 5 → Array length
- "numbers[0]" → First element

---

2. Array Declaration and Initialization

Array declaration creates a reference variable that can refer to an array.

Declaration

int[] numbers;

Array Creation

numbers = new int[5];

This creates an integer array with five elements.

Declaration and Creation Together

int[] numbers = new int[5];

Initialization Using Values

int[] numbers = {10, 20, 30, 40, 50};

Java automatically determines the size from the number of elements.

Separate Initialization

int[] numbers;

numbers = new int[]{10, 20, 30};

Important: "numbers = {10, 20, 30};" is invalid as a standalone assignment.

Default Values

When an array is created, its elements receive default values.

Data Type| Default Value
byte| 0
short| 0
int| 0
long| 0L
float| 0.0f
double| 0.0d
char| '\u0000'
boolean| false
Reference types| null

---

3. Accessing and Updating Array Elements

Array elements are accessed using their index.

Accessing

int[] numbers = {10, 20, 30};

System.out.println(numbers[0]);
System.out.println(numbers[1]);

Output:

10
20

Updating

numbers[1] = 100;

Now the array becomes:

[10, 100, 30]

Important Points

- First index is 0.
- Last valid index is "length - 1".
- Accessing an invalid index throws "ArrayIndexOutOfBoundsException".
- Array elements can be updated after creation.

---

4. Traversing Arrays

Traversing means visiting each element of an array one by one.

Using a for Loop

int[] numbers = {10, 20, 30};

for (int i = 0; i < numbers.length; i++) {
    System.out.println(numbers[i]);
}

Using Enhanced for Loop

for (int number : numbers) {
    System.out.println(number);
}

Important Points

- A traditional for loop provides access to the index.
- An enhanced for loop provides direct access to each element.
- Traversing an array of n elements takes O(n) time.

---

5. Taking Array Input

We can take array input from the user using Scanner.

Example

import java.util.Scanner;

Scanner sc = new Scanner(System.in);

int[] numbers = new int[5];

for (int i = 0; i < numbers.length; i++) {
    numbers[i] = sc.nextInt();
}

Important Points

- Array size must be known when creating the array.
- Each input value is stored at a particular index.
- "nextInt()" reads an integer.
- Always ensure the input count does not exceed the array length.

---

6. Two-Dimensional Arrays

A two-dimensional array stores data in rows and columns.

It can be visualized as a table or matrix.

Declaration

int[][] matrix;

Creation

int[][] matrix = new int[2][3];

This creates an array with 2 rows and 3 columns.

Initialization

int[][] matrix = {
    {10, 20, 30},
    {40, 50, 60}
};

Accessing Elements

System.out.println(matrix[0][1]);

Output:

20

Traversing

for (int i = 0; i < matrix.length; i++) {

    for (int j = 0; j < matrix[i].length; j++) {
        System.out.print(matrix[i][j] + " ");
    }

    System.out.println();
}

Important Points

- "matrix.length" gives the number of rows.
- "matrix[i].length" gives the number of elements in row i.
- Two-dimensional arrays are arrays of arrays in Java.
- Traversing an r × c matrix takes O(r × c) time.

---

7. Jagged Arrays

A jagged array is a two-dimensional array in which each row can have a different number of columns.

Example

int[][] numbers = new int[3][];

numbers[0] = new int[2];
numbers[1] = new int[3];
numbers[2] = new int[4];

Initialization

int[][] numbers = {
    {10, 20},
    {30, 40, 50},
    {60, 70, 80, 90}
};

Important Points

- Each row can have a different length.
- Each row is a separate array object.
- Use "numbers[i].length" to get the length of a particular row.
- Jagged arrays are useful when rows need different amounts of storage.

---

8. Array of Objects

An array of objects stores references to objects of a particular class.

Example

class Student {

    String name;

    Student(String name) {
        this.name = name;
    }
}

public class Main {

    public static void main(String[] args) {

        Student[] students = new Student[2];

        students[0] = new Student("Rahul");
        students[1] = new Student("Aman");
    }
}

Important Points

- An object array stores references, not the actual objects directly.
- When created, its elements initially contain null.
- Each object must be created separately using "new".
- Accessing a method through a null element causes "NullPointerException".

---

9. Arrays Utility Class

Java provides the "Arrays" class inside the "java.util" package.

It contains useful methods for working with arrays.

Import:

import java.util.Arrays;

Common Methods

1. sort()

Sorts array elements in ascending order.

Arrays.sort(numbers);

2. toString()

Returns a readable string representation of a one-dimensional array.

System.out.println(Arrays.toString(numbers));

3. binarySearch()

Searches for an element in a sorted array.

int result = Arrays.binarySearch(numbers, 30);

4. equals()

Checks whether two arrays have the same elements in the same order.

Arrays.equals(array1, array2);

5. fill()

Fills all elements with a specified value.

Arrays.fill(numbers, 10);

6. copyOf()

Creates a copy of an array with a specified length.

int[] copy = Arrays.copyOf(numbers, 5);

7. deepToString()

Displays nested array contents in a readable format.

System.out.println(Arrays.deepToString(matrix));

Important Points

- "Arrays" is a utility class.
- Its methods are static.
- "binarySearch()" should be used on a sorted array for reliable results.
- "Arrays.toString()" is for one-dimensional arrays.
- "Arrays.deepToString()" is useful for nested arrays.

---

10. Common Array Operations

1. Searching

Finding whether an element exists in an array.

- Linear Search: O(n)
- Binary Search: O(log n), when the array is sorted.

2. Insertion

Adding an element at a particular position.

- Java arrays have fixed size.
- Insertion may require shifting elements.
- A new array may be needed if additional capacity is required.

3. Deletion

Removing an element from a particular position.

- Elements after the deleted position may need to shift left.
- The original array length does not decrease.
- A new array can be created to represent a smaller array.

4. Updating

Changing an existing element using its index.

numbers[2] = 100;

Time Complexity: O(1).

5. Reversing

Reversing means arranging elements in the opposite order.

An in-place reversal can be performed using two pointers.

Time Complexity: O(n).

---

11. Time and Space Complexity

Complexity describes how much time or additional memory an operation requires as input size grows.

Common Array Operation Complexities

Operation| Time Complexity
Access by index| O(1)
Update by index| O(1)
Traversal| O(n)
Linear Search| O(n)
Binary Search (sorted array)| O(log n)
Insertion at beginning| O(n)
Deletion at beginning| O(n)
Reversal| O(n)

Space Complexity

- An array containing n elements uses O(n) space.
- In-place reversal uses O(1) auxiliary space.
- Creating a separate copy of n elements requires O(n) additional space.

---

Important Interview Points

1. Arrays are objects in Java.
2. Array indexing starts from zero.
3. Array size is fixed after creation.
4. The "length" property gives the array size.
5. Arrays can store primitive values and object references.
6. Java supports multidimensional arrays through arrays of arrays.
7. Array elements receive default values.
8. Invalid array indexing causes "ArrayIndexOutOfBoundsException".
9. Arrays are passed to methods by value of their references.
10. The "Arrays" utility class provides static methods for array operations.

---

Summary

Arrays are one of the fundamental data structures in Java. They provide indexed access to elements and are widely used in programming, DSA and technical interviews.

Understanding array declaration, traversal, searching, sorting, multidimensional arrays and complexity is essential before moving to advanced data structures.