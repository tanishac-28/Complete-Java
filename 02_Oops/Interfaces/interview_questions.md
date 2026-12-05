# Java Interfaces – Interview Questions

## 1. Basic Level Questions

### Q1. What is an interface in Java?

An interface is a blueprint that defines a contract for classes. Classes implement an interface and provide implementations for its abstract methods.

### Q2. Which keyword is used to declare an interface?

The `interface` keyword.

### Q3. Which keyword is used to implement an interface?

The `implements` keyword.

### Q4. Can we create an object of an interface?

No. An interface cannot be instantiated directly. However, we can create an interface reference that points to an object of an implementing class.

### Q5. Can an interface have abstract methods?

Yes. Abstract methods are implicitly `public` and `abstract`.

### Q6. Are interface methods public by default?

Methods declared without a body are implicitly `public abstract`.

### Q7. Can a class implement multiple interfaces?

Yes. A class can implement multiple interfaces using a comma-separated list.

### Q8. Can an interface extend another interface?

Yes. An interface can extend one or multiple interfaces.

### Q9. Can an interface implement another interface?

No. An interface uses `extends` to inherit another interface. The `implements` keyword is used by classes.

### Q10. Can an interface have variables?

Yes. Interface variables are implicitly `public static final`.

### Q11. Can we modify an interface variable?

No. Interface variables are constants and cannot be reassigned.

### Q12. Can an interface have a constructor?

No. Interfaces cannot have constructors because they cannot be instantiated.

### Q13. Can an interface have a main() method?

Yes. An interface can declare a `public static void main(String[] args)` method and can be used as a program entry point.

### Q14. Can an interface have a concrete method?

Yes. Since Java 8, interfaces can have default and static methods. Since Java 9, they can also have private methods.

### Q15. What is the purpose of an interface?

Interfaces provide abstraction, define contracts, support multiple inheritance of type, and help achieve loose coupling.

---

## 2. Intermediate Level Questions

### Q16. What is the difference between an interface and an abstract class?

An interface defines a contract, whereas an abstract class can provide both shared state and behavior.

An interface supports multiple inheritance of type, while a class can extend only one abstract class.

### Q17. What happens if a class does not implement all abstract methods of an interface?

The class must be declared abstract. Otherwise, the compiler generates an error.

### Q18. Can an abstract class implement an interface?

Yes. An abstract class can implement an interface without implementing all its abstract methods.

### Q19. Can an interface contain static methods?

Yes. Java 8 introduced static methods in interfaces.

### Q20. How do we call a static method of an interface?

Using the interface name.

```java
interface Calculator {

    static void display() {
        System.out.println("Calculator");
    }

}

Calculator.display();
```

### Q21. Can static methods of an interface be overridden?

No. Static interface methods are not overridden as instance methods. An implementing class can declare a separate static method with the same signature, but that is method hiding.

### Q22. What is a default method in an interface?

A default method is a method with a body declared using the `default` keyword. It was introduced in Java 8.

### Q23. Can a class override a default method?

Yes. An implementing class can override a default method.

### Q24. Why were default methods introduced in Java 8?

They allow developers to add new methods to existing interfaces without forcing every existing implementing class to provide an implementation.

### Q25. What happens when two interfaces contain default methods with the same signature?

The implementing class must override the conflicting method and resolve the ambiguity.

### Q26. Can an interface contain private methods?

Yes. Java 9 introduced private methods in interfaces.

### Q27. Why are private methods used in interfaces?

They help reuse common code inside default and static methods.

### Q28. Can private interface methods be accessed by implementing classes?

No. Private interface methods are accessible only within the interface.

### Q29. Can an interface extend multiple interfaces?

Yes.

```java
interface A {
    void methodA();
}

interface B {
    void methodB();
}

interface C extends A, B {
}
```

### Q30. What is multiple inheritance through interfaces?

It means a class can implement multiple interfaces and inherit their contracts.

### Q31. What is a functional interface?

An interface containing exactly one abstract method is called a functional interface.

### Q32. What is the purpose of @FunctionalInterface?

It tells the compiler to verify that the interface satisfies the functional interface requirements.

### Q33. Can a functional interface contain default and static methods?

Yes. It can contain multiple default, static, and private methods, but exactly one abstract method.

### Q34. What is a lambda expression?

A lambda expression is a concise way to provide an implementation of a functional interface.

### Q35. What is a marker interface?

A marker interface is an interface that declares no methods or fields. It is used to indicate a particular capability or property.

### Q36. Give examples of built-in marker interfaces in Java.

- Serializable
- Cloneable

### Q37. What is a nested interface?

An interface declared inside another class or interface is called a nested interface.

### Q38. Can an interface contain another interface?

Yes. An interface can declare a nested interface.

### Q39. Can an interface have private abstract methods?

No. A private interface method must have a body. An abstract method cannot be private.

### Q40. Can an interface extend a class?

No. An interface can extend only another interface.

---

## 3. Tricky and Code-Based Questions

### Q41. What will be the output?

```java
interface A {

    int VALUE = 100;

}

public class Main {

    public static void main(String[] args) {

        System.out.println(A.VALUE);

    }
}
```

**Answer:**

```text
100
```

Interface variables are implicitly `public static final`.

### Q42. Will this code compile?

```java
interface A {

    int VALUE = 10;

}

public class Main {

    public static void main(String[] args) {

        A.VALUE = 20;

    }
}
```

**Answer:**

No. Interface variables are final and cannot be reassigned.

### Q43. What will be the output?

```java
interface Animal {

    void sound();

}

class Dog implements Animal {

    public void sound() {
        System.out.println("Bark");
    }

}

public class Main {

    public static void main(String[] args) {

        Animal animal = new Dog();

        animal.sound();

    }
}
```

**Answer:**

```text
Bark
```

This demonstrates runtime polymorphism using an interface.

### Q44. Will this code compile?

```java
interface A {

    void display();

}

class B implements A {
}
```

**Answer:**

No. Class `B` must implement `display()` or be declared abstract.

### Q45. What will be the output?

```java
interface A {

    default void display() {
        System.out.println("A");
    }

}

class B implements A {
}

public class Main {

    public static void main(String[] args) {

        B obj = new B();

        obj.display();

    }
}
```

**Answer:**

```text
A
```

Class `B` inherits the default method.

### Q46. What will happen here?

```java
interface A {

    default void show() {
        System.out.println("A");
    }

}

interface B {

    default void show() {
        System.out.println("B");
    }

}

class C implements A, B {
}
```

**Answer:**

Compilation error. Class `C` must override `show()` to resolve the conflict.

### Q47. What will be the output?

```java
interface A {

    static void display() {
        System.out.println("Static A");
    }

}

public class Main {

    public static void main(String[] args) {

        A.display();

    }
}
```

**Answer:**

```text
Static A
```

### Q48. Will this code compile?

```java
interface A {

    static void display() {
        System.out.println("A");
    }

}

class B implements A {
}

public class Main {

    public static void main(String[] args) {

        B obj = new B();

        obj.display();

    }
}
```

**Answer:**

No. Static interface methods are not inherited as instance methods by implementing classes. Call the method using `A.display()`.

### Q49. What will be the output?

```java
interface A {

    default void show() {
        System.out.println("Interface A");
    }

}

class B implements A {

    @Override
    public void show() {
        System.out.println("Class B");
    }

}

public class Main {

    public static void main(String[] args) {

        A obj = new B();

        obj.show();

    }
}
```

**Answer:**

```text
Class B
```

The overridden instance method is selected at runtime.

### Q50. Will this code compile?

```java
interface A {

    private void display() {
        System.out.println("Hello");
    }

}

class B implements A {
}
```

**Answer:**

Yes. A private interface method can have a body and does not need to be implemented by the class.

### Q51. What will be the output?

```java
interface A {

    default void display() {
        show();
    }

    private void show() {
        System.out.println("Private Method");
    }

}

class B implements A {
}

public class Main {

    public static void main(String[] args) {

        B obj = new B();

        obj.display();

    }
}
```

**Answer:**

```text
Private Method
```

### Q52. Can we write this code?

```java
interface A {

    public abstract void display();

    default void show() {
        System.out.println("Hello");
    }

}
```

**Answer:**

Yes. Interfaces can contain both abstract and default methods.

### Q53. What will be the output?

```java
interface A {
    void show();
}

interface B {
    void display();
}

class C implements A, B {

    public void show() {
        System.out.println("Show");
    }

    public void display() {
        System.out.println("Display");
    }

}

public class Main {

    public static void main(String[] args) {

        C obj = new C();

        obj.show();
        obj.display();

    }
}
```

**Answer:**

```text
Show
Display
```

### Q54. Can an interface reference hold an object of an implementing class?

**Answer:**

Yes. This is a common way to achieve runtime polymorphism.

### Q55. What happens if an interface extends two interfaces that declare the same abstract method?

**Answer:**

It is allowed if the inherited method declarations are compatible. A single implementation can satisfy both contracts.

### Q56. Can an interface extend two interfaces having conflicting default methods?

**Answer:**

Yes, but the child interface must resolve the conflict by overriding the conflicting method.

### Q57. Can an interface have a method with a body without using default or static?

**Answer:**

No, not as an ordinary instance method. An interface method with a body must be declared as default, static, or private.

### Q58. Can a class implement an interface and extend another class simultaneously?

**Answer:**

Yes.

```java
class Child extends Parent implements A, B {
}
```

### Q59. Are constructors inherited through interfaces?

**Answer:**

No. Interfaces do not have constructors.

### Q60. Can an interface reference access methods declared only in the implementing class?

**Answer:**

No. It can directly access only methods declared in the interface type. A cast may be needed to access additional class-specific methods.

---

## 4. Advanced and MAANG-Level Questions

### Q61. Why does Java support multiple inheritance through interfaces but not through classes?

**Answer:**

Multiple class inheritance can create ambiguity when parent classes contain conflicting state or implementations.

Interfaces primarily define contracts. Java also provides explicit rules for resolving default-method conflicts.

### Q62. What is the diamond problem?

The diamond problem occurs when a class inherits the same method through multiple inheritance paths, creating ambiguity about which implementation should be used.

Java requires explicit conflict resolution for conflicting interface default methods.

### Q63. How does runtime polymorphism work with interfaces?

An interface reference can point to objects of different implementing classes. When an overridden instance method is called, Java executes the implementation belonging to the actual object at runtime.

### Q64. Why are interfaces important in Spring Boot?

Interfaces support loose coupling, dependency injection, testability, and interchangeable implementations.

For example, a service can depend on a repository interface rather than a specific implementation.

### Q65. What is loose coupling?

Loose coupling means reducing direct dependencies between classes so that one component can be changed or replaced without requiring major changes in other components.

### Q66. What is the difference between an interface and an implementation?

An interface defines what operations are available. An implementation defines how those operations work.

### Q67. What is the difference between a functional interface and a normal interface?

A functional interface has exactly one abstract method and supports lambda expressions. A normal interface may have multiple abstract methods.

### Q68. How are lambda expressions related to functional interfaces?

A lambda expression provides an implementation of the single abstract method of a functional interface.

### Q69. Can two interfaces have the same abstract method signature?

Yes. A class implementing both interfaces can provide one compatible implementation that satisfies both contracts.

### Q70. What is the difference between default and static methods in interfaces?

| Default Method | Static Method |
|---|---|
| Provides inherited instance behavior | Belongs to the interface |
| Can be overridden | Cannot be overridden as an instance method |
| Called through an implementing object | Called using the interface name |
| Supports inherited behavior | Provides interface-level utility behavior |

### Q71. Why should we prefer interfaces over concrete classes in application design?

Interfaces make code easier to test, extend, maintain, and replace because components depend on contracts rather than specific implementations.

### Q72. How can interfaces help with unit testing?

We can create mock or fake implementations of interfaces and inject them into the class being tested. This isolates the class from external dependencies.

### Q73. What is the role of interfaces in dependency injection?

Interfaces define dependencies as contracts. A dependency injection framework can provide an appropriate implementation at runtime.

### Q74. What is the difference between interface inheritance and class inheritance?

Interface inheritance uses `extends` between interfaces and passes contracts to child interfaces. Class inheritance uses `extends` between classes and can inherit state and behavior.

### Q75. How would you design an extensible notification system using interfaces?

**Answer:**

Define a `NotificationService` interface with a method such as `send(String message)`.

Then create separate implementations:

- `EmailNotification`
- `SMSNotification`
- `PushNotification`

A client depends on the `NotificationService` interface rather than individual implementations.

This supports loose coupling, runtime polymorphism, and easy extension.

---

## 5. Important Interview Revision Points

| Concept | Important Rule |
|---|---|
| Interface declaration | `interface` |
| Class implementation | `implements` |
| Interface inheritance | `extends` |
| Interface variables | `public static final` |
| Abstract methods | `public abstract` |
| Default methods | Java 8 |
| Static methods | Java 8 |
| Private methods | Java 9 |
| Functional interface | Exactly one abstract method |
| Lambda expressions | Work with functional interfaces |
| Marker interface | No declared methods or fields |
| Multiple inheritance | Supported through interfaces |
| Interface constructor | Not allowed |
| Interface object | Cannot instantiate directly |

## 6. Final Interview Preparation Checklist

- [ ] Explain interface from scratch.
- [ ] Explain interface vs abstract class.
- [ ] Explain `implements` vs `extends`.
- [ ] Explain multiple interface implementation.
- [ ] Explain default, static, and private methods.
- [ ] Explain functional interfaces and lambda expressions.
- [ ] Explain marker interfaces.
- [ ] Explain runtime polymorphism using interfaces.
- [ ] Solve default-method conflict questions.
- [ ] Explain loose coupling and dependency injection.
- [ ] Design a payment system using interfaces.
- [ ] Design a notification system using interfaces.