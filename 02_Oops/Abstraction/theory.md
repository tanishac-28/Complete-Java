# Abstraction in Java – Complete Theory

## 1. What is Abstraction?

Abstraction is one of the four fundamental pillars of Object-Oriented Programming (OOP).

It is the process of hiding internal implementation details and exposing only the essential functionality to the user.

In simple words:

- Abstraction focuses on what an object does.
- It hides how the object performs that task.
- It reduces complexity.
- It makes code easier to maintain and extend.

### Real-World Example

Consider an ATM machine.

When you withdraw money:

- You insert your card.
- You enter your PIN.
- You enter the withdrawal amount.
- You receive cash.

You do not need to understand the internal banking operations, database queries, or transaction processing.

The ATM exposes only the necessary operations and hides the internal implementation.

This is abstraction.

---

## 2. Why Do We Need Abstraction?

Abstraction is useful because it:

1. Hides unnecessary implementation details.
2. Reduces code complexity.
3. Improves maintainability.
4. Provides a common structure for related classes.
5. Supports runtime polymorphism.
6. Makes applications easier to extend.
7. Separates what an object does from how it does it.

---

## 3. How Is Abstraction Achieved in Java?

Java provides two primary ways to achieve abstraction:

1. Abstract Classes
2. Interfaces

### Abstract Class

An abstract class is a class declared using the `abstract` keyword.

It can contain:

- Abstract methods.
- Concrete methods.
- Instance variables.
- Static variables.
- Constructors.
- Static methods.

### Interface

An interface defines a contract that implementing classes agree to follow.

It can contain:

- Abstract methods.
- Default methods.
- Static methods.
- Private methods.
- Constants.

We will study interfaces in a separate module.

---

## 4. What Is an Abstract Class?

An abstract class is a class that cannot be instantiated directly.

It is designed to be inherited by other classes.

### Syntax

```java
abstract class Animal {

    abstract void sound();

}
```

Here:

- `abstract` declares the class as abstract.
- `Animal` is the abstract class.
- `sound()` is an abstract method.

### Important Point

We cannot create an object directly from an abstract class.

```java
Animal animal = new Animal(); // Compilation error
```

However, we can create a reference of an abstract class.

```java
Animal animal;
```

That reference can point to an object of a concrete subclass.

---

## 5. What Is an Abstract Method?

An abstract method is a method declared without a method body.

It is declared using the `abstract` keyword.

### Syntax

```java
abstract void sound();
```

Important characteristics:

- It does not have a method body.
- It ends with a semicolon.
- It must be declared inside an abstract class or interface.
- A concrete subclass must implement inherited abstract methods.

### Example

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

The `Dog` class provides the implementation of the abstract method.

---

## 6. What Is a Concrete Method?

A concrete method is a normal method that has a method body.

An abstract class can contain both abstract and concrete methods.

### Example

```java
abstract class Animal {

    abstract void sound();

    void eat() {
        System.out.println("Animal is eating.");
    }
}
```

Here:

- `sound()` is an abstract method.
- `eat()` is a concrete method.

The child class must implement `sound()`, but it can directly inherit and use `eat()`.

---

## 7. Abstract Class with Abstract and Concrete Methods

An abstract class can define some methods and leave other methods for subclasses to implement.

### Example

```java
abstract class Vehicle {

    abstract void start();

    void stop() {
        System.out.println("Vehicle stopped.");
    }
}

class Car extends Vehicle {

    @Override
    void start() {
        System.out.println("Car starts with a key.");
    }
}
```

### Output

```text
Car starts with a key.
Vehicle stopped.
```

### Explanation

- `Vehicle` defines a common structure.
- `start()` must be implemented by the child class.
- `stop()` is already implemented in the parent class.

---

## 8. Can We Create an Object of an Abstract Class?

No, Java does not allow direct object creation of an abstract class.

### Invalid Example

```java
abstract class Animal {

    abstract void sound();

}

public class Main {

    public static void main(String[] args) {

        Animal animal = new Animal(); // Compilation error

    }
}
```

### Valid Example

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

public class Main {

    public static void main(String[] args) {

        Animal animal = new Dog();

        animal.sound();

    }
}
```

### Output

```text
Dog barks.
```

Remember:

- Abstract class object: Not allowed directly.
- Abstract class reference: Allowed.
- Child class object: Allowed if the child class is concrete.

---

## 9. Constructors in Abstract Classes

An abstract class can have constructors.

Although we cannot instantiate an abstract class directly, its constructor executes when a subclass object is created.

### Example

```java
abstract class Animal {

    Animal() {
        System.out.println("Animal constructor called.");
    }
}

class Dog extends Animal {

    Dog() {
        System.out.println("Dog constructor called.");
    }
}

public class Main {

    public static void main(String[] args) {

        Dog dog = new Dog();

    }
}
```

### Output

```text
Animal constructor called.
Dog constructor called.
```

### Explanation

When a child object is created:

1. The parent constructor executes first.
2. The child constructor executes afterward.

The abstract class constructor initializes the parent portion of the child object.

---

## 10. Abstract Class with Instance Variables

An abstract class can contain instance variables.

These variables can be inherited and accessed by child classes according to their access modifiers.

### Example

```java
abstract class Employee {

    String name;
    int employeeId;

    Employee(String name, int employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }

    abstract void calculateSalary();
}

class Developer extends Employee {

    Developer(String name, int employeeId) {
        super(name, employeeId);
    }

    @Override
    void calculateSalary() {
        System.out.println("Calculating developer salary.");
    }
}
```

The abstract class stores common employee information, while the child class provides its own salary calculation.

---

## 11. Rules of Abstract Classes

Important rules:

1. An abstract class must use the `abstract` keyword.
2. An abstract class cannot be instantiated directly.
3. An abstract class can have constructors.
4. An abstract class can contain instance variables.
5. An abstract class can contain static variables.
6. An abstract class can contain static methods.
7. An abstract class can contain final methods.
8. An abstract class can contain concrete methods.
9. An abstract class can contain abstract methods.
10. An abstract class can extend another class.
11. An abstract class can implement interfaces.
12. An abstract class can have zero abstract methods.
13. A concrete subclass must implement all inherited abstract methods.
14. An abstract subclass can leave abstract methods unimplemented.
15. An abstract method cannot be private.
16. An abstract method cannot be static.
17. An abstract method cannot be final.
18. An abstract method cannot have a body.

---

## 12. Abstract Class with No Abstract Methods

An abstract class does not necessarily need to contain an abstract method.

It can be declared abstract only to prevent direct instantiation.

### Example

```java
abstract class Vehicle {

    void start() {
        System.out.println("Vehicle started.");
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

### Output

```text
Vehicle started.
```

The `Vehicle` class is abstract even though it has no abstract methods.

---

## 13. Abstract Class Inheritance

An abstract class can be inherited by another abstract or concrete class.

### Case 1: Abstract Parent and Concrete Child

The concrete child must implement all inherited abstract methods.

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

### Case 2: Abstract Parent and Abstract Child

The child abstract class can leave the method unimplemented.

```java
abstract class Animal {

    abstract void sound();

}

abstract class Mammal extends Animal {

    void walk() {
        System.out.println("Mammal walks.");
    }
}
```

A concrete subclass of `Mammal` must eventually implement `sound()`.

---

## 14. Multiple Abstract Methods

An abstract class can contain multiple abstract methods.

A concrete child class must implement all inherited abstract methods.

### Example

```java
abstract class Shape {

    abstract void calculateArea();

    abstract void calculatePerimeter();

}

class Circle extends Shape {

    @Override
    void calculateArea() {
        System.out.println("Calculating circle area.");
    }

    @Override
    void calculatePerimeter() {
        System.out.println("Calculating circle perimeter.");
    }
}
```

---

## 15. Abstract Class and Runtime Polymorphism

An abstract class reference can point to different concrete subclass objects.

The overridden method is selected at runtime based on the actual object.

### Example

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

class Cat extends Animal {

    @Override
    void sound() {
        System.out.println("Cat meows.");
    }
}

public class Main {

    public static void main(String[] args) {

        Animal animal;

        animal = new Dog();
        animal.sound();

        animal = new Cat();
        animal.sound();

    }
}
```

### Output

```text
Dog barks.
Cat meows.
```

This combines:

- Abstraction
- Inheritance
- Method overriding
- Runtime polymorphism

---

## 16. Abstract Class vs Concrete Class

| Abstract Class | Concrete Class |
|---|---|
| Cannot be instantiated directly | Can be instantiated |
| Declared using `abstract` | Does not need `abstract` |
| Can contain abstract methods | Cannot contain abstract methods |
| Can contain concrete methods | Contains implemented methods |
| Can have constructors | Can have constructors |
| Designed to be extended | Can be used to create objects |

---

## 17. Abstract Class vs Interface

| Abstract Class | Interface |
|---|---|
| Declared using `abstract class` | Declared using `interface` |
| Can have constructors | Cannot have constructors |
| Can have instance variables | Fields are implicitly public, static and final |
| Can have abstract and concrete methods | Can have abstract, default, static and private methods |
| A class can extend only one class | A class can implement multiple interfaces |
| Supports constructors and instance state | Does not have instance state |

We will explore interfaces in detail in the next module.

---

## 18. Real-World Applications of Abstraction

Abstraction is commonly used in:

1. Banking applications.
2. Payment processing systems.
3. Vehicle management systems.
4. Employee management systems.
5. Notification services.
6. Database connection systems.
7. E-commerce applications.
8. Authentication systems.

### Example: Banking System

Different bank accounts can share common operations.

For example:

- Deposit money.
- Withdraw money.
- Check balance.

However, different account types may implement withdrawal rules differently.

An abstract class can define the common structure while subclasses implement specific behavior.

---

## 19. Advantages of Abstraction

- Reduces implementation complexity.
- Hides unnecessary details.
- Encourages code reuse.
- Improves maintainability.
- Supports extensibility.
- Helps establish common contracts.
- Works with runtime polymorphism.

## 20. Limitations of Abstraction

- Poor abstraction can make code unnecessarily complicated.
- Excessive abstraction can create too many classes.
- Understanding an abstraction-heavy codebase can require more effort.
- Choosing the wrong abstraction can make future changes harder.

Abstraction should solve a real design problem, not simply increase the number of classes.

---

## 21. Important Interview Points

1. Abstraction focuses on hiding implementation details.
2. Abstract classes cannot be instantiated directly.
3. Abstract classes can have constructors.
4. Abstract classes can contain both abstract and concrete methods.
5. Abstract classes can have zero abstract methods.
6. Abstract references can point to child objects.
7. Concrete subclasses must implement inherited abstract methods.
8. Abstract subclasses can leave abstract methods unimplemented.
9. Abstract methods cannot be private, static, or final.
10. Java supports abstraction through abstract classes and interfaces.

---

## 22. Final Summary

| Concept | Meaning |
|---|---|
| Abstraction | Hiding implementation details |
| Abstract Class | A class that cannot be instantiated directly |
| Abstract Method | A method without a body |
| Concrete Method | A method with an implementation |
| Abstract Constructor | Initializes the parent portion of a child object |
| Concrete Subclass | A class that implements all inherited abstract methods |
| Abstract Reference | A parent reference that can hold a child object |
| Runtime Polymorphism | Method execution depends on the actual object |

---

**End of Abstraction Theory**