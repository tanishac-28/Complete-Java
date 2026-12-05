# Inheritance in Java – Interview Questions

## 1. Basic Level Questions

### Q1. What is inheritance in Java?

Inheritance is an OOP mechanism through which one class acquires accessible properties and methods of another class.

It promotes code reusability and supports method overriding.

### Q2. What are the advantages of inheritance?

- Code reusability
- Reduced code duplication
- Method overriding
- Runtime polymorphism
- Better code organization
- Easier extensibility

### Q3. What is a parent class?

A parent class is the class whose accessible members are inherited by another class.

It is also called a superclass or base class.

### Q4. What is a child class?

A child class is a class that inherits accessible members from another class.

It is also called a subclass or derived class.

### Q5. Which keyword is used for inheritance in Java?

The `extends` keyword is used for class inheritance.

### Q6. What are the types of inheritance?

The commonly discussed types are:

1. Single inheritance
2. Multilevel inheritance
3. Hierarchical inheritance
4. Multiple inheritance
5. Hybrid inheritance

Java supports single, multilevel and hierarchical inheritance through classes.

### Q7. Does Java support multiple inheritance?

Java does not support multiple inheritance through classes.

However, a class can implement multiple interfaces.

### Q8. What is single inheritance?

When one child class inherits from one parent class, it is called single inheritance.

### Q9. What is multilevel inheritance?

When a class inherits from another child class, forming an inheritance chain, it is called multilevel inheritance.

### Q10. What is hierarchical inheritance?

When multiple child classes inherit from the same parent class, it is called hierarchical inheritance.

### Q11. What is hybrid inheritance?

Hybrid inheritance is a combination of two or more inheritance types.

Java can implement certain hybrid structures using interfaces.

### Q12. Are constructors inherited in Java?

No. Constructors are not inherited.

However, a child constructor invokes a parent constructor during object initialization.

### Q13. What is the IS-A relationship?

The IS-A relationship represents inheritance.

Example: A Dog IS-A Animal.

### Q14. What is the purpose of the `super` keyword?

The `super` keyword is used to:

- Access parent class variables.
- Call parent class methods.
- Invoke parent class constructors.

### Q15. Can a child class access private members of its parent?

A child class cannot directly access private members of its parent.

It can access the parent's private data indirectly through accessible public or protected methods.

---

## 2. Intermediate Level Questions

### Q16. What happens when a child class object is created?

The parent class constructor executes before the child class constructor.

This initializes the parent portion of the object before the child-specific initialization.

### Q17. What is constructor chaining?

Constructor chaining means invoking one constructor from another constructor.

In inheritance, `super()` invokes the immediate parent constructor.

### Q18. What is the difference between `this()` and `super()`?

| this() | super() |
|---|---|
| Calls another constructor of the same class | Calls a constructor of the immediate parent class |
| Used for same-class constructor chaining | Used for parent-class constructor chaining |
| Must be the first statement | Must be the first statement |

Both cannot be used as explicit constructor invocations in the same constructor.

### Q19. What is method overriding?

Method overriding occurs when a child class provides its own implementation of an inherited instance method with a compatible signature.

### Q20. What is the purpose of the `@Override` annotation?

It tells the compiler that a method is intended to override a parent method.

It helps detect mistakes in method signatures.

### Q21. What are the rules of method overriding?

- The method name and parameter list must match.
- The return type must be identical or covariant.
- Visibility cannot be reduced.
- Static methods are hidden, not overridden.
- Private methods cannot be overridden.
- Final methods cannot be overridden.
- Constructors cannot be overridden.

### Q22. Can we override a static method?

No. Static methods are hidden, not overridden.

### Q23. Can we override a private method?

No. Private methods are not inherited as accessible methods and cannot be overridden.

### Q24. Can we override a final method?

No. A final method cannot be overridden.

### Q25. Can we override a constructor?

No. Constructors cannot be overridden because they are not inherited.

### Q26. What is runtime polymorphism?

Runtime polymorphism occurs when an overridden method is selected at runtime based on the actual object.

### Q27. What is dynamic method dispatch?

Dynamic method dispatch is the mechanism through which Java selects an overridden instance method at runtime.

### Q28. What is upcasting?

Upcasting means assigning a child class object to a parent class reference.

It can happen implicitly.

### Q29. What is downcasting?

Downcasting means converting a parent class reference into a child class reference.

It requires an explicit cast and can fail at runtime.

### Q30. What is the difference between upcasting and downcasting?

| Upcasting | Downcasting |
|---|---|
| Child to parent reference | Parent to child reference |
| Usually implicit | Explicit cast required |
| Generally safe | Can throw ClassCastException |
| Restricts directly accessible members to the reference type | Exposes child-specific members after a successful cast |

### Q31. What is the `instanceof` operator?

It checks whether an object is compatible with a particular class or interface type.

It returns a boolean value.

### Q32. What happens if an invalid downcast is performed?

Java throws `ClassCastException` at runtime.

### Q33. Can a child class have its own constructor?

Yes. A child class can define its own constructors.

### Q34. Can a child class call a parameterized parent constructor?

Yes. It can use `super(arguments)`.

### Q35. Can an abstract class be inherited?

Yes. An abstract class can be extended by another class.

A concrete child class must implement all inherited abstract methods unless it is also abstract.

---

## 3. Tricky Output-Based Questions

### Q36. What is the output?

```java
class Parent {

    void display() {
        System.out.println("Parent");
    }
}

class Child extends Parent {

    void show() {
        System.out.println("Child");
    }
}

public class Main {

    public static void main(String[] args) {

        Child obj = new Child();

        obj.display();
        obj.show();
    }
}
```

**Answer:**

```text
Parent
Child
```

**Explanation:** The child object can access both its own method and the inherited parent method.

### Q37. What is the output?

```java
class Parent {

    Parent() {
        System.out.println("Parent Constructor");
    }
}

class Child extends Parent {

    Child() {
        System.out.println("Child Constructor");
    }
}

public class Main {

    public static void main(String[] args) {

        new Child();
    }
}
```

**Answer:**

```text
Parent Constructor
Child Constructor
```

**Explanation:** The parent constructor executes first.

### Q38. What is the output?

```java
class Parent {

    int value = 10;
}

class Child extends Parent {

    int value = 20;

    void display() {

        System.out.println(value);
        System.out.println(super.value);
    }
}

public class Main {

    public static void main(String[] args) {

        new Child().display();
    }
}
```

**Answer:**

```text
20
10
```

**Explanation:** `value` accesses the child variable, while `super.value` accesses the parent variable.

### Q39. What is the output?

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

        Parent obj = new Child();

        obj.show();
    }
}
```

**Answer:**

```text
Child
```

**Explanation:** The actual object is Child, so the overridden Child method executes.

### Q40. What is the output?

```java
class Parent {

    static void display() {
        System.out.println("Parent");
    }
}

class Child extends Parent {

    static void display() {
        System.out.println("Child");
    }
}

public class Main {

    public static void main(String[] args) {

        Parent obj = new Child();

        obj.display();
    }
}
```

**Answer:**

```text
Parent
```

**Explanation:** Static methods are hidden, not overridden. The method is selected using the reference type.

### Q41. What is the output?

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

        Parent obj = new Child();

        ((Child) obj).display();
    }
}
```

**Answer:**

```text
Child
```

**Explanation:** The cast succeeds because the actual object is a Child.

### Q42. What happens here?

```java
class Parent {
}

class Child extends Parent {
}

public class Main {

    public static void main(String[] args) {

        Parent obj = new Parent();

        Child child = (Child) obj;
    }
}
```

**Answer:**

Runtime exception: `ClassCastException`.

**Explanation:** The actual object is Parent, not Child.

### Q43. What is the output?

```java
class Parent {

    Parent() {
        System.out.println("A");
    }
}

class Child extends Parent {

    Child() {
        System.out.println("B");
    }
}

class GrandChild extends Child {

    GrandChild() {
        System.out.println("C");
    }
}

public class Main {

    public static void main(String[] args) {

        new GrandChild();
    }
}
```

**Answer:**

```text
A
B
C
```

**Explanation:** Constructors execute from the topmost parent to the most-derived child.

### Q44. What is the output?

```java
class Parent {

    void show() {
        System.out.println("Parent");
    }
}

class Child extends Parent {

    @Override
    void show() {
        super.show();
        System.out.println("Child");
    }
}

public class Main {

    public static void main(String[] args) {

        new Child().show();
    }
}
```

**Answer:**

```text
Parent
Child
```

**Explanation:** `super.show()` invokes the parent implementation before the child prints its own message.

### Q45. What is the output?

```java
class Parent {

    int number = 10;

    void display() {
        System.out.println(number);
    }
}

class Child extends Parent {

    int number = 20;
}

public class Main {

    public static void main(String[] args) {

        Parent obj = new Child();

        System.out.println(obj.number);
        obj.display();
    }
}
```

**Answer:**

```text
10
10
```

**Explanation:** Fields are resolved using the reference type. The inherited `display()` method accesses the Parent field.

---

## 4. Advanced Level Questions

### Q46. What is the difference between method overriding and method overloading?

| Method Overriding | Method Overloading |
|---|---|
| Requires inheritance for the usual parent-child form | Can occur in the same class |
| Same method signature | Different parameter lists |
| Runtime polymorphism | Compile-time overload resolution |
| Compatible return type required | Return type alone cannot distinguish overloads |

### Q47. What is the difference between inheritance and composition?

Inheritance represents an IS-A relationship.

Composition represents a HAS-A relationship.

Example:

- Dog IS-A Animal.
- Car HAS-A Engine.

### Q48. Why is composition often preferred over inheritance?

Composition can reduce tight coupling and allows behavior to be changed by replacing or combining objects.

However, inheritance is appropriate when a genuine subtype relationship exists.

### Q49. What is the diamond problem?

The diamond problem is an ambiguity that can occur when a class inherits the same method through multiple parent paths.

Java avoids this for class inheritance by allowing a class to extend only one class.

### Q50. Can an interface extend multiple interfaces?

Yes. An interface can extend multiple interfaces.

### Q51. Can a class extend one class and implement multiple interfaces?

Yes.

Example:

```java
class Child extends Parent implements InterfaceA, InterfaceB {
}
```

### Q52. Can an abstract class extend another abstract class?

Yes. An abstract class can extend another abstract class.

### Q53. Can a final class be inherited?

No. A final class cannot be extended.

### Q54. Can a child class reduce the visibility of an overridden method?

No. An overriding method cannot have more restrictive access than the parent method.

### Q55. Can an overriding method throw a broader checked exception?

No. It cannot introduce broader or new checked exceptions beyond the restrictions of the overridden method.

### Q56. Can we override a method with a covariant return type?

Yes. An overriding method can return a subtype of the original method's return type.

### Q57. What happens when a parent reference points to a child object?

The reference can directly access members available through the parent type.

Overridden instance methods execute according to the actual object type.

### Q58. Are fields polymorphic in Java?

No. Field access is resolved using the reference type, not dynamically based on the actual object.

### Q59. What is the difference between method hiding and method overriding?

Method overriding applies to eligible instance methods and uses runtime dispatch.

Method hiding applies to static methods and is resolved using the reference or class type.

### Q60. Can a constructor be private?

Yes. Private constructors restrict object creation from outside the declaring class.

They are commonly used in singleton designs and utility classes.

---

## 5. MAANG-Level Conceptual Questions

### Q61. Why does Java use single class inheritance?

It avoids ambiguity and complexity associated with inheriting implementation from multiple classes.

Java provides interfaces for multiple type inheritance.

### Q62. Explain dynamic method dispatch with a real-world example.

Consider a payment system with a common Payment parent type and UPI, Card and NetBanking implementations.

The same payment operation can execute different implementations depending on the actual object.

### Q63. Why are fields resolved at compile time while overridden methods are resolved at runtime?

Fields are not dynamically dispatched in Java.

Instance method overriding uses runtime dispatch, allowing behavior to depend on the actual object.

### Q64. What is the difference between reference type and object type?

Reference type determines which members can be accessed directly at compile time.

Object type determines the implementation of an overridden instance method at runtime.

### Q65. How does constructor chaining work in multilevel inheritance?

When a subclass object is created, constructor execution proceeds through the superclass chain before executing the subclass constructor bodies.

### Q66. What is the difference between `super.method()` and `this.method()`?

- `super.method()` invokes the immediate parent's implementation.
- `this.method()` invokes a method on the current object, using normal virtual dispatch for overridable instance methods.

### Q67. Why can't we downcast every parent reference?

A parent reference may refer to an object that is not an instance of the requested child class.

An incompatible cast causes `ClassCastException`.

### Q68. How can you safely perform downcasting?

Use `instanceof` to check compatibility before casting.

Modern Java also supports pattern matching for `instanceof`.

### Q69. What is the Liskov Substitution Principle?

It states that objects of a subtype should be usable wherever objects of the parent type are expected without breaking the correctness of the program.

It is one of the SOLID principles.

### Q70. What are the design risks of deep inheritance hierarchies?

- Increased coupling.
- Difficult debugging.
- Fragile base-class changes.
- Complicated behavior.
- Reduced flexibility.

Composition may be a better design choice in many such cases.

### Q71. How does inheritance support the Open/Closed Principle?

A system can sometimes be extended through new subclasses without modifying existing client code.

However, inheritance alone does not guarantee good adherence to the Open/Closed Principle.

### Q72. What happens if a parent class constructor throws an exception?

The child object construction fails, and the child constructor body does not continue normally.

### Q73. Can an object be an instance of multiple interfaces?

Yes. A Java class can implement multiple interfaces, so its object can satisfy multiple interface type checks.

### Q74. What is the difference between inheritance and delegation?

Inheritance obtains behavior through a subtype relationship.

Delegation forwards work to another object.

Delegation is commonly used with composition.

### Q75. How would you design an extensible notification system using inheritance?

Create a common notification abstraction and specialized implementations such as EmailNotification, SMSNotification and PushNotification.

Use polymorphism to invoke a common notification operation.

For a production design, also consider interfaces and composition to avoid unnecessary coupling.

---

## 6. Code Analysis and Tricky Concepts

### Q76. Will this code compile?

```java
class Parent {

    private void show() {
        System.out.println("Parent");
    }
}

class Child extends Parent {

    void show() {
        System.out.println("Child");
    }
}
```

**Answer:** Yes.

**Explanation:** The private method is not inherited as an accessible method. The Child method is a separate method, not an override.

### Q77. Will this code compile?

```java
class Parent {

    final void show() {
        System.out.println("Parent");
    }
}

class Child extends Parent {

    void show() {
        System.out.println("Child");
    }
}
```

**Answer:** No.

**Explanation:** A final method cannot be overridden.

### Q78. What happens here?

```java
class Parent {

    Parent(int value) {
        System.out.println(value);
    }
}

class Child extends Parent {

    Child() {
        System.out.println("Child");
    }
}
```

**Answer:** Compilation error.

**Explanation:** The compiler attempts to insert `super()` because no constructor invocation is specified. Parent has no no-argument constructor.

### Q79. What is the output?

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

        Parent obj = new Child();

        obj.show();

        // obj.display();
    }
}
```

**Answer:**

```text
Parent
```

**Explanation:** `display()` is not declared in Parent, so it cannot be called directly using a Parent reference.

### Q80. What is the output?

```java
class Parent {

    int value = 10;
}

class Child extends Parent {

    int value = 20;
}

public class Main {

    public static void main(String[] args) {

        Parent obj = new Child();

        System.out.println(obj.value);
    }
}
```

**Answer:**

```text
10
```

**Explanation:** Field access is determined by the reference type.

---

## 7. Quick Revision Checklist

- [ ] Understand inheritance and its purpose.
- [ ] Understand parent and child classes.
- [ ] Understand the `extends` keyword.
- [ ] Learn single inheritance.
- [ ] Learn multilevel inheritance.
- [ ] Learn hierarchical inheritance.
- [ ] Understand multiple inheritance limitations.
- [ ] Understand hybrid inheritance using interfaces.
- [ ] Understand constructor execution order.
- [ ] Understand the `super` keyword.
- [ ] Understand constructor chaining.
- [ ] Master method overriding.
- [ ] Understand runtime polymorphism.
- [ ] Understand dynamic method dispatch.
- [ ] Master upcasting and downcasting.
- [ ] Understand the `instanceof` operator.
- [ ] Understand inheritance and access modifiers.
- [ ] Understand IS-A and HAS-A relationships.
- [ ] Compare inheritance with composition.
- [ ] Practice output-based questions.
- [ ] Practice invalid-cast and compilation-error questions.

---

## 8. Interview Preparation Strategy

### Priority 1: Must Know

- Inheritance types
- `extends` keyword
- `super` keyword
- Constructor execution order
- Method overriding
- Runtime polymorphism

### Priority 2: Strong Understanding

- Upcasting and downcasting
- `instanceof`
- Static method hiding
- Field hiding
- Access modifiers
- Constructor chaining

### Priority 3: Advanced Understanding

- Diamond problem
- Composition vs inheritance
- Liskov Substitution Principle
- Dynamic method dispatch
- Covariant return types
- Checked exception rules in overriding

**Goal:** Understand the reasoning behind each answer. Memorizing these answers without being able to analyze code is not sufficient for a software engineering interview.