# Object Class and Advanced Concepts in Java – Complete Theory

## 1. Introduction to the Object Class

- The `Object` class is the root class of the Java class hierarchy.
- Every Java class directly or indirectly inherits from the `Object` class.
- If a class does not explicitly extend another class, it implicitly extends `Object`.
- The `Object` class belongs to the `java.lang` package.
- Java automatically imports the `java.lang` package.

Example:

```java
class Student {

}
```

The above class is equivalent to:

```java
class Student extends Object {

}
```

## 2. Object Class Hierarchy

- Every class in Java ultimately inherits from the `Object` class.
- A child class inherits the methods of its parent class.
- Since `Object` is the root class, its methods are available to all Java objects.

Example:

```java
class Animal {

}

class Dog extends Animal {

}
```

Inheritance hierarchy:

```text
       Object
          |
        Animal
          |
         Dog
```

## 3. Important Methods of the Object Class

The `Object` class provides several important methods.

| Method | Purpose |
|---|---|
| `toString()` | Returns a string representation of an object |
| `equals()` | Compares two objects for equality |
| `hashCode()` | Returns an integer hash code for an object |
| `getClass()` | Returns the runtime class of an object |
| `clone()` | Creates a copy of an object |
| `wait()` | Makes a thread wait |
| `notify()` | Wakes up one waiting thread |
| `notifyAll()` | Wakes up all waiting threads |
| `finalize()` | Legacy cleanup method, deprecated and subject to removal |

## 4. toString() Method

- The `toString()` method returns a string representation of an object.
- It is defined in the `Object` class.
- Its return type is `String`.
- It is commonly overridden to display meaningful object information.

Syntax:

```java
public String toString()
```

Example:

```java
class Student {

    int id = 101;
    String name = "Rahul";

    @Override
    public String toString() {
        return id + " " + name;
    }
}
```

```java
Student student = new Student();

System.out.println(student);
```

Output:

```text
101 Rahul
```

Important Points:

- When an object is passed to `System.out.println()`, Java uses its string representation.
- If `toString()` is not overridden, the inherited implementation typically returns the class name followed by `@` and a hexadecimal hash representation.
- Overriding `toString()` makes debugging and logging easier.

## 5. equals() Method

- The `equals()` method is used to compare two objects for logical equality.
- It is defined in the `Object` class.
- Its return type is `boolean`.
- The default implementation in `Object` compares object references.
- Classes can override it to compare object data.

Syntax:

```java
public boolean equals(Object obj)
```

Example:

```java
class Student {

    int id;

    Student(int id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Student)) {
            return false;
        }

        Student other = (Student) obj;

        return this.id == other.id;
    }
}
```

```java
Student s1 = new Student(101);
Student s2 = new Student(101);

System.out.println(s1.equals(s2));
```

Output:

```text
true
```

Important Points:

- `equals()` can compare object data when overridden.
- The default implementation checks reference identity.
- The method should follow the equals contract.

## 6. == Operator vs equals() Method

Both can be used when comparing objects, but they have different purposes.

| == Operator | equals() Method |
|---|---|
| Compares object references | Compares logical equality when overridden |
| Checks whether references point to the same object | Can check whether object data is equal |
| Cannot be overridden | Can be overridden |
| Works with primitive values and references | Used with objects |

Example:

```java
String s1 = new String("Java");
String s2 = new String("Java");

System.out.println(s1 == s2);
System.out.println(s1.equals(s2));
```

Output:

```text
false
true
```

Explanation:

- `s1 == s2` returns `false` because they refer to different objects.
- `s1.equals(s2)` returns `true` because their string contents are equal.

## 7. hashCode() Method

- The `hashCode()` method returns an integer value called a hash code.
- It is defined in the `Object` class.
- It is commonly used by hash-based collections such as `HashMap` and `HashSet`.
- Its return type is `int`.

Syntax:

```java
public int hashCode()
```

Example:

```java
class Student {

    int id;

    Student(int id) {
        this.id = id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
```

```java
Student student = new Student(101);

System.out.println(student.hashCode());
```

Output:

```text
101
```

Important Points:

- Equal objects must have equal hash codes.
- Different objects can have the same hash code.
- A hash code is not a unique object ID.
- Overriding `equals()` generally requires overriding `hashCode()` too.

## 8. equals() and hashCode() Contract

Java defines an important relationship between `equals()` and `hashCode()`.

Rules:

1. If two objects are equal according to `equals()`, they must have the same hash code.
2. If two objects have the same hash code, they are not necessarily equal.
3. If object data used in equality comparison changes, its hash code may also change.
4. The hash code should remain consistent while the relevant data remains unchanged during program execution.

Example:

```java
class Student {

    int id;

    Student(int id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Student)) {
            return false;
        }

        Student other = (Student) obj;

        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
```

## 9. getClass() Method

- The `getClass()` method returns the runtime class of an object.
- It is defined in the `Object` class.
- It returns a `Class<?>` object.
- It is a final method, so it cannot be overridden.

Syntax:

```java
public final Class<?> getClass()
```

Example:

```java
class Student {

}

Student student = new Student();

System.out.println(student.getClass().getName());
```

Output:

```text
Student
```

Important Points:

- It helps identify an object's actual runtime class.
- It is useful in reflection and runtime type inspection.
- It cannot be overridden.

## 10. clone() Method

- The `clone()` method is used to create a copy of an object.
- It is defined in the `Object` class.
- Its return type is `Object`.
- A class generally needs to implement the `Cloneable` marker interface to allow cloning through the inherited `Object.clone()` implementation.
- Without `Cloneable`, calling the inherited `clone()` method throws `CloneNotSupportedException`.

Syntax:

```java
protected Object clone() throws CloneNotSupportedException
```

Example:

```java
class Student implements Cloneable {

    int id = 101;

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
```

```java
Student s1 = new Student();

Student s2 = (Student) s1.clone();
```

Important Points:

- `clone()` creates a separate object.
- The default cloning mechanism performs a shallow copy.
- It does not automatically create independent copies of referenced mutable objects.
- The method is often avoided in modern Java in favor of copy constructors or factory methods.

## 11. Shallow Copy vs Deep Copy

### Shallow Copy

- A shallow copy creates a new outer object.
- Primitive fields are copied by value.
- Reference fields are copied as references.
- Both objects can share the same referenced mutable object.

### Deep Copy

- A deep copy creates a new outer object and independent copies of relevant nested mutable objects.
- Changes to copied nested objects do not affect the original nested objects.

Comparison:

| Shallow Copy | Deep Copy |
|---|---|
| Creates a new outer object | Creates a new outer object |
| Copies references as references | Copies nested objects independently |
| Nested mutable objects may be shared | Nested mutable objects are not shared |
| Usually simpler and faster | Requires more copying logic |

## 12. finalize() Method

- The `finalize()` method was historically intended to run before an object was reclaimed by the garbage collector.
- It was unreliable for resource cleanup.
- Its execution time was not guaranteed.
- It is deprecated for removal in modern Java.
- It should not be used for resource management.

Syntax:

```java
protected void finalize() throws Throwable
```

Important Points:

- Do not depend on `finalize()` being called.
- Prefer `try-with-resources` and explicit resource closing.
- Garbage collection timing is not guaranteed.

## 13. Object Comparison

- Object comparison means checking or ordering objects based on their data.
- Java provides `Comparable` and `Comparator` for object ordering.
- These interfaces are commonly used when sorting collections of custom objects.

Example:

```java
class Student {

    int marks;

    Student(int marks) {
        this.marks = marks;
    }
}
```

We can compare students using their marks through `Comparable` or `Comparator`.

## 14. Comparable Interface

- `Comparable` is used to define the natural ordering of objects.
- It belongs to the `java.lang` package.
- A class implements `Comparable` and overrides `compareTo()`.

Syntax:

```java
public interface Comparable<T> {
    int compareTo(T obj);
}
```

Example:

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

Important Points:

- `compareTo()` returns a negative value if the current object comes before the other object.
- It returns zero if both objects are equal in ordering.
- It returns a positive value if the current object comes after the other object.
- It is commonly used for natural sorting.

## 15. Comparator Interface

- `Comparator` is used to define custom ordering of objects.
- It belongs to the `java.util` package.
- It allows sorting objects using different criteria without changing the original class.

Syntax:

```java
public interface Comparator<T> {
    int compare(T obj1, T obj2);
}
```

Example:

```java
import java.util.Comparator;

class Student {

    int marks;

    Student(int marks) {
        this.marks = marks;
    }
}

class MarksComparator implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        return Integer.compare(s1.marks, s2.marks);
    }
}
```

Important Points:

- `Comparator` supports multiple sorting strategies.
- It does not require the compared class to implement `Comparable`.
- It is commonly used with sorting methods and collections.

## 16. Natural Ordering vs Custom Ordering

| Natural Ordering | Custom Ordering |
|---|---|
| Defined using `Comparable` | Defined using `Comparator` |
| Implemented inside the class | Can be implemented outside the class |
| Uses `compareTo()` | Uses `compare()` |
| Usually provides one default ordering | Can provide multiple ordering strategies |

Example:

- Natural ordering: Sort students by roll number.
- Custom ordering: Sort students by marks, name, or age.

## 17. Anonymous Objects

- An anonymous object is an object created without storing its reference in a variable.
- It is generally used when an object is needed only once.
- It is created using the `new` keyword.

Example:

```java
class Student {

    void display() {
        System.out.println("Student details.");
    }
}
```

```java
new Student().display();
```

Output:

```text
Student details.
```

Important Points:

- Anonymous objects do not have a named reference variable.
- They are useful for one-time method calls.
- They can be used with constructors and methods.

## 18. Object References

- An object reference stores a reference to an object.
- It does not contain the entire object itself.
- Multiple reference variables can point to the same object.
- Changes made through one reference can be visible through another reference.

Example:

```java
class Student {

    String name = "Rahul";
}
```

```java
Student s1 = new Student();

Student s2 = s1;

s2.name = "Aman";

System.out.println(s1.name);
```

Output:

```text
Aman
```

Explanation:

- Both `s1` and `s2` refer to the same object.
- Updating the object through `s2` is visible through `s1`.

## 19. Object Type Casting

- Object type casting means converting an object reference from one type to another compatible type.
- It is commonly used with inheritance and polymorphism.

### Upcasting

- Converting a child class reference into a parent class reference.
- It happens implicitly.
- It is generally safe.

Example:

```java
class Animal {

}

class Dog extends Animal {

}

Animal animal = new Dog();
```

### Downcasting

- Converting a parent class reference back into a child class reference.
- It requires an explicit cast.
- It is safe only when the referenced object is actually an instance of the target child class.

Example:

```java
Animal animal = new Dog();

Dog dog = (Dog) animal;
```

Use `instanceof` when you need to check the object's type before downcasting.

## 20. Object Class and Polymorphism

- Since every Java class inherits from `Object`, an `Object` reference can refer to objects of different classes.
- This allows different objects to be handled through a common parent type.
- The actual overridden instance method is selected at runtime.

Example:

```java
class Animal {

    void sound() {
        System.out.println("Animal makes a sound.");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks.");
    }
}
```

```java
Object obj = new Dog();

Animal animal = (Animal) obj;

animal.sound();
```

Output:

```text
Dog barks.
```

## 21. Real-World Applications of Object Class Methods

### toString()

- Displaying object details in logs.
- Debugging application data.
- Generating readable object representations.

### equals()

- Checking whether two student records contain the same logical data.
- Comparing product or employee records.
- Avoiding duplicate logical entries.

### hashCode()

- Supporting efficient lookup in `HashMap`.
- Managing unique logical entries in `HashSet`.
- Supporting hash-based data structures.

### getClass()

- Identifying an object's runtime class.
- Supporting reflection-based frameworks.
- Inspecting object types.

### Comparable and Comparator

- Sorting employees by salary.
- Sorting students by marks.
- Sorting products by price.

## 22. Important Best Practices

1. Override `toString()` when meaningful object information is needed.
2. Override `equals()` when logical equality is required.
3. Whenever you override `equals()`, also override `hashCode()`.
4. Do not assume different objects always have different hash codes.
5. Use `getClass()` when exact runtime class information is required.
6. Prefer copy constructors or factory methods over `clone()` in modern code.
7. Avoid using the deprecated `finalize()` method.
8. Use `Comparable` for natural ordering.
9. Use `Comparator` for custom ordering.
10. Use `instanceof` before unsafe downcasting.

---

# Conclusion

The `Object` class is the foundation of Java's class hierarchy.

Understanding its methods helps developers work with object equality, object representation, hash-based collections, runtime type information, copying, and object comparison.

These concepts are important for Java development, collections, backend programming, and technical interviews.