# Polymorphism in Java – Complete Theory

## 1. Introduction to Polymorphism

Polymorphism is one of the four fundamental pillars of Object-Oriented Programming (OOP).

The word Polymorphism comes from two Greek words:

- Poly = Many
- Morph = Forms

Therefore, Polymorphism means **One Name, Many Forms**.

In Java, polymorphism allows the same method name or parent reference to perform different behaviors depending on the arguments or the actual object.

### Example

```java
class Animal {

    void makeSound() {
        System.out.println("Animal makes a sound.");
    }
}

class Dog extends Animal {

    @Override
    void makeSound() {
        System.out.println("Dog barks.");
    }
}

class Cat extends Animal {

    @Override
    void makeSound() {
        System.out.println("Cat meows.");
    }
}
```

Here, the same method `makeSound()` behaves differently for Dog and Cat objects.

### Key Points

- Polymorphism improves flexibility.
- It supports code reusability.
- It allows one interface to represent different implementations.
- It is widely used in real-world software development.
- It is an important Java interview concept.

---

## 2. Types of Polymorphism

Java supports two major types of polymorphism:

1. Compile-Time Polymorphism
2. Runtime Polymorphism

### 2.1 Compile-Time Polymorphism

Compile-time polymorphism is also known as:

- Static Polymorphism
- Early Binding
- Static Binding

It is achieved through **Method Overloading**.

In method overloading, multiple methods have the same name but different parameter lists.

The compiler determines which method to execute based on the arguments.

### Example

```java
class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}
```

Both methods have the same name but different numbers of parameters.

### 2.2 Runtime Polymorphism

Runtime polymorphism is also known as:

- Dynamic Polymorphism
- Late Binding
- Dynamic Binding

It is achieved through **Method Overriding**.

In method overriding, a child class provides its own implementation of a method already defined in the parent class.

The JVM determines which overridden instance method to execute based on the actual object.

### Example

```java
class Animal {

    void makeSound() {
        System.out.println("Animal makes a sound.");
    }
}

class Dog extends Animal {

    @Override
    void makeSound() {
        System.out.println("Dog barks.");
    }
}
```

```java
Animal animal = new Dog();

animal.makeSound();
```

Output:

```text
Dog barks.
```

Although the reference type is Animal, the actual object is Dog.

Therefore, the Dog implementation executes.

---

## 3. Method Overloading

Method overloading means defining multiple methods with the same name in the same class but with different parameter lists.

It is an example of compile-time polymorphism.

### Rules of Method Overloading

Methods can be overloaded by changing:

1. Number of parameters.
2. Data types of parameters.
3. Order of parameter data types.

### Example 1: Different Number of Parameters

```java
class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}
```

### Example 2: Different Data Types

```java
class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }
}
```

### Example 3: Different Order of Parameters

```java
class Display {

    void show(int number, String name) {
        System.out.println(number + " " + name);
    }

    void show(String name, int number) {
        System.out.println(name + " " + number);
    }
}
```

### Important Rule

Changing only the return type does not create method overloading.

Invalid example:

```java
class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    double add(int a, int b) {
        return a + b;
    }
}
```

This produces a compilation error because both methods have the same signature.

---

## 4. Method Overloading with Different Parameters

A method can be overloaded by changing the number of parameters.

### Example

```java
class Display {

    void show() {
        System.out.println("No parameters.");
    }

    void show(int a) {
        System.out.println("One parameter: " + a);
    }

    void show(int a, int b) {
        System.out.println("Two parameters: " + a + ", " + b);
    }
}
```

### Explanation

- `show()` accepts zero parameters.
- `show(int a)` accepts one parameter.
- `show(int a, int b)` accepts two parameters.

The compiler selects the matching method based on the method call.

---

## 5. Method Overloading with Different Data Types

Methods can also be overloaded by changing parameter data types.

### Example

```java
class Display {

    void show(int value) {
        System.out.println("Integer: " + value);
    }

    void show(double value) {
        System.out.println("Double: " + value);
    }

    void show(String value) {
        System.out.println("String: " + value);
    }
}
```

### Explanation

Each method accepts a different data type.

The compiler selects the most appropriate applicable method.

---

## 6. Method Overloading with Type Promotion

Java supports automatic type promotion during method overloading.

When an exact matching method is unavailable, Java may promote a smaller primitive data type to a larger compatible type.

### Primitive Type Promotion Order

```text
byte → short → int → long → float → double
```

`char` can also be promoted to `int`, `long`, `float`, or `double`.

### Example

```java
class Display {

    void show(int value) {
        System.out.println("Integer method.");
    }

    void show(double value) {
        System.out.println("Double method.");
    }

    public static void main(String[] args) {

        Display display = new Display();

        display.show(10);
        display.show(10.5);
        display.show('A');
    }
}
```

Output:

```text
Integer method.
Double method.
Integer method.
```

### Explanation

- `10` is an int, so the int method executes.
- `10.5` is a double, so the double method executes.
- `'A'` is a char, which can be promoted to int.

### Important Point

Java generally prefers an exact applicable match over widening conversion.

---

## 7. Method Overloading Using Varargs

Varargs means Variable Arguments.

It allows a method to accept zero or more arguments of the same declared type.

Syntax:

```java
returnType methodName(dataType... variableName)
```

### Example

```java
class Calculator {

    int add(int... numbers) {

        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        return sum;
    }
}
```

Method calls:

```java
Calculator calculator = new Calculator();

System.out.println(calculator.add(10, 20));
System.out.println(calculator.add(10, 20, 30));
System.out.println(calculator.add(10, 20, 30, 40));
```

Output:

```text
30
60
100
```

### Important Rules

- A method can have only one varargs parameter.
- The varargs parameter must be the last parameter.
- A varargs parameter can accept zero or more arguments.
- Varargs is internally treated as an array.

---

## 8. Method Overloading Ambiguity

Method overloading ambiguity occurs when the compiler cannot determine which overloaded method is the most appropriate match.

### Example

```java
class Display {

    void show(String value) {
        System.out.println("String method.");
    }

    void show(StringBuilder value) {
        System.out.println("StringBuilder method.");
    }

    public static void main(String[] args) {

        Display display = new Display();

        display.show(null);
    }
}
```

This produces a compilation error.

### Why?

The `null` value can be passed to both String and StringBuilder because both are reference types.

Neither type is more specific than the other.

Therefore, the compiler cannot choose one method.

### Another Important Example

```java
class Display {

    void show(int value) {
        System.out.println("Integer method.");
    }

    void show(long value) {
        System.out.println("Long method.");
    }

    public static void main(String[] args) {

        Display display = new Display();

        display.show(10);
    }
}
```

Output:

```text
Integer method.
```

The exact match is preferred over widening.

---

## 9. Method Overriding

Method overriding occurs when a child class provides its own implementation of an inherited instance method.

It is an example of runtime polymorphism.

### Example

```java
class Animal {

    void makeSound() {
        System.out.println("Animal makes a sound.");
    }
}

class Dog extends Animal {

    @Override
    void makeSound() {
        System.out.println("Dog barks.");
    }
}
```

### Explanation

- Animal defines `makeSound()`.
- Dog inherits Animal.
- Dog provides its own implementation.
- The child implementation is executed when the method is called on a Dog object.

### Why Use @Override?

`@Override` is an annotation that tells the compiler that a method is intended to override an inherited method.

It helps detect mistakes in method signatures.

---

## 10. Rules of Method Overriding

Important rules:

1. The child class must inherit the parent class method.
2. The method name must be the same.
3. The parameter list must be the same.
4. The return type must be the same or covariant.
5. The access level cannot be more restrictive.
6. Private methods cannot be overridden.
7. Static methods are hidden, not overridden.
8. Final methods cannot be overridden.
9. Constructors cannot be overridden.
10. Checked exceptions cannot be broader than those allowed by the overridden method.

### Example: Access Modifier Rule

```java
class Parent {

    public void display() {
        System.out.println("Parent method.");
    }
}

class Child extends Parent {

    @Override
    public void display() {
        System.out.println("Child method.");
    }
}
```

A public method cannot be overridden with protected or private access because that would reduce accessibility.

---

## 11. Runtime Method Resolution

Runtime method resolution means the JVM determines which overridden instance method should execute based on the actual object.

### Example

```java
class Animal {

    void makeSound() {
        System.out.println("Animal sound.");
    }
}

class Dog extends Animal {

    @Override
    void makeSound() {
        System.out.println("Dog barks.");
    }
}

class Cat extends Animal {

    @Override
    void makeSound() {
        System.out.println("Cat meows.");
    }
}
```

```java
Animal animal = new Dog();

animal.makeSound();

animal = new Cat();

animal.makeSound();
```

Output:

```text
Dog barks.
Cat meows.
```

### Important Concept

Two types matter:

- Reference type: Determines which members are accessible at compile time.
- Actual object type: Determines which overridden instance method executes at runtime.

---

## 12. Dynamic Method Dispatch

Dynamic Method Dispatch is the mechanism through which an overridden method call is resolved at runtime.

It is a major feature of runtime polymorphism.

### Example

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

Output:

```text
Dog barks.
Cat meows.
```

### Key Points

- A parent reference can refer to a child object.
- The overridden instance method is selected at runtime.
- It supports flexible and extensible application design.

---

## 13. Upcasting and Runtime Polymorphism

Upcasting means assigning a child class object to a parent class reference.

It happens implicitly.

### Example

```java
class Animal {

    void eat() {
        System.out.println("Animal is eating.");
    }
}

class Dog extends Animal {

    @Override
    void eat() {
        System.out.println("Dog is eating.");
    }

    void bark() {
        System.out.println("Dog is barking.");
    }
}
```

```java
Animal animal = new Dog();

animal.eat();
```

Output:

```text
Dog is eating.
```

### Important Points

- Upcasting is automatic.
- The reference type controls member accessibility.
- The actual object controls overridden instance method execution.
- Child-specific methods cannot be directly called through a parent reference.

For example:

```java
animal.bark();
```

This produces a compilation error because `bark()` is not declared in Animal.

---

## 14. Static Method Hiding

Static methods belong to the class rather than individual objects.

When a child class defines a static method with the same signature as an inherited static method, it is called method hiding.

It is not method overriding.

### Example

```java
class Parent {

    static void display() {
        System.out.println("Parent static method.");
    }
}

class Child extends Parent {

    static void display() {
        System.out.println("Child static method.");
    }
}
```

```java
Parent reference = new Child();

reference.display();
```

Output:

```text
Parent static method.
```

### Why?

Static method calls are resolved using the reference type, not the actual object type.

### Static Method Hiding vs Method Overriding

| Method Hiding | Method Overriding |
|---|---|
| Applies to static methods | Applies to instance methods |
| Resolved using reference type | Resolved using actual object type |
| Compile-time method selection | Runtime method selection |
| Does not support runtime polymorphism | Supports runtime polymorphism |

---

## 15. Covariant Return Types

Covariant return types allow an overriding method to return a more specific reference type than the return type of the parent method.

### Example

```java
class Animal {
}

class Dog extends Animal {
}

class Parent {

    Animal getObject() {
        return new Animal();
    }
}

class Child extends Parent {

    @Override
    Dog getObject() {
        return new Dog();
    }
}
```

### Explanation

- Parent method returns Animal.
- Child method returns Dog.
- Dog is a subclass of Animal.
- Therefore, Dog is a valid covariant return type.

### Important Points

- Covariant return types apply to reference types.
- The child return type must be a subtype of the parent return type.
- Primitive return types cannot be covariant.

---

## 16. Polymorphism with Abstract Classes

An abstract class cannot be instantiated directly.

It can contain abstract and concrete methods.

A child class must implement inherited abstract methods unless the child class is also abstract.

### Example

```java
abstract class Shape {

    abstract void calculateArea();
}

class Circle extends Shape {

    double radius = 5;

    @Override
    void calculateArea() {

        double area = 3.14 * radius * radius;

        System.out.println("Circle Area: " + area);
    }
}

class Rectangle extends Shape {

    int length = 10;
    int breadth = 5;

    @Override
    void calculateArea() {

        int area = length * breadth;

        System.out.println("Rectangle Area: " + area);
    }
}
```

```java
Shape shape = new Circle();

shape.calculateArea();

shape = new Rectangle();

shape.calculateArea();
```

Output:

```text
Circle Area: 78.5
Rectangle Area: 50
```

### Key Points

- Abstract classes support runtime polymorphism.
- They can contain common implementation.
- Child classes provide specific implementations.

---

## 17. Polymorphism with Interfaces

An interface defines a contract that implementing classes must follow.

Different classes can implement the same interface differently.

### Example

```java
interface Payment {

    void pay(double amount);
}

class UPI implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("UPI payment: " + amount);
    }
}

class CreditCard implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Credit card payment: " + amount);
    }
}
```

```java
Payment payment = new UPI();

payment.pay(1000);

payment = new CreditCard();

payment.pay(2000);
```

Output:

```text
UPI payment: 1000.0
Credit card payment: 2000.0
```

### Advantages

- Loose coupling.
- Flexible implementations.
- Easier testing.
- Easier maintenance.
- Supports extensible application design.

---

## 18. Polymorphism and Constructors

Constructors are not overridden because constructors are not inherited.

However, constructor execution can involve inheritance.

### Example

```java
class Parent {

    Parent() {
        System.out.println("Parent constructor.");
    }
}

class Child extends Parent {

    Child() {
        System.out.println("Child constructor.");
    }
}
```

```java
Child child = new Child();
```

Output:

```text
Parent constructor.
Child constructor.
```

### Important Points

- Constructors cannot be overridden.
- Constructors can be overloaded.
- Parent constructors execute before child constructors.
- Runtime polymorphism does not apply to constructors.

---

## 19. Polymorphism with Fields

Variables or fields are not overridden in Java.

If a child class declares a field with the same name as a parent field, it hides the parent field.

Field access is determined by the reference type.

### Example

```java
class Parent {

    String name = "Parent";
}

class Child extends Parent {

    String name = "Child";
}
```

```java
Parent reference = new Child();

System.out.println(reference.name);
```

Output:

```text
Parent
```

### Explanation

Although the actual object is Child, the reference type is Parent.

Therefore, the Parent field is accessed.

### Important Difference

- Instance methods support runtime overriding.
- Fields do not support runtime overriding.
- Field access depends on the reference type.

---

## 20. Limitations of Polymorphism

Polymorphism is useful, but it has some limitations.

1. Parent references cannot directly access child-specific members.
2. Runtime polymorphism requires an appropriate inheritance or interface relationship.
3. Incorrect downcasting can cause ClassCastException.
4. Overloading can sometimes create ambiguity.
5. Excessive abstraction can make code harder to understand.
6. Runtime method dispatch adds some complexity to debugging.

### Example: ClassCastException

```java
class Animal {
}

class Dog extends Animal {
}

class Cat extends Animal {
}
```

```java
Animal animal = new Dog();

Cat cat = (Cat) animal;
```

This compiles but throws ClassCastException at runtime because the actual object is Dog, not Cat.

A safe approach is to check the object's type before casting.

```java
if (animal instanceof Cat) {
    Cat cat = (Cat) animal;
}
```

---

## 21. Real-World Applications of Polymorphism

Polymorphism is widely used in software development.

### 1. Payment Systems

Different payment methods can implement the same payment interface.

Examples:
- UPI
- Credit Card
- Debit Card
- Net Banking

### 2. Banking Systems

Different account types can provide different implementations of common operations.

Examples:
- Savings Account
- Current Account
- Salary Account

### 3. E-Commerce Applications

Different delivery methods can implement a common delivery interface.

Examples:
- Standard Delivery
- Express Delivery
- Same-Day Delivery

### 4. Shape Applications

Different shapes can implement the same area calculation method.

Examples:
- Circle
- Rectangle
- Triangle

### 5. Backend Development

Polymorphism helps build flexible services and interchangeable implementations.

For example, Spring applications frequently use interfaces and dependency injection to work with different implementations.

---

## 22. Polymorphism vs Inheritance

| Polymorphism | Inheritance |
|---|---|
| One name, many forms | One class acquires features of another |
| Focuses on different behaviors | Focuses on code reuse and class relationships |
| Achieved through overloading and overriding | Achieved using extends and implements |
| Supports flexible method behavior | Establishes parent-child relationships |
| Can use interfaces and abstract classes | Uses class inheritance and interface implementation |

### Example

Inheritance establishes that Dog is an Animal.

Polymorphism allows an Animal reference to invoke Dog's overridden method.

---

## 23. Polymorphism vs Method Overloading

| Polymorphism | Method Overloading |
|---|---|
| Broad OOP concept | A specific Java technique |
| Includes compile-time and runtime forms | Provides compile-time polymorphism |
| Can involve overloading and overriding | Uses same method name with different parameter lists |
| Can work through inheritance and interfaces | Can occur within a single class |

---

## 24. Compile-Time vs Runtime Polymorphism

| Feature | Compile-Time | Runtime |
|---|---|---|
| Also called | Static polymorphism | Dynamic polymorphism |
| Achieved through | Method overloading | Method overriding |
| Method selection | Compile time | Runtime |
| Inheritance required | No | Yes, or interface implementation |
| Binding | Early binding | Dynamic binding |
| Main purpose | Multiple method signatures | Different implementations |

---

## 25. Important Interview Notes

1. Java supports compile-time and runtime polymorphism.
2. Method overloading is compile-time polymorphism.
3. Method overriding is runtime polymorphism.
4. Constructors cannot be overridden.
5. Static methods are hidden, not overridden.
6. Private methods cannot be overridden.
7. Final methods cannot be overridden.
8. Fields are hidden, not overridden.
9. Covariant return types are allowed in method overriding.
10. A parent reference can point to a child object.
11. The reference type controls member accessibility.
12. The actual object type controls overridden instance method execution.
13. Method overloading cannot be achieved by changing only the return type.
14. Varargs allows methods to accept a variable number of arguments.
15. An incorrect downcast can throw ClassCastException.
16. Interfaces are commonly used to implement flexible polymorphic designs.

---

## 26. Final Summary

Polymorphism is a fundamental OOP concept that allows Java methods and references to represent multiple behaviors.

### Main Concepts

- Compile-Time Polymorphism
- Runtime Polymorphism
- Method Overloading
- Method Overriding
- Type Promotion
- Varargs
- Overloading Ambiguity
- Dynamic Method Dispatch
- Static Method Hiding
- Covariant Return Types
- Polymorphism with Abstract Classes
- Polymorphism with Interfaces
- Polymorphism with Constructors
- Polymorphism with Fields

**Goal:** Understand how Java selects methods, how objects behave through parent references, and how polymorphism helps build flexible and maintainable applications.