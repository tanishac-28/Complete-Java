## 1. Introduction

Comparable and Comparator are interfaces in Java used to compare objects and define their sorting order.

Java can naturally compare primitive values and objects like String, but custom objects such as Student, Employee, and Product need comparison logic.

Java provides two interfaces:

1. Comparable
2. Comparator

Both are used for sorting objects, but they define comparison logic differently.

---

# 2. Comparable Interface

## 2.1 What is Comparable?

- Comparable is an interface available in the `java.lang` package.
- It defines the natural ordering of objects.
- The class itself implements Comparable.
- It contains the `compareTo()` method.

### Syntax

```java
class Student implements Comparable<Student> {

    @Override
    public int compareTo(Student other) {
        return 0;
    }
}
```

## 2.2 compareTo() Method

The `compareTo()` method compares the current object with another object.

### Method Signature

```java
public int compareTo(T obj);
```

### Return Values

| Return Value | Meaning |
|---|---|
| Negative | Current object is smaller |
| Zero | Both objects are equal according to comparison |
| Positive | Current object is greater |

## 2.3 Example: Ascending Order

```java
class Student implements Comparable<Student> {

    int marks;

    Student(int marks) {
        this.marks = marks;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.marks, other.marks);
    }
}
```

- `this.marks` represents the current object's marks.
- `other.marks` represents the other object's marks.
- Smaller marks come first.

## 2.4 Descending Order

```java
@Override
public int compareTo(Student other) {
    return Integer.compare(other.marks, this.marks);
}
```

Reversing the arguments reverses the sorting order.

## 2.5 Important Points

- Comparable defines natural ordering.
- It is implemented inside the class.
- It uses the `compareTo()` method.
- A class generally defines one natural ordering.
- It is commonly used with Collections.sort(), Arrays.sort(), TreeSet and TreeMap.

---

# 3. Comparator Interface

## 3.1 What is Comparator?

- Comparator is an interface available in the `java.util` package.
- It defines custom ordering of objects.
- Comparison logic can be defined outside the class.
- It contains the `compare()` method.

### Syntax

```java
Comparator<Student> byMarks = new Comparator<Student>() {

    @Override
    public int compare(Student s1, Student s2) {
        return Integer.compare(s1.marks, s2.marks);
    }
};
```

## 3.2 compare() Method

The `compare()` method compares two objects.

### Method Signature

```java
int compare(T obj1, T obj2);
```

### Return Values

| Return Value | Meaning |
|---|---|
| Negative | First object is smaller |
| Zero | Both objects are equivalent according to comparison |
| Positive | First object is greater |

## 3.3 Ascending Order

```java
Comparator<Student> byMarks =
    (s1, s2) -> Integer.compare(s1.marks, s2.marks);
```

## 3.4 Descending Order

```java
Comparator<Student> byMarksDescending =
    (s1, s2) -> Integer.compare(s2.marks, s1.marks);
```

## 3.5 Comparator Using Lambda Expression

Comparator is a functional interface, so it supports lambda expressions.

```java
Comparator<Student> byMarks =
    (s1, s2) -> Integer.compare(s1.marks, s2.marks);
```

## 3.6 Important Points

- Comparator defines custom ordering.
- It can be created outside the class.
- It uses the `compare()` method.
- Multiple Comparator objects can define different sorting orders.
- It is useful when a class needs multiple sorting strategies.

---

# 4. Comparable vs Comparator

| Comparable | Comparator |
|---|---|
| Defines natural ordering | Defines custom ordering |
| Available in java.lang | Available in java.util |
| Uses compareTo() | Uses compare() |
| Implemented inside the class | Can be defined outside the class |
| Generally one natural ordering | Multiple custom orderings |
| Compares current object with another | Compares two objects |

### Example

Comparable:

```java
class Student implements Comparable<Student> {

    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.marks, other.marks);
    }
}
```

Comparator:

```java
Comparator<Student> byName =
    (s1, s2) -> s1.name.compareTo(s2.name);
```

---

# 5. Sorting Objects Using Comparable

Collections.sort() uses the natural ordering defined by Comparable.

```java
Collections.sort(students);
```

Alternatively:

```java
students.sort(null);
```

Both use