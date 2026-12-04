# Classes and Objects in Java

## 1. Introduction to Object-Oriented Programming (OOP)

Object-Oriented Programming (OOP) is a programming paradigm based on the concept of objects.

Objects represent real-world entities and contain:

1. State – Data or properties of an object.
2. Behavior – Actions or operations performed by an object.
3. Identity – A unique way to distinguish one object from another.

Java is primarily an object-oriented programming language. It supports classes, objects, inheritance, polymorphism, encapsulation, and abstraction.

### Why Do We Use OOP?

OOP helps us:

- Organize code into reusable components.
- Improve code maintainability.
- Represent real-world entities.
- Reduce code duplication.
- Improve code modularity.
- Manage large software applications.

### Example

Consider a Student.

**State:**
- Name
- Age
- Roll number

**Behavior:**
- Study
- Attend classes
- Display details

A student can be represented as an object in Java.

---

## 2. What Is a Class?

A class is a user-defined blueprint or template used to create objects.

It defines the properties and behaviors that objects of that class can have.

A class itself defines a type. Creating an object based on that class gives us an actual instance.

### Syntax

```java
class ClassName {

    // Instance variables
    dataType variableName;

    // Methods
    void methodName() {

        // Method body
    }
}
```

### Example

```java
class Student {

    String name;
    int age;

    void study() {
        System.out.println("Student is studying");
    }
}
```

In this example:

- `Student` is the class name.
- `name` and `age` are instance variables.
- `study()` is an instance method.
- The class defines the structure and behavior of Student objects.

### Important Points

- A class is declared using the `class` keyword.
- A class can contain variables, methods, constructors, and nested types.
- Multiple objects can be created from one class.
- A class does not automatically create an object when declared.

---

## 3. What Is an Object?

An object is an instance of a class.

It represents an actual entity created using a class definition.

Every object has:

1. State – Values stored in its instance variables.
2. Behavior – Operations available through its methods.
3. Identity – Its individual object identity.

### Example

```java
class Student {

    String name;
    int age;

    void study() {
        System.out.println(name + " is studying");
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();

        student1.name = "Tanisha";
        student1.age = 18;

        student1.study();
    }
}
```

### Expected Output

```text
Tanisha is studying
```

### Explanation

- `Student` is the class.
- `student1` is a reference variable.
- `new Student()` creates a new Student object.
- `name` and `age` store the object's state.
- `study()` represents the object's behavior.

---

## 4. Difference Between Class and Object

| Class | Object |
|---|---|
| A blueprint or template | An instance of a class |
| Defines structure and behavior | Has actual state and identity |
| Declared using the `class` keyword | Commonly created using `new` |
| One class can create multiple objects | Each creation can produce a separate object |
| Defines instance members | Stores its own instance field values |

### Real-World Example

Consider a Car.

- Car is a class.
- BMW, Audi, and Toyota cars can be individual objects.
- Each car can have different colors, models, and speeds.

One class can be used to create many objects with different states.

---

## 5. Class Members in Java

Class members are the variables and methods declared inside a class.

Common members include:

1. Instance variables
2. Static variables
3. Instance methods
4. Static methods

### 5.1 Instance Variables

Instance variables are variables declared inside a class but outside methods, constructors, and blocks.

Each object gets its own separate instance variables.

Example:

```java
class Student {

    String name;
    int age;
}
```

If two Student objects are created, each object has its own `name` and `age` fields.

### 5.2 Static Variables

Static variables belong to the class rather than individual objects.

They are declared using the `static` keyword.

A single static field is shared by all instances of the class.

Example:

```java
class Student {

    String name;
    static String college = "Acropolis";
}
```

All Student objects share the same `college` field.

### 5.3 Instance Methods

Instance methods belong to objects.

They can directly access instance variables and static variables.

Example:

```java
class Student {

    String name;

    void display() {
        System.out.println(name);
    }
}
```

An object is required to call an instance method.

### 5.4 Static Methods

Static methods belong to the class.

They are declared using the `static` keyword.

Example:

```java
class Calculator {

    static int add(int a, int b) {
        return a + b;
    }
}
```

A static method can be called using the class name:

```java
int result = Calculator.add(10, 20);
```

### Important Difference

| Instance Members | Static Members |
|---|---|
| Belong to objects | Belong to the class |
| Each object has its own instance fields | Static fields are shared |
| Instance methods can access instance and static members directly | Static methods cannot directly access instance members |
| Instance methods require an object reference for normal invocation | Static methods can be called using the class name |

---

## 6. Object Creation in Java

Object creation means creating an instance of a class.

In Java, objects are commonly created using the `new` keyword.

### Three Steps of Object Creation

1. Declaration
2. Instantiation
3. Initialization

### Example

```java
class Student {

    String name;
    int age;
}

public class Main {

    public static void main(String[] args) {

        // Declaration
        Student student1;

        // Instantiation and assignment
        student1 = new Student();

        // Initialization
        student1.name = "Tanisha";
        student1.age = 18;
    }
}
```

### Explanation

**Declaration:**

```java
Student student1;
```

Declares a reference variable capable of referring to a Student object.

**Instantiation:**

```java
new Student();
```

Creates a new Student object.

**Assignment:**

```java
student1 = new Student();
```

Stores the reference to the newly created object in `student1`.

**Initialization:**

```java
student1.name = "Tanisha";
student1.age = 18;
```

Assigns values to the object's instance variables.

---

## 7. Understanding the `new` Keyword

The `new` keyword is used to create objects in Java.

When an expression such as `new Student()` executes:

1. Memory for the object is allocated on the heap.
2. Its instance fields receive default values.
3. Its constructor executes.
4. A reference to the created object is returned.

Example:

```java
Student student1 = new Student();
```

Here:

- `new` requests object creation.
- `Student()` invokes the constructor.
- The resulting reference is assigned to `student1`.

---

## 8. Object Reference Variables

A reference variable stores a reference to an object, not the complete object itself.

Example:

```java
Student student1 = new Student();
```

Here:

- `Student` is the reference type.
- `student1` is the reference variable.
- `new Student()` creates the object.

### Multiple References to the Same Object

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
        System.out.println(student2.name);
    }
}
```

### Expected Output

```text
Rahul
Rahul
```

### Explanation

Both `student1` and `student2` refer to the same object.

Changing the object's name through one reference is visible through the other reference.

**Important:** Assigning one reference variable to another does not create a new object.

---

## 9. Creating Multiple Objects of the Same Class

One class can create multiple independent objects.

Each object has its own instance variables.

Example:

```java
class Student {

    String name;
    int age;
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();
        Student student2 = new Student();

        student1.name = "Tanisha";
        student1.age = 18;

        student2.name = "Rahul";
        student2.age = 20;

        System.out.println(student1.name);
        System.out.println(student2.name);
    }
}
```

### Expected Output

```text
Tanisha
Rahul
```

Both objects have separate instance field values.

---

## 10. Stack and Heap Memory

Java uses different memory areas during program execution.

Two important areas for understanding objects are:

1. Stack
2. Heap

### 10.1 Stack Memory

The Java stack is used for method execution.

It contains stack frames that hold information such as:

- Local primitive variables.
- Local reference variables.
- Method parameters.
- Intermediate execution information.

Each thread has its own Java stack.

### 10.2 Heap Memory

The heap is the runtime memory area from which objects and arrays are allocated.

It is shared among Java threads.

Objects generally remain allocated until they become eligible for garbage collection and are eventually reclaimed.

### Example

```java
class Student {

    String name;
}

public class Main {

    public static void main(String[] args) {

        int age = 18;

        Student student1 = new Student();

        student1.name = "Tanisha";
    }
}
```

### Conceptual Memory Representation

```text
STACK                         HEAP

main()                        Student Object
------------------            ----------------
age = 18                      name = "Tanisha"

student1 -------------------> Student Object
```

### Important Points

- Local variables are associated with method stack frames.
- Objects are allocated on the heap.
- A local reference variable can refer to a heap object.
- Static fields belong to the class and are managed as part of Java's class runtime data.
- Exact JVM memory layout is implementation-dependent.

---

## 11. Default Values of Instance Variables

When an object is created, its instance fields receive default values before the constructor completes.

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
| Reference types | null |

### Example

```java
class Student {

    int age;
    double marks;
    boolean passed;
    String name;
}

public class Main {

    public static void main(String[] args) {

        Student student = new Student();

        System.out.println(student.age);
        System.out.println(student.marks);
        System.out.println(student.passed);
        System.out.println(student.name);
    }
}
```

### Expected Output

```text
0
0.0
false
null
```

**Important:** Local variables do not receive automatic default values. They must be initialized before use.

---

## 12. Local Variables vs Instance Variables

| Local Variables | Instance Variables |
|---|---|
| Declared inside methods, constructors, or blocks | Declared inside a class, outside methods and blocks |
| Have local scope | Belong to an object |
| Must be initialized before use | Receive default values |
| Exist within their applicable execution scope | Exist as part of the object |
| Stored as part of the relevant execution frame when local | Stored as part of the object on the heap |

### Example

```java
class Student {

    int age; // Instance variable

    void display() {

        int marks = 90; // Local variable

        System.out.println(age);
        System.out.println(marks);
    }
}
```

---

## 13. Object State, Behavior, and Identity

Every object can be understood through three characteristics.

### 13.1 State

State represents the data stored in an object's instance variables.

Example:

```java
String name = "Tanisha";
int age = 18;
```

### 13.2 Behavior

Behavior represents the actions an object can perform through its methods.

Example:

```java
void study() {
    System.out.println("Studying Java");
}
```

### 13.3 Identity

Identity distinguishes one object from another.

Two objects can contain identical field values but still be separate objects.

Example:

```java
Student student1 = new Student();
Student student2 = new Student();
```

These are two separate objects even if their data is identical.

---

## 14. Anonymous Objects

An anonymous object is an object created without storing its reference in a named variable.

Example:

```java
class Student {

    void study() {
        System.out.println("Student is studying");
    }
}

public class Main {

    public static void main(String[] args) {

        new Student().study();
    }
}
```

### Expected Output

```text
Student is studying
```

### Important Points

- An anonymous object has no named reference variable.
- It is useful for one-time operations.
- Its reference is not retained in a variable.
- It can become eligible for garbage collection when no reachable references remain.

---

## 15. Objects Without References

An object can become unreachable when no live reference can access it.

Example:

```java
Student student = new Student();

student = null;
```

After assigning `null`, the object previously referenced by `student` may become eligible for garbage collection, provided no other reachable reference points to it.

### Important Points

- Unreachable objects are eligible for garbage collection.
- Garbage collection is automatic.
- We cannot guarantee the exact time when an object will be collected.
- Assigning `null` does not immediately destroy an object.

---

## 16. Introduction to Garbage Collection

Garbage Collection (GC) is Java's automatic memory-management process.

It reclaims heap memory occupied by objects that are no longer reachable from active references and other GC roots.

### Why Is Garbage Collection Needed?

- Reclaims memory occupied by unreachable objects.
- Reduces manual memory-management work.
- Helps prevent many memory-management errors.

### Example

```java
class Student {
}

public class Main {

    public static void main(String[] args) {

        Student student = new Student();

        student = null;

        // The object may now be eligible for garbage collection.
    }
}
```

**Important:** `System.gc()` is only a request to the JVM. It does not guarantee immediate garbage collection.

---

## 17. Object Creation Approaches

Java supports different ways to create objects.

Common approaches include:

1. Using the `new` keyword.
2. Using reflection.
3. Using cloning.
4. Deserialization.

For this topic, focus primarily on the `new` keyword. Reflection, cloning, and deserialization can be studied in their relevant advanced topics.

---

## 18. Important Interview Concepts

### 18.1 Can We Create Multiple Objects From One Class?

Yes. One class can be used to create any number of objects, subject to available memory and other runtime constraints.

### 18.2 Can We Create a Class Without Creating an Object?

Yes. A class can be declared without creating any instance of it.

### 18.3 Can We Create an Object Without a Reference Variable?

Yes. We can create an anonymous object.

Example:

```java
new Student().study();
```

### 18.4 Do All Objects Have Separate Instance Variables?

Yes. Each object has its own instance fields.

Static fields are shared at the class level.

### 18.5 What Happens When Two References Point to the Same Object?

Both references can access and modify the same object.

### 18.6 Is an Object Stored Inside a Reference Variable?

No. A reference variable holds a reference to an object. The object is allocated separately.

### 18.7 Are Objects Created on the Stack or Heap?

In the Java programming model, objects are described as heap-allocated. JVM implementations may optimize allocations through techniques such as escape analysis and scalar replacement.

---

## 19. Common Mistakes

1. Confusing a class with an object.
2. Thinking a reference variable is the object itself.
3. Assuming every object has separate static variables.
4. Assuming local variables receive default values.
5. Thinking assigning `null` immediately destroys an object.
6. Assuming `System.gc()` guarantees garbage collection.
7. Forgetting that multiple references can point to the same object.
8. Assuming creating a reference variable automatically creates an object.

---

## 20. Quick Revision

| Concept | Meaning |
|---|---|
| Class | Blueprint used to define objects |
| Object | Instance of a class |
| State | Data stored in an object |
| Behavior | Actions performed by an object |
| Identity | Distinguishes an object |
| Instance Variable | Variable belonging to an object |
| Static Variable | Variable belonging to a class |
| Instance Method | Method associated with an object |
| Static Method | Method associated with a class |
| Reference Variable | Holds a reference to an object |
| `new` | Commonly used to create objects |
| Heap | Runtime memory area for object allocation |
| Stack | Holds method execution frames |
| Garbage Collection | Reclaims memory occupied by unreachable objects |
| Anonymous Object | Object created without a named reference |

---

## 21. Final Learning Checklist

After completing this topic, you should be able to:

- [ ] Explain OOP and its purpose.
- [ ] Define a class.
- [ ] Define an object.
- [ ] Differentiate between class and object.
- [ ] Create objects using `new`.
- [ ] Explain reference variables.
- [ ] Create multiple objects from one class.
- [ ] Explain instance and static members.
- [ ] Differentiate local and instance variables.
- [ ] Explain default values.
- [ ] Understand basic stack and heap concepts.
- [ ] Explain object state, behavior, and identity.
- [ ] Explain anonymous objects.
- [ ] Understand garbage collection basics.
- [ ] Explain object references in an interview.
