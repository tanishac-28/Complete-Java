# Abstraction in Java – Interview Questions

## 1. Basic-Level Questions

### Q1. What is abstraction in Java?

Abstraction is the process of hiding implementation details and exposing only essential functionality to the user.

### Q2. What are the two ways to achieve abstraction in Java?

1. Abstract classes.
2. Interfaces.

### Q3. What is an abstract class?

An abstract class is a class declared using the `abstract` keyword. It cannot be instantiated directly and can contain abstract as well as concrete methods.

### Q4. What is an abstract method?

An abstract method is a method declared without an implementation.

Example:

```java
abstract void display();
```

### Q5. Can we create an object of an abstract class?

No. Java does not allow direct instantiation of an abstract class.

### Q6. Can an abstract class have concrete methods?

Yes. An abstract class can contain both abstract and concrete methods.

### Q7. Can an abstract class have a constructor?

Yes. Its constructor executes when an object of a concrete subclass is created.

### Q8. Can an abstract class have instance variables?

Yes. Abstract classes can contain instance variables like normal classes.

### Q9. Can an abstract class have static methods?

Yes. An abstract class can contain static methods.

### Q10. Can an abstract class have final methods?

Yes. A final method can exist in an abstract class, but subclasses cannot override it.

### Q11. Can an abstract class have zero abstract methods?

Yes. A class can be declared abstract even if it does not contain any abstract methods.

### Q12. Can an abstract method have a method body?

No. An abstract method cannot have a method body.

### Q13. Can we declare an abstract method as private?

No. A private method cannot be overridden by a subclass, so it cannot be abstract.

### Q14. Can we declare an abstract method as static?

No. Static methods belong to the class and cannot participate in instance-method overriding.

### Q15. Can we declare an abstract method as final?

No. Abstract methods must be implemented by subclasses, whereas final methods cannot be overridden.

### Q16. Can an abstract class extend another abstract class?

Yes. An abstract class can inherit from another abstract class.

### Q17. Can an abstract class implement an interface?

Yes. An abstract class can implement an interface without implementing all its methods, leaving the remaining implementation to concrete subclasses.

### Q18. Can an abstract class contain a main method?

Yes. An abstract class can contain a static `main()` method and can be used as an application entry point.

### Q19. Can we create an abstract reference?

Yes. We can create a reference variable of an abstract class.

```java
Animal animal;
```

### Q20. Can an abstract reference hold a child object?

Yes.

```java
Animal animal = new Dog();
```

---

## 2. Intermediate-Level Questions

### Q21. Why do we use abstraction?

We use abstraction to hide unnecessary implementation details, reduce complexity, establish common structures, and improve maintainability.

### Q22. What is the difference between abstraction and encapsulation?

| Abstraction | Encapsulation |
|---|---|
| Hides implementation details | Protects and controls access to data |
| Focuses on what an object does | Focuses on how data and methods are bundled and accessed |
| Achieved using abstract classes and interfaces | Achieved using classes and access modifiers |

### Q23. What happens if a child class does not implement an abstract method?

If the child class is concrete, compilation fails. If the child class is also abstract, it can leave the method unimplemented.

### Q24. Can an abstract class contain only concrete methods?

Yes. An abstract class does not need to contain an abstract method.

### Q25. Can an abstract class have overloaded methods?

Yes. Abstract classes support method overloading like normal classes.

### Q26. Can an abstract method be overloaded?

Yes. An abstract class can declare multiple abstract methods with the same name but different parameter lists.

### Q27. Can an abstract class have overridden methods?

Yes. An abstract class can override concrete or abstract methods inherited from its parent class.

### Q28. What is the difference between an abstract class and a concrete class?

An abstract class cannot be instantiated directly, while a concrete class can be instantiated.

### Q29. Can an abstract class be declared final?

No. A final class cannot be extended, whereas an abstract class is designed to be extended.

### Q30. Can an abstract class have a static block?

Yes. Abstract classes can contain static initialization blocks.

### Q31. Can an abstract class have instance initialization blocks?

Yes. They execute when a subclass object is created, as part of object initialization.

### Q32. Can we use the super keyword with an abstract class?

Yes. A subclass can use `super` to access accessible parent members and invoke the abstract class constructor.

### Q33. Can an abstract class have nested classes?

Yes. Abstract classes can contain nested classes, including static nested classes.

### Q34. Can an abstract class have a private constructor?

Yes, but it restricts direct subclass construction outside the enclosing class. A private constructor is useful in designs where subclasses are controlled by the abstract class itself.

### Q35. What is the role of an abstract constructor?

Constructors themselves cannot be abstract. An abstract class constructor initializes the parent portion of a subclass object.

### Q36. Can we use the abstract keyword with variables?

No. Variables cannot be declared abstract in Java.

### Q37. Can an abstract class have generic type parameters?

Yes. Abstract classes can use generics.

```java
abstract class Storage<T> {
    abstract void save(T data);
}
```

### Q38. Can we declare an abstract class inside another class?

Yes. It can be declared as a member inner class or a static nested class.

### Q39. What is partial abstraction?

Partial abstraction is a common informal description of an abstract class that provides some implemented behavior while leaving other behavior abstract.

### Q40. Does Java support 100% abstraction?

The phrase "100% abstraction" is commonly associated with interfaces in introductory Java explanations. However, modern interfaces can also contain default, static, and private methods, so this is not a strict language-level guarantee.

---

## 3. Tricky Output-Based Questions

### Q41. What is the output?

```java
abstract class Animal {

    Animal() {
        System.out.println("Animal Constructor");
    }

    abstract void sound();
}

class Dog extends Animal {

    Dog() {
        System.out.println("Dog Constructor");
    }

    @Override
    void sound() {
        System.out.println("Dog Barks");
    }
}

public class Main {

    public static void main(String[] args) {

        Dog dog = new Dog();

        dog.sound();
    }
}
```

**Answer:**

```text
Animal Constructor
Dog Constructor
Dog Barks
```

**Explanation:** The parent constructor executes before the child constructor.

### Q42. What is the output?

```java
abstract class Vehicle {

    void start() {
        System.out.println("Vehicle Started");
    }
}

class Car extends Vehicle {
}

public class Main {

    public static void main(String[] args) {

        Car car = new Car();

        car.start();
    }
}
```

**Answer:**

```text
Vehicle Started
```

**Explanation:** An abstract class can contain concrete methods, which child classes inherit.

### Q43. What is the output?

```java
abstract class Animal {

    abstract void sound();
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog Barks");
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
Dog Barks
```

**Explanation:** The overridden method is selected according to the actual object at runtime.

### Q44. What is the output?

```java
abstract class Parent {

    Parent() {
        System.out.println("Parent Constructor");
    }

    abstract void display();
}

abstract class Child extends Parent {

    Child() {
        System.out.println("Child Constructor");
    }
}

class GrandChild extends Child {

    GrandChild() {
        System.out.println("GrandChild Constructor");
    }

    @Override
    void display() {
        System.out.println("Display Method");
    }
}

public class Main {

    public static void main(String[] args) {

        GrandChild obj = new GrandChild();

        obj.display();
    }
}
```

**Answer:**

```text
Parent Constructor
Child Constructor
GrandChild Constructor
Display Method
```

**Explanation:** Constructors execute from the highest superclass down to the concrete child class.

### Q45. What happens when this code executes?

```java
abstract class Animal {

    abstract void sound();
}

public class Main {

    public static void main(String[] args) {

        Animal animal = null;

        System.out.println(animal);
    }
}
```

**Answer:**

```text
null
```

**Explanation:** An abstract class reference can be declared and assigned `null`. No abstract class object is created.

### Q46. Is this code valid?

```java
abstract class Animal {

    void sound() {
        System.out.println("Animal Sound");
    }
}
```

**Answer:** Yes.

**Explanation:** An abstract class does not need to contain an abstract method.

### Q47. What is the output?

```java
abstract class Animal {

    static void display() {
        System.out.println("Static Method");
    }
}

public class Main {

    public static void main(String[] args) {

        Animal.display();
    }
}
```

**Answer:**

```text
Static Method
```

**Explanation:** Static methods can be called using the abstract class name.

### Q48. What happens here?

```java
abstract class Animal {

    abstract void sound();
}

class Dog extends Animal {

}

public class Main {

    public static void main(String[] args) {

        Dog dog = new Dog();
    }
}
```

**Answer:** Compilation error.

**Explanation:** `Dog` is concrete but does not implement the inherited abstract method `sound()`.

### Q49. What is the output?

```java
abstract class Animal {

    abstract void sound();

    void eat() {
        System.out.println("Animal Eats");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog Barks");
    }
}

public class Main {

    public static void main(String[] args) {

        Animal animal = new Dog();

        animal.eat();
        animal.sound();
    }
}
```

**Answer:**

```text
Animal Eats
Dog Barks
```

**Explanation:** The concrete method is inherited, while the abstract method is implemented by the child.

### Q50. What happens when we execute this code?

```java
abstract class Animal {

    abstract void sound();
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog Barks");
    }
}

public class Main {

    public static void main(String[] args) {

        Animal animal = new Dog();

        Dog dog = (Dog) animal;

        dog.sound();
    }
}
```

**Answer:**

```text
Dog Barks
```

**Explanation:** The downcast is valid because the actual object is a `Dog`.

---

## 4. Advanced-Level Questions

### Q51. Why can't an abstract class be instantiated?

An abstract class may contain methods without implementations. Java prevents direct instantiation because such a class may not provide complete behavior.

### Q52. Can an abstract class have a reference to itself?

Yes. An abstract class can declare a reference of its own type.

### Q53. What is the difference between abstraction and inheritance?

| Abstraction | Inheritance |
|---|---|
| Hides implementation details | Reuses and extends existing class behavior |
| Focuses on essential functionality | Focuses on parent-child relationships |
| Achieved through abstract classes and interfaces | Achieved using `extends` |

### Q54. How does abstraction support loose coupling?

Code can depend on an abstract type instead of a specific implementation. This allows implementations to be replaced with fewer changes to the calling code.

### Q55. Can an abstract class implement multiple interfaces?

Yes. A Java class can implement multiple interfaces, including an abstract class.

### Q56. Can an abstract class extend a concrete class?

Yes. An abstract class can extend either an abstract or a concrete class.

### Q57. What happens if an abstract class extends another abstract class without implementing its abstract methods?

The child class can remain abstract and pass the responsibility to its concrete subclasses.

### Q58. Can an abstract class contain a synchronized method?

Yes. Abstract classes can contain synchronized concrete methods.

An abstract method itself cannot be synchronized because it has no implementation body.

### Q59. Can an abstract class contain a native method?

Yes. An abstract class can declare a native method with an implementation supplied outside Java.

### Q60. Can an abstract method be declared protected or public?

Yes. Abstract methods can use access modifiers such as public and protected. They cannot be private.

### Q61. Why can't abstract methods be private?

Private methods are not inherited or overridden by subclasses. Abstract methods require subclass implementation.

### Q62. Why can't abstract methods be static?

Static methods belong to the class rather than an instance. They do not support runtime overriding.

### Q63. Can we declare an abstract class as strictfp?

Yes. The `strictfp` modifier can be used with a class declaration, including an abstract class, although floating-point expressions have strict semantics by default since Java 17.

### Q64. Can we create an anonymous subclass of an abstract class?

Yes, provided the anonymous subclass implements all inherited abstract methods.

Example:

```java
abstract class Animal {
    abstract void sound();
}

public class Main {

    public static void main(String[] args) {

        Animal animal = new Animal() {

            @Override
            void sound() {
                System.out.println("Anonymous Animal");
            }
        };

        animal.sound();
    }
}
```

### Q65. What is the difference between an abstract class and an interface in modern Java?

An abstract class can maintain instance state and constructors. An interface defines a contract and supports multiple implementation inheritance. Modern interfaces can also contain default, static, and private methods.

---

## 5. MAANG-Level Conceptual and Design Questions

### Q66. When would you choose an abstract class over an interface?

Choose an abstract class when related subclasses need shared instance state, constructors, or common implementation.

Choose an interface when you need a contract that can be implemented by otherwise unrelated classes or multiple types.

### Q67. Is abstraction always beneficial?

No. Unnecessary abstraction introduces extra complexity. Use it when it provides a meaningful boundary or makes future changes easier.

### Q68. How would you design a payment system using abstraction?

Create an abstract `Payment` class with a common `processPayment()` operation. Implement specific payment methods in classes such as `CardPayment`, `UPIPayment`, and `NetBankingPayment`.

### Q69. How would you design a notification system using abstraction?

Create a common notification abstraction and implement email, SMS, and push notification classes with their own delivery behavior.

### Q70. How does abstraction help in dependency inversion?

High-level business logic can depend on abstractions rather than concrete implementations. This reduces direct dependencies and makes testing and replacement easier.

### Q71. How would you test code that depends on an abstract class?

Create a test subclass or use a mocking framework to provide controlled behavior for abstract methods and verify the calling code.

### Q72. Can abstraction eliminate code duplication?

It can reduce duplication by moving shared behavior into a common abstract class. However, unrelated behavior should not be forced into one parent class merely to avoid repetition.

### Q73. What is the danger of creating a very large abstract class?

It can become difficult to maintain, force subclasses to inherit irrelevant behavior, and create tight coupling between unrelated responsibilities.

### Q74. How would you explain abstraction in a real-world interview?

I would explain abstraction using a payment system. A user calls a common payment operation without needing to know the internal processing details. Different payment implementations handle those details independently.

### Q75. What is the relationship between abstraction and runtime polymorphism?

Abstraction defines a common contract, while runtime polymorphism allows different implementations of that contract to be selected dynamically based on the actual object.

---

## 6. Interview Preparation Checklist

- [ ] Explain abstraction with a real-world example.
- [ ] Explain abstract classes and abstract methods.
- [ ] Explain constructors in abstract classes.
- [ ] Understand abstract class inheritance.
- [ ] Explain abstract class vs interface.
- [ ] Understand abstract class references.
- [ ] Solve output-based questions.
- [ ] Identify compilation errors.
- [ ] Design a payment system using abstraction.
- [ ] Explain abstraction and runtime polymorphism together.

---

**Total Questions: 75**

**End of Abstraction Interview Questions**