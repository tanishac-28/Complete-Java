# Polymorphism in Java – Interview Questions and Answers

# 1. Basic Level Questions

### Q1. What is Polymorphism in Java?

Polymorphism is one of the four fundamental pillars of OOP.

It means one name, many forms. It allows the same method or reference to exhibit different behaviors depending on the situation.

### Q2. What are the types of Polymorphism in Java?

Java supports two main types:

1. Compile-Time Polymorphism
2. Runtime Polymorphism

### Q3. What is Compile-Time Polymorphism?

Compile-time polymorphism is achieved through method overloading.

The compiler determines which overloaded method should execute based on the arguments.

### Q4. What is Runtime Polymorphism?

Runtime polymorphism is achieved through method overriding.

The JVM determines which overridden instance method executes based on the actual object.

### Q5. What is Method Overloading?

Method overloading means defining multiple methods with the same name but different parameter lists.

### Q6. What is Method Overriding?

Method overriding occurs when a child class provides its own implementation of an inherited instance method.

### Q7. What is the difference between Overloading and Overriding?

| Method Overloading | Method Overriding |
|---|---|
| Same method name | Same method signature |
| Different parameters | Same parameters |
| Compile-time polymorphism | Runtime polymorphism |
| Inheritance is not required | Inheritance or interface implementation is required |
| Return type alone cannot distinguish methods | Same or covariant return type |

### Q8. Can we overload the main() method?

Yes. Java allows overloading the main() method.

However, the JVM starts execution using the standard entry-point signature:

```java
public static void main(String[] args)
```

### Q9. Can we override the main() method?

No. The main() method is static.

A static method cannot be overridden. It can only be hidden.

### Q10. Can we overload a method by changing only its return type?

No.

Changing only the return type does not create a different method signature.

### Q11. Can static methods be overloaded?

Yes. Static methods can be overloaded by changing their parameter lists.

### Q12. Can constructors be overloaded?

Yes. A class can have multiple constructors with different parameter lists.

### Q13. Can constructors be overridden?

No. Constructors are not inherited, so they cannot be overridden.

### Q14. What is Dynamic Method Dispatch?

Dynamic Method Dispatch is the mechanism through which an overridden instance method is selected at runtime based on the actual object.

### Q15. What is Early Binding?

Early binding means method selection happens at compile time.

Method overloading is an example.

### Q16. What is Late Binding?

Late binding means the overridden instance method is selected at runtime.

Method overriding is an example.

---

# 2. Intermediate Level Questions

### Q17. Can we override a private method?

No.

Private methods are not inherited by child classes, so they cannot be overridden.

### Q18. Can we override a final method?

No.

A final method cannot be overridden.

### Q19. Can we override a static method?

No.

Static methods belong to classes. When a child class declares a static method with the same signature, it is called method hiding.

### Q20. What is Static Method Hiding?

Static method hiding occurs when a child class defines a static method with the same signature as an inherited static method.

The method call is resolved using the reference type.

### Q21. Can we reduce the visibility of an overridden method?

No.

An overriding method cannot have more restrictive access than the overridden method.

For example, a public method cannot be overridden as protected or private.

### Q22. Can we increase the visibility of an overridden method?

Yes.

A protected method can be overridden as public.

A package-private method can also be overridden with protected or public access when the overriding declaration is valid.

### Q23. What is Covariant Return Type?

A covariant return type allows an overriding method to return a more specific reference type than the parent method.

### Q24. Can we overload methods using different parameter orders?

Yes.

```java
void display(int number, String name) {
}

void display(String name, int number) {
}
```

These are valid overloaded methods.

### Q25. Can we overload methods using arrays?

Yes.

Methods can be overloaded using different array parameter types or other distinct parameter lists.

### Q26. What is Varargs in Java?

Varargs allows a method to accept a variable number of arguments.

Syntax:

```java
void display(int... numbers) {
}
```

### Q27. Can a method contain multiple Varargs parameters?

No.

A method can have only one varargs parameter, and it must be the last parameter.

### Q28. Can we overload a method using Varargs?

Yes.

However, overloaded methods involving varargs can sometimes create ambiguity.

### Q29. What is Type Promotion in Method Overloading?

Type promotion means Java automatically converts a smaller compatible primitive type into a larger primitive type when an exact applicable overload is unavailable.

Example:

```java
void display(int value) {
}

void display(double value) {
}
```

A char argument can be promoted to int.

### Q30. What happens when null is passed to overloaded methods?

Java selects the most specific applicable reference-type overload.

If two overloads are unrelated, the call becomes ambiguous.

### Q31. What is Upcasting?

Upcasting means assigning a child class object to a parent class reference.

It happens implicitly.

```java
Animal animal = new Dog();
```

### Q32. What is Downcasting?

Downcasting means converting a parent class reference back to a child class reference.

It requires an explicit cast.

```java
Dog dog = (Dog) animal;
```

The actual object must be compatible with the target type.

### Q33. What happens if we perform an invalid Downcasting?

Java throws ClassCastException at runtime.

### Q34. Can a Parent reference access Child-specific methods?

No.

A parent reference can directly access only members available through its declared reference type.

### Q35. Which method executes when a Parent reference points to a Child object?

The child's overridden instance method executes.

This is runtime polymorphism.

---

# 3. Tricky Output-Based Questions

### Q36. What is the output?

```java
class Parent {

    void show() {
        System.out.println("Parent");
    }
}

class Child extends Parent {

    @Override
    void show() {
        System.out.println("Child");
    }
}

public class Main {

    public static void main(String[] args) {

        Parent reference = new Child();

        reference.show();
    }
}
```

**Answer:**

```text
Child
```

**Explanation:**

The actual object is Child, so the overridden Child method executes.

### Q37. What is the output?

```java
class Parent {

    static void show() {
        System.out.println("Parent");
    }
}

class Child extends Parent {

    static void show() {
        System.out.println("Child");
    }
}

public class Main {

    public static void main(String[] args) {

        Parent reference = new Child();

        reference.show();
    }
}
```

**Answer:**

```text
Parent
```

**Explanation:**

Static methods are hidden, not overridden. The reference type determines the method call.

### Q38. What is the output?

```java
class Parent {

    String name = "Parent";
}

class Child extends Parent {

    String name = "Child";
}

public class Main {

    public static void main(String[] args) {

        Parent reference = new Child();

        System.out.println(reference.name);
    }
}
```

**Answer:**

```text
Parent
```

**Explanation:**

Field access depends on the reference type.

### Q39. What is the output?

```java
class Calculator {

    void add(int a, int b) {
        System.out.println("Integer method");
    }

    void add(double a, double b) {
        System.out.println("Double method");
    }
}

public class Main {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        calculator.add(10, 20);
    }
}
```

**Answer:**

```text
Integer method
```

**Explanation:**

The compiler selects the exact matching int overload.

### Q40. What is the output?

```java
class Display {

    void show(long value) {
        System.out.println("Long");
    }

    void show(double value) {
        System.out.println("Double");
    }
}

public class Main {

    public static void main(String[] args) {

        Display display = new Display();

        display.show(10);
    }
}
```

**Answer:**

```text
Long
```

**Explanation:**

An int can be widened to long or double. Java chooses the more specific applicable widening conversion, long.

### Q41. What happens here?

```java
class Display {

    void show(String value) {
        System.out.println("String");
    }

    void show(StringBuilder value) {
        System.out.println("StringBuilder");
    }
}

public class Main {

    public static void main(String[] args) {

        Display display = new Display();

        display.show(null);
    }
}
```

**Answer:**

Compilation error due to ambiguity.

**Explanation:**

String and StringBuilder are unrelated reference types. Neither overload is more specific.

### Q42. What is the output?

```java
class Parent {

    void show() {
        System.out.println("Parent");
    }
}

class Child extends Parent {

    void display() {
        System.out.println("Child");
    }
}

public class Main {

    public static void main(String[] args) {

        Parent reference = new Child();

        reference.show();
    }
}
```

**Answer:**

```text
Parent
```

**Explanation:**

The Child class inherits show() without overriding it.

### Q43. What happens here?

```java
class Parent {
}

class Child extends Parent {
}

public class Main {

    public static void main(String[] args) {

        Parent reference = new Parent();

        Child child = (Child) reference;
    }
}
```

**Answer:**

ClassCastException at runtime.

**Explanation:**

The actual object is Parent, not Child.

### Q44. What is the output?

```java
class Parent {

    void display() {
        System.out.println("Parent");
    }
}

class Child extends Parent {

    @Override
    void display() {
        System.out.println("Child");
    }
}

public class Main {

    public static void main(String[] args) {

        Parent reference = new Child();

        reference.display();
        reference.display();
    }
}
```

**Answer:**

```text
Child
Child
```

**Explanation:**

Both calls invoke the overridden method of the actual Child object.

### Q45. What is the output?

```java
class Calculator {

    void show(int value) {
        System.out.println("Integer");
    }

    void show(double value) {
        System.out.println("Double");
    }
}

public class Main {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        calculator.show('A');
    }
}
```

**Answer:**

```text
Integer
```

**Explanation:**

A char can be widened to int. The int overload is preferred over double.

### Q46. What is the output?

```java
class Parent {

    Parent() {
        show();
    }

    void show() {
        System.out.println("Parent");
    }
}

class Child extends Parent {

    int number = 100;

    @Override
    void show() {
        System.out.println(number);
    }
}

public class Main {

    public static void main(String[] args) {

        Child child = new Child();
    }
}
```

**Answer:**

```text
0
```

**Explanation:**

The Parent constructor calls an overridable instance method.

Dynamic dispatch invokes Child's show() method before Child's instance field initializer runs.

At that point, number still has its default int value, 0.

This is one reason calling overridable methods from constructors is dangerous.

---

# 4. Advanced Level Questions

### Q47. Why is Runtime Polymorphism not supported by Fields?

Fields are resolved using the reference type rather than the actual object type.

Unlike overridden instance methods, fields do not participate in dynamic method dispatch.

### Q48. Why are Static Methods not Overridden?

Static methods belong to classes rather than individual objects.

Their selection is based on the reference or class type, not the runtime object.

### Q49. Can We Achieve Runtime Polymorphism Without Inheritance?

Yes, through interface implementation.

Different classes can implement the same interface and provide their own implementations.

### Q50. Can We Override a Method with a Different Return Type?

Only if the return type is the same or covariant.

For reference types, the overriding method can return a subtype of the parent's declared return type.

### Q51. What is the Difference Between Method Overloading and Constructor Overloading?

Method overloading applies to regular methods.

Constructor overloading allows multiple constructors with different parameter lists.

Neither requires changing only the return type because constructors do not have return types.

### Q52. What is the Difference Between Reference Type and Object Type?

Reference type is the declared type of a variable.

Object type is the actual runtime class of the object.

Example:

```java
Animal animal = new Dog();
```

- Reference type: Animal
- Object type: Dog

### Q53. What is the Role of JVM in Runtime Polymorphism?

The JVM performs dynamic method lookup to select the appropriate overridden instance method based on the actual object's class.

### Q54. Can We Override a Method That Throws a Checked Exception?

Yes, but the overriding method cannot declare broader checked exceptions than permitted by the parent method.

It may declare narrower checked exceptions or no checked exceptions.

### Q55. Can We Override a Method with a More Specific Access Modifier?

Yes, provided the access level is not reduced.

For example, protected can be overridden as public.

### Q56. What is the Difference Between Abstract Class Polymorphism and Interface Polymorphism?

Both support runtime polymorphism.

Abstract classes can contain state, constructors, and concrete methods.

Interfaces define contracts and support multiple interface implementation by a class.

### Q57. Why is Polymorphism Important in Spring Boot?

Spring Boot frequently uses interfaces and dependency injection.

A service can depend on an interface instead of a specific implementation.

This makes it easier to replace implementations, test components, and maintain loosely coupled applications.

### Q58. How Does Polymorphism Help in Software Design?

It allows code to depend on common abstractions rather than specific implementations.

This improves extensibility, flexibility, and maintainability.

### Q59. What is the Difference Between Compile-Time Binding and Runtime Binding?

Compile-time binding selects a method during compilation.

Runtime binding selects an overridden instance method during execution.

### Q60. Can We Override a Method Declared in an Interface?

Yes.

An implementing class provides an implementation of an interface's abstract method.

The implementation can participate in runtime polymorphism.

### Q61. Can an Abstract Class Reference Point to a Child Object?

Yes.

```java
abstract class Animal {
    abstract void sound();
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks.");
    }
}
```

```java
Animal animal = new Dog();

animal.sound();
```

### Q62. What is the Difference Between Overriding and Hiding?

Overriding applies to instance methods and supports runtime polymorphism.

Hiding applies to static methods and is resolved using the reference or class type.

### Q63. Why Should We Prefer Interface-Based Polymorphism in Large Applications?

It reduces dependency on concrete implementations.

Different implementations can be introduced without changing the code that depends on the interface.

### Q64. What is the Difference Between Polymorphism and Abstraction?

Polymorphism allows one common reference or method name to represent different behaviors.

Abstraction hides implementation details and exposes essential functionality.

They often work together.

---

# 5. MAANG-Level Conceptual Questions

### Q65. How Does Java Decide Which Overloaded Method to Execute?

The compiler selects the most specific applicable overload based on the compile-time types of the arguments.

Runtime object types do not determine overloaded method selection.

### Q66. How Does Java Decide Which Overridden Method to Execute?

The JVM uses the actual runtime object's class to resolve the overridden instance method.

### Q67. Can Overloading and Overriding Exist in the Same Class Hierarchy?

Yes.

A class hierarchy can contain overloaded methods as well as overridden methods.

### Q68. What Happens When a Child Class Overloads Instead of Overrides a Parent Method?

The child declares a separate overload.

The parent method remains inherited and available if it is accessible.

The child method does not replace the parent method unless it has a valid overriding signature.

### Q69. Why Does Java Not Support Runtime Polymorphism for Instance Variables?

Java resolves field access using the declared reference type.

Fields are not dynamically dispatched like overridden instance methods.

### Q70. Why Can Calling an Overridden Method from a Constructor Be Dangerous?

The child implementation may execute before the child's initialization is complete.

It can observe default field values or partially initialized state.

### Q71. What Is the Difference Between Dynamic Dispatch and Dynamic Binding?

Dynamic binding is the general concept of resolving a method implementation at runtime.

Dynamic method dispatch is the Java mechanism that selects an overridden instance method based on the actual object.

### Q72. How Does Polymorphism Support the Open/Closed Principle?

Code can be extended with new implementations of an abstraction without modifying existing code that depends on that abstraction.

### Q73. How Would You Design a Payment System Using Polymorphism?

Define a Payment interface with a common payment operation.

Implement it using UPI, Credit Card, and Net Banking classes.

The application can process payments through the common interface without depending on a specific implementation.

### Q74. How Would You Test Multiple Implementations of the Same Interface?

Write tests against the interface contract and run them against each implementation.

Use dependency injection or test doubles where appropriate.

### Q75. What Are the Most Important Polymorphism Concepts for Backend Interviews?

Focus on:

- Method overloading and overriding
- Compile-time and runtime binding
- Reference type vs actual object type
- Dynamic method dispatch
- Interface-based design
- Abstract classes
- Static method hiding
- Covariant return types
- Constructor dispatch pitfalls
- Real-world service design

---

# 6. Final Interview Preparation Checklist

- [ ] Explain polymorphism in simple terms.
- [ ] Differentiate compile-time and runtime polymorphism.
- [ ] Explain method overloading.
- [ ] Explain method overriding.
- [ ] Understand type promotion.
- [ ] Understand varargs.
- [ ] Identify overloading ambiguity.
- [ ] Explain dynamic method dispatch.
- [ ] Understand upcasting and downcasting.
- [ ] Explain static method hiding.
- [ ] Understand covariant return types.
- [ ] Explain polymorphism with abstract classes.
- [ ] Explain polymorphism with interfaces.
- [ ] Analyze tricky output-based programs.
- [ ] Design a real-world system using polymorphism.

**Total: 75 Interview Questions**