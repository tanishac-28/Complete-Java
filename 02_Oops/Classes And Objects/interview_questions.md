# Classes and Objects in Java – Interview Questions

## 1. Basic Interview Questions

### Q1. What is Object-Oriented Programming (OOP)?

OOP is a programming paradigm based on objects. Objects combine data (state) and methods (behavior).

Java supports OOP concepts such as encapsulation, inheritance, polymorphism, and abstraction.

### Q2. What is a class in Java?

A class is a user-defined reference type that defines the structure and behavior of its objects.

### Q3. What is an object in Java?

An object is an instance of a class. It has state, behavior, and identity.

### Q4. What is the difference between a class and an object?

- A class defines the structure and behavior.
- An object is an instance created from that class.
- One class can be used to create multiple objects.

### Q5. What are the three characteristics of an object?

1. State
2. Behavior
3. Identity

### Q6. What is the `new` keyword in Java?

The `new` keyword is commonly used to create objects and arrays. For object creation, it allocates an object and invokes its constructor.

### Q7. Can we create multiple objects from one class?

Yes. A single class can be used to create multiple independent objects.

### Q8. Can we create an object without a reference variable?

Yes. This is called anonymous object creation.

Example:

```java
new Student().display();
```

### Q9. What is a reference variable?

A reference variable stores a reference to an object. It does not contain the complete object itself.

### Q10. What are class members?

Class members include variables, methods, constructors, and nested types declared within a class.

---

## 2. Intermediate Interview Questions

### Q11. What are instance variables?

Instance variables are non-static variables declared inside a class but outside methods, constructors, and blocks.

Each object has its own instance fields.

### Q12. What are static variables?

Static variables belong to the class rather than individual objects.

They are shared among instances of that class.

### Q13. What is the difference between instance variables and static variables?

| Instance Variables | Static Variables |
|---|---|
| Belong to objects | Belong to the class |
| Each object has its own copy | Shared by instances of the class |
| Declared without `static` | Declared using `static` |
| Accessed through an object normally | Preferably accessed through the class name |

### Q14. What are instance methods?

Instance methods are non-static methods associated with objects. They can directly access instance and static members.

### Q15. What are static methods?

Static methods belong to the class and can be called without creating an instance.

### Q16. Can a static method directly access an instance variable?

No. A static method has no implicit `this` reference, so it cannot directly access an instance variable.

It can access an instance variable through an explicitly provided object reference.

### Q17. What is the difference between local variables and instance variables?

| Local Variables | Instance Variables |
|---|---|
| Declared inside methods, constructors, or blocks | Declared inside a class, outside methods and blocks |
| Have local scope | Belong to an object |
| Must be initialized before use | Receive default values |
| Associated with method execution | Stored as part of an object |

### Q18. What are the default values of instance variables?

| Data Type | Default Value |
|---|---|
| int | 0 |
| long | 0L |
| float | 0.0f |
| double | 0.0d |
| char | '\u0000' |
| boolean | false |
| Reference types | null |

### Q19. Do local variables receive default values?

No. Local variables must be definitely assigned before they are read.

### Q20. What is object initialization?

Object initialization is the process of assigning initial values to an object's instance variables.

It can happen through field initializers, constructors, and other initialization mechanisms.

### Q21. What happens when we create an object using `new`?

Generally:

1. Memory is allocated for the object.
2. Instance fields receive default values.
3. Field initializers and instance initialization blocks execute.
4. The constructor executes.
5. A reference to the object is returned.

### Q22. Can two reference variables point to the same object?

Yes.

Example:

```java
Student student1 = new Student();

Student student2 = student1;
```

Both references point to the same object.

### Q23. What happens when we assign one reference variable to another?

The reference value is copied. Both variables can now refer to the same object.

No new object is created by this assignment.

### Q24. What is an anonymous object?

An object created without storing its reference in a named variable is called an anonymous object.

Example:

```java
new Student().display();
```

### Q25. What is garbage collection?

Garbage collection is Java's automatic memory-management process for reclaiming memory occupied by unreachable objects.

---

## 3. Tricky Code Output Questions

### Q26. What will be the output?

```java
class Student {

    int age = 18;
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();
        Student student2 = new Student();

        student1.age = 20;

        System.out.println(student1.age);
        System.out.println(student2.age);
    }
}
```

**Expected Output:**

```text
20
18
```

**Explanation:**

Each object has its own instance variable.

### Q27. What will be the output?

```java
class Student {

    static String college = "ABC";
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();
        Student student2 = new Student();

        student1.college = "XYZ";

        System.out.println(student1.college);
        System.out.println(student2.college);
    }
}
```

**Expected Output:**

```text
XYZ
XYZ
```

**Explanation:**

The static variable is shared. Changing it through one object affects the value observed through the other.

Note: Accessing static members through the class name is preferred.

### Q28. What will be the output?

```java
class Student {

    String name;
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();

        student1.name = "Tanisha";

        Student student2 = student1;

        student2.name = "Rahul";

        System.out.println(student1.name);
    }
}
```

**Expected Output:**

```text
Rahul
```

**Explanation:**

Both references point to the same object.

### Q29. What will be the output?

```java
class Student {

    int age;
    String name;
}

public class Main {

    public static void main(String[] args) {

        Student student = new Student();

        System.out.println(student.age);
        System.out.println(student.name);
    }
}
```

**Expected Output:**

```text
0
null
```

**Explanation:**

Instance variables receive default values.

### Q30. What will be the output?

```java
class Counter {

    int count = 10;

    void display() {

        int count = 20;

        System.out.println(count);
        System.out.println(this.count);
    }
}

public class Main {

    public static void main(String[] args) {

        Counter counter = new Counter();

        counter.display();
    }
}
```

**Expected Output:**

```text
20
10
```

**Explanation:**

- `count` refers to the local variable.
- `this.count` refers to the instance variable of the current object.

### Q31. What will be the output?

```java
class Student {

    static int count = 0;

    Student() {
        count++;
    }
}

public class Main {

    public static void main(String[] args) {

        new Student();
        new Student();
        new Student();

        System.out.println(Student.count);
    }
}
```

**Expected Output:**

```text
3
```

**Explanation:**

Every constructor call increments the shared static variable.

### Q32. What will be the output?

```java
class Test {

    int value = 10;
}

public class Main {

    public static void main(String[] args) {

        Test test1 = new Test();

        Test test2 = test1;

        test1 = null;

        System.out.println(test2.value);
    }
}
```

**Expected Output:**

```text
10
```

**Explanation:**

The object is still reachable through `test2`.

### Q33. What will be the output?

```java
class Student {

    void display() {
        System.out.println("Hello Java");
    }
}

public class Main {

    public static void main(String[] args) {

        new Student().display();
    }
}
```

**Expected Output:**

```text
Hello Java
```

**Explanation:**

An anonymous object is created and its method is invoked.

### Q34. Is the following code valid?

```java
class Student {

    int age;
}

public class Main {

    public static void main(String[] args) {

        Student student;

        System.out.println(student.age);
    }
}
```

**Answer:**

No. This code produces a compilation error because the local variable `student` has not been initialized.

### Q35. What will be the output?

```java
class Test {

    static int x = 10;

    int y = 20;
}

public class Main {

    public static void main(String[] args) {

        Test test1 = new Test();
        Test test2 = new Test();

        test1.y = 50;
        Test.x = 100;

        System.out.println(test1.y);
        System.out.println(test2.y);
        System.out.println(Test.x);
    }
}
```

**Expected Output:**

```text
50
20
100
```

**Explanation:**

Instance variables are separate for each object, while the static variable is shared.

---

## 4. Advanced Interview Questions

### Q36. What is the difference between object declaration, instantiation, and initialization?

- Declaration creates a reference variable.
- Instantiation creates an object.
- Initialization assigns initial values to the object's fields.

### Q37. Where are objects stored in Java?

The Java memory model describes objects as allocated in the heap.

JVM implementations may optimize allocations using escape analysis and scalar replacement, so the physical implementation need not always be a straightforward heap allocation.

### Q38. Where are reference variables stored?

It depends on where they are declared:

- Local reference variables are part of method stack frames.
- Instance reference fields are part of their containing objects.
- Static reference fields belong to the class's runtime data.

### Q39. What is the difference between an object and an object reference?

An object is an instance containing state and behavior.

An object reference is a value that identifies or refers to an object.

### Q40. Can an object exist without a reference variable?

Yes. An object can be created without assigning its reference to a named variable.

It can also become unreachable while still existing in memory until reclaimed.

### Q41. What happens when an object becomes unreachable?

It becomes eligible for garbage collection, assuming it is not reachable through any other live reference or GC root.

### Q42. Does assigning null destroy an object?

No. It removes the reference held by that variable. The object may become eligible for garbage collection if no other reachable references point to it.

### Q43. Can we force garbage collection in Java?

No. We can request garbage collection using `System.gc()`, but the JVM does not guarantee that collection will happen immediately or at all in response to that request.

### Q44. Can static methods access instance methods?

Not directly. They can invoke an instance method through an explicitly available object reference.

### Q45. Can a class have both static and instance variables?

Yes. A class can contain both types of variables.

### Q46. What happens if multiple objects modify a static variable?

All objects observe the updated shared value. Concurrent modifications may require synchronization or other concurrency controls.

### Q47. What is object identity?

Object identity distinguishes one object from another, even if both objects contain identical data.

### Q48. What is the difference between `==` and `.equals()` for objects?

- `==` compares reference identity for reference types.
- `.equals()` compares logical equality according to the class's implementation.

The default implementation inherited from `Object` uses identity-based equality.

### Q49. Can two different objects have the same values?

Yes. Two separate objects can contain identical field values while remaining distinct objects.

### Q50. What is object aliasing?

Object aliasing occurs when multiple reference variables refer to the same object.

Changes made through one reference can be observed through another.

---

## 5. FAANG/MAANG-Level Conceptual Questions

### Q51. What happens internally when we execute `Student s = new Student()`?

A typical explanation:

1. The JVM ensures that the class is initialized if required.
2. Memory is allocated for the new object.
3. Instance fields receive default values.
4. Instance initialization and constructor execution take place.
5. The resulting reference is assigned to `s`.

The JVM may optimize the physical allocation while preserving Java's observable behavior.

### Q52. What is the difference between object identity and object equality?

Object identity asks whether two references refer to the same object.

Object equality asks whether two objects should be considered equal according to their equality contract.

### Q53. Why should we override `equals()` and `hashCode()` together?

If two objects are considered equal according to `equals()`, they must return the same hash code.

This contract is essential for correct behavior in hash-based collections such as `HashMap` and `HashSet`.

### Q54. What is the difference between shallow copy and deep copy?

- Shallow copy copies field values. References inside the copied object may still point to the same nested objects.
- Deep copy creates independent copies of the relevant nested objects as well.

### Q55. What is object immutability?

An immutable object cannot have its observable state changed after construction.

Immutable objects are useful for predictable behavior, safer sharing, and simpler concurrency reasoning.

### Q56. What is escape analysis?

Escape analysis is a JVM optimization technique that determines whether an object can be accessed outside a particular scope or thread.

It can enable optimizations such as scalar replacement and elimination of unnecessary allocations.

### Q57. What is the difference between stack memory and heap memory?

| Stack | Heap |
|---|---|
| Stores method execution frames | Stores objects and arrays in the Java memory model |
| Each thread has its own stack | Shared among threads |
| Holds local variables and execution data | Holds object state |
| Frames are removed as methods return | Memory is reclaimed through garbage collection |

### Q58. Why is Java called an object-oriented language even though it has primitive data types?

Java is primarily object-oriented, but it is not purely object-oriented because it supports primitive types such as `int`, `char`, and `boolean`.

Wrapper classes provide object representations of primitive values.

### Q59. Can two objects have the same hash code but still be different?

Yes. Hash code collisions are possible.

Equal objects must have equal hash codes, but equal hash codes do not guarantee equal objects.

### Q60. Why is object-oriented programming useful in large applications?

OOP helps organize complex systems into manageable components, supports code reuse, separates responsibilities, and makes systems easier to extend and maintain.

---

## 6. Important Comparison Questions

### Q61. Class vs Object

| Class | Object |
|---|---|
| Blueprint | Instance |
| Defines structure | Contains actual state |
| One class can create multiple objects | Each object has its own identity |

### Q62. Static vs Instance Methods

| Static Method | Instance Method |
|---|---|
| Belongs to class | Associated with object |
| No implicit `this` | Has implicit `this` |
| Cannot directly access instance members | Can directly access instance members |
| Can be called using class name | Requires an object for normal invocation |

### Q63. Stack vs Heap

| Stack | Heap |
|---|---|
| Thread-specific | Shared |
| Stores execution frames | Stores objects and arrays |
| Method execution data | Object allocation area |

### Q64. `==` vs `.equals()`

| `==` | `.equals()` |
|---|---|
| Compares reference identity for objects | Checks logical equality as implemented |
| Operator | Method |
| Cannot be overridden | Can be overridden |

---

## 7. Coding-Based Interview Questions

### Q65. Create a Student class with name, age, and a display method.

### Q66. Create multiple objects from the same class and demonstrate independent instance variables.

### Q67. Demonstrate how static variables are shared among multiple objects.

### Q68. Demonstrate two references pointing to the same object.

### Q69. Write a program to demonstrate default values of instance variables.

### Q70. Demonstrate the difference between local and instance variables.

### Q71. Write a program using an anonymous object.

### Q72. Demonstrate object state changes using instance methods.

### Q73. Write a program to demonstrate object aliasing.

### Q74. Demonstrate the difference between `==` and `.equals()`.

---

## 8. Final Revision Checklist

- [ ] Explain OOP.
- [ ] Define class and object.
- [ ] Explain state, behavior, and identity.
- [ ] Differentiate class and object.
- [ ] Explain object creation using `new`.
- [ ] Understand reference variables.
- [ ] Differentiate instance and static members.
- [ ] Understand default values.
- [ ] Differentiate local and instance variables.
- [ ] Understand stack and heap.
- [ ] Explain anonymous objects.
- [ ] Understand garbage collection.
- [ ] Explain object aliasing.
- [ ] Differentiate `==` and `.equals()`.
- [ ] Understand `equals()` and `hashCode()` contracts.
- [ ] Explain shallow and deep copying.
- [ ] Explain immutability and escape analysis.
