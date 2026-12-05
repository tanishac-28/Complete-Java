# Object Class and Advanced Concepts – Interview Questions

## Basic Level

### 1. What is the Object class in Java?

- The `Object` class is the root class of Java's class hierarchy.
- Every Java class directly or indirectly inherits from it.
- It belongs to the `java.lang` package.

### 2. Why is the Object class important?

- It provides common methods that are available to all Java objects.
- It supports object comparison, string representation, runtime type inspection, and synchronization.

### 3. Which package contains the Object class?

- The `java.lang` package.

### 4. Does every Java class inherit from the Object class?

Yes. Every Java class directly or indirectly inherits from `Object`.

### 5. What happens if a class does not extend another class?

Java implicitly makes it a subclass of `Object`.

### 6. Name some important methods of the Object class.

- `toString()`
- `equals()`
- `hashCode()`
- `getClass()`
- `clone()`
- `wait()`
- `notify()`
- `notifyAll()`

### 7. What is the toString() method?

- It returns a string representation of an object.
- Its return type is `String`.
- It can be overridden to display meaningful object information.

### 8. What happens if we print an object directly?

Java uses the object's `toString()` method.

### 9. What is the default implementation of toString()?

It typically returns the class name, followed by `@` and a hexadecimal hash representation.

### 10. Why do we override toString()?

To display meaningful information about an object instead of the default representation.

### 11. What is the equals() method?

It compares two objects for equality. The default implementation in `Object` compares references.

### 12. What is the return type of equals()?

`boolean`.

### 13. Can we override equals()?

Yes. We can override it to compare object data instead of references.

### 14. What is the difference between == and equals()?

| == | equals() |
|---|---|
| Compares references for objects | Compares logical equality when overridden |
| Cannot be overridden | Can be overridden |
| Also works with primitive values | Used with objects |

### 15. What is the hashCode() method?

It returns an integer hash code for an object.

### 16. What is the return type of hashCode()?

`int`.

### 17. Can two different objects have the same hash code?

Yes. This is called a hash collision.

### 18. What is the getClass() method?

It returns the runtime class of an object as a `Class<?>` object.

### 19. Can we override getClass()?

No. It is a final method.

### 20. What is the clone() method?

It is a method of the Object class used to create a copy of an object.

### 21. What is the Cloneable interface?

- It is a marker interface.
- It belongs to the `java.lang` package.
- It indicates that an object supports cloning through the inherited `Object.clone()` mechanism.

### 22. What happens if we call Object.clone() without implementing Cloneable?

The inherited `Object.clone()` implementation throws `CloneNotSupportedException`.

### 23. What is an anonymous object?

An object created without storing its reference in a named variable.

Example:

```java
new Student().display();
```

### 24. What is an object reference?

A variable that stores a reference to an object.

### 25. What is object type casting?

Converting an object reference from one compatible type to another.

---

## Intermediate Level

### 26. What is the contract between equals() and hashCode()?

- Equal objects must have equal hash codes.
- Objects with equal hash codes are not necessarily equal.
- The hash code should remain consistent while the data used by the method remains unchanged.

### 27. Why should we override hashCode() when overriding equals()?

Because hash-based collections use hash codes to organize and locate objects. If equal objects produce different hash codes, collections such as HashSet and HashMap may behave incorrectly.

### 28. What happens if we override equals() but not hashCode()?

Two logically equal objects may have different hash codes. Hash-based collections may then treat them as separate entries.

### 29. What is a hash collision?

A situation in which two different objects produce the same hash code.

### 30. Does hashCode() return a unique identifier?

No. Multiple objects can have the same hash code.

### 31. What is the difference between shallow copy and deep copy?

| Shallow Copy | Deep Copy |
|---|---|
| Creates a new outer object | Creates a new outer object |
| Copies references as references | Independently copies nested mutable objects |
| Nested mutable objects may be shared | Nested mutable objects are not shared |

### 32. What happens during shallow copying?

A new outer object is created, but reference fields point to the same nested objects as the original.

### 33. What happens during deep copying?

A new outer object and independent copies of relevant nested mutable objects are created.

### 34. Is clone() a shallow copy or deep copy?

The default `Object.clone()` performs a shallow copy.

### 35. Why is Cloneable called a marker interface?

Because it does not contain methods or fields. It marks a class as supporting the inherited cloning mechanism.

### 36. What is the return type of clone()?

`Object`.

### 37. Why do we override clone() as public?

The inherited `Object.clone()` method is protected. Overriding it as public allows callers outside the class to invoke it.

### 38. What is the getClass() method used for?

It identifies the actual runtime class of an object.

### 39. What is the difference between getClass() and instanceof?

- `getClass()` identifies the exact runtime class.
- `instanceof` checks whether an object is an instance of a specified class or interface, including compatible subclasses.

### 40. What is upcasting?

Converting a child class reference into a parent class reference.

### 41. What is downcasting?

Converting a parent class reference into a child class reference using an explicit cast.

### 42. Is upcasting automatic?

Yes, when the types are compatible.

### 43. Is downcasting always safe?

No. If the actual object is not an instance of the target type, Java throws `ClassCastException`.

### 44. How can we avoid ClassCastException?

Use `instanceof` before performing a downcast.

### 45. What is the Comparable interface?

It defines the natural ordering of objects using the `compareTo()` method.

### 46. Which package contains Comparable?

`java.lang`.

### 47. What is the compareTo() method?

It compares the current object with another object and returns:

- Negative value: Current object comes before the other.
- Zero: Both objects are equal in ordering.
- Positive value: Current object comes after the other.

### 48. What is the Comparator interface?

It defines custom ordering of objects using the `compare()` method.

### 49. Which package contains Comparator?

`java.util`.

### 50. What is the difference between Comparable and Comparator?

| Comparable | Comparator |
|---|---|
| Defines natural ordering | Defines custom ordering |
| Uses compareTo() | Uses compare() |
| Implemented by the class being compared | Can be implemented separately |
| Usually one natural ordering | Multiple custom orderings possible |

---

## Advanced Level

### 51. Why is Comparator useful in real-world applications?

It allows the same objects to be sorted using different criteria without modifying their original class.

### 52. Can a class implement both Comparable and Comparator?

Yes. A class can implement both, although they serve different purposes.

### 53. Can we sort objects without implementing Comparable?

Yes. We can provide a Comparator to the sorting operation.

### 54. What is natural ordering?

The default ordering defined by a class through its `Comparable` implementation.

### 55. What is custom ordering?

An alternative ordering defined using `Comparator`.

### 56. What is the finalize() method?

It is a legacy method that was historically intended to run before an object was reclaimed by garbage collection. It is deprecated for removal and should not be used for resource cleanup.

### 57. Is finalize() guaranteed to execute?

No. Its execution is not guaranteed.

### 58. Why should we avoid finalize()?

- Execution timing is unpredictable.
- It can delay garbage collection.
- It can introduce resource-management problems.
- It is deprecated for removal.

### 59. What should we use instead of finalize()?

Use `try-with-resources`, `AutoCloseable`, and explicit resource management.

### 60. What are wait(), notify(), and notifyAll()?

They are methods of the Object class used for inter-thread communication.

- `wait()`: Causes the current thread to wait.
- `notify()`: Wakes one thread waiting on the object's monitor.
- `notifyAll()`: Wakes all threads waiting on the object's monitor.

### 61. Why are wait(), notify(), and notifyAll() defined in Object rather than Thread?

Because every Java object can act as a monitor lock, and thread coordination is associated with that object's monitor.

### 62. Can we call wait() without synchronization?

Not successfully. Calling it without owning the object's monitor causes `IllegalMonitorStateException`.

### 63. What is runtime class information?

Information about the actual class of an object while the program is executing. The `getClass()` method provides access to it.

### 64. What is reflection in Java?

Reflection is a feature that allows a program to inspect and interact with classes, methods, fields, and constructors at runtime.

### 65. What is the relationship between Object and polymorphism?

Since all Java classes inherit from Object, an Object reference can refer to instances of different classes.

---

## Tricky Code-Based Questions

### 66. What is the output?

```java
String s1 = new String("Java");
String s2 = new String("Java");

System.out.println(s1 == s2);
System.out.println(s1.equals(s2));
```

**Answer:**

```text
false
true
```

Explanation:
- `==` compares references.
- `equals()` compares String contents.

### 67. What is the output?

```java
class Student {

    int id = 101;

}

public class Main {

    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = s1;

        System.out.println(s1 == s2);

    }
}
```

**Answer:**

```text
true
```

Explanation:

Both references point to the same object.

### 68. What is the output?

```java
class Student {

    int id = 101;

    @Override
    public String toString() {
        return "Student ID: " + id;
    }
}

public class Main {

    public static void main(String[] args) {

        Student student = new Student();

        System.out.println(student);

    }
}
```

**Answer:**

```text
Student ID: 101
```

### 69. What is the output?

```java
class Student {

    int id;

    Student(int id) {
        this.id = id;
    }
}

public class Main {

    public static void main(String[] args) {

        Student s1 = new Student(101);
        Student s2 = new Student(101);

        System.out.println(s1.equals(s2));

    }
}
```

**Answer:**

```text
false
```

Explanation:

The default `Object.equals()` compares references, not the `id` field.

### 70. What is the output?

```java
class Animal {
}

class Dog extends Animal {
}

public class Main {

    public static void main(String[] args) {

        Animal animal = new Dog();

        System.out.println(animal.getClass().getSimpleName());

    }
}
```

**Answer:**

```text
Dog
```

Explanation:

`getClass()` returns the actual runtime class.

### 71. What happens here?

```java
class Animal {
}

class Dog extends Animal {
}

public class Main {

    public static void main(String[] args) {

        Animal animal = new Animal();

        Dog dog = (Dog) animal;

    }
}
```

**Answer:**

A `ClassCastException` occurs at runtime.

Explanation:

The actual object is an `Animal`, not a `Dog`.

### 72. What is the output?

```java
class Student {

    String name = "Rahul";

}

public class Main {

    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = s1;

        s2.name = "Aman";

        System.out.println(s1.name);

    }
}
```

**Answer:**

```text
Aman
```

Explanation:

Both references point to the same object.

### 73. What is the output?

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

public class Main {

    public static void main(String[] args) {

        Student s1 = new Student(101);
        Student s2 = new Student(101);

        System.out.println(s1.hashCode() == s2.hashCode());

    }
}
```

**Answer:**

```text
true
```

Explanation:

Both objects have the same `id`, and their overridden `hashCode()` methods return the same value.

### 74. What is the output?

```java
class Parent {

    @Override
    public String toString() {
        return "Parent";
    }
}

class Child extends Parent {

}

public class Main {

    public static void main(String[] args) {

        Child child = new Child();

        System.out.println(child);

    }
}
```

**Answer:**

```text
Parent
```

Explanation:

The child inherits the overridden `toString()` method from its parent.

### 75. What is the output?

```java
class Animal {

    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class Main {

    public static void main(String[] args) {

        Object obj = new Dog();

        Animal animal = (Animal) obj;

        animal.sound();

    }
}
```

**Answer:**

```text
Dog barks
```

Explanation:

The reference is converted to `Animal`, but the actual object is `Dog`. Runtime polymorphism executes the overridden method in `Dog`.

---

## FAANG/MAANG-Level Conceptual Questions

### 76. Why must equal objects have the same hash code, but objects with the same hash code do not need to be equal?

Hash-based collections use hash codes to locate possible matches efficiently. Equality checks then distinguish objects that share a hash code. Therefore, equal objects must have the same hash code, but collisions between unequal objects are allowed.

### 77. What happens if a mutable object is used as a HashMap key and its hashCode changes after insertion?

The object may become difficult to find using `get()` or `remove()` because the map placed it in a bucket based on its earlier hash code.

### 78. Why is it dangerous to use mutable fields in equals() and hashCode()?

Changing those fields can change equality and hash-code results while an object is stored in a hash-based collection, causing lookup and removal problems.

### 79. Why is getClass() sometimes preferred over instanceof in equals()?

`getClass()` requires both objects to have exactly the same runtime class. This can avoid certain symmetry and equality-contract problems in inheritance hierarchies. However, the correct choice depends on the equality design.

### 80. Why is composition often preferred over clone() for copying objects?

Copy constructors and factory methods make copying behavior explicit and easier to control. They also allow developers to decide whether nested objects should be shared or independently copied.

---

# Important Interview Revision

| Concept | Key Point |
|---|---|
| Object class | Root of Java class hierarchy |
| toString() | String representation |
| equals() | Logical equality when overridden |
| == | Reference comparison for objects |
| hashCode() | Integer hash value |
| getClass() | Runtime class information |
| clone() | Object copying mechanism |
| Cloneable | Marker interface |
| Shallow copy | Nested references may be shared |
| Deep copy | Nested mutable objects copied independently |
| Comparable | Natural ordering |
| Comparator | Custom ordering |
| finalize() | Deprecated for removal |
| wait()/notify() | Inter-thread communication |

## Final Preparation Checklist

- [ ] Understand the Object class hierarchy.
- [ ] Understand and override `toString()`.
- [ ] Understand and override `equals()`.
- [ ] Differentiate `==` and `equals()`.
- [ ] Understand the `hashCode()` contract.
- [ ] Understand `getClass()`.
- [ ] Understand `clone()` and `Cloneable`.
- [ ] Differentiate shallow copy and deep copy.
- [ ] Understand why `finalize()` should be avoided.
- [ ] Understand `Comparable` and `Comparator`.
- [ ] Practice object type casting.
- [ ] Understand object references and runtime polymorphism.