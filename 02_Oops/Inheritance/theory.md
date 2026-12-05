# Inheritance in Java – Complete Theory

## 1. Introduction to Inheritance

Inheritance is one of the four fundamental pillars of Object-Oriented Programming (OOP).

It is a mechanism in Java through which one class acquires the accessible properties and methods of another class.

Inheritance allows us to reuse existing code instead of writing the same code repeatedly.

### Example

```java
class Animal {

    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {

    void bark() {
        System.out.println("Dog is barking");
    }
}

public class Main {

    public static void main(String[] args) {

        Dog dog = new Dog();

        dog.eat();
        dog.bark();
    }
}
```

**Output:**

```text
Animal is eating
Dog is barking
```

### Explanation

- `Animal` is the parent class.
- `Dog` is the child class.
- `extends` is used to establish inheritance.
- The `Dog` class can use the accessible `eat()` method inherited from `Animal`.
- The `Dog` class also has its own `bark()` method.

---

## 2. Parent Class and Child Class

In inheritance, classes have different roles.

### Parent Class

A parent class is the class whose accessible properties and methods are inherited by another class.

It is also known as:

- Superclass
- Base class

### Child Class

A child class is the class that inherits accessible properties and methods from another class.

It is also known as:

- Subclass
- Derived class

### Example

```java
class Employee {

    String name = "Tanisha";

    void work() {
        System.out.println("Employee is working");
    }
}

class Developer extends Employee {

    void writeCode() {
        System.out.println("Developer is writing code");
    }
}
```

Here:

- `Employee` is the parent class.
- `Developer` is the child class.
- `name` and `work()` are inherited by `Developer`.

---

## 3. extends Keyword

The `extends` keyword is used to establish inheritance between classes.

### Syntax

```java
class ChildClass extends ParentClass {

    // Child class members
}
```

### Example

```java
class Vehicle {

    void start() {
        System.out.println("Vehicle started");
    }
}

class Car extends Vehicle {

    void drive() {
        System.out.println("Car is driving");
    }
}
```

The `Car` class inherits the accessible members of `Vehicle`.

### Important Points

- Java uses `extends` for class inheritance.
- A class can directly extend only one class.
- A child class can add its own fields and methods.
- A child class can override eligible inherited methods.
- Constructors are not inherited.

---

## 4. Types of Inheritance

Java class inheritance is commonly explained using five structural types.

1. Single Inheritance
2. Multilevel Inheritance
3. Hierarchical Inheritance
4. Multiple Inheritance
5. Hybrid Inheritance

Java supports single, multilevel and hierarchical inheritance through classes.

Multiple and hybrid inheritance involving multiple parent classes are not directly supported through Java classes. Some forms can be achieved using interfaces.

---

## 5. Single Inheritance

Single inheritance occurs when one child class inherits from one parent class.

### Structure

```text
Parent
   |
 Child
```

### Example

```java
class Animal {

    void eat() {
        System.out.println("Animal eats food");
    }
}

class Dog extends Animal {

    void bark() {
        System.out.println("Dog barks");
    }
}
```

### Explanation

- `Dog` inherits from `Animal`.
- `Dog` can access the inherited `eat()` method.
- `Dog` also defines its own `bark()` method.

---

## 6. Multilevel Inheritance

Multilevel inheritance occurs when a class inherits from another child class, creating a chain of inheritance.

### Structure

```text
Grandparent
     |
   Parent
     |
    Child
```

### Example

```java
class Animal {

    void eat() {
        System.out.println("Animal eats");
    }
}

class Dog extends Animal {

    void bark() {
        System.out.println("Dog barks");
    }
}

class Puppy extends Dog {

    void play() {
        System.out.println("Puppy plays");
    }
}
```

### Explanation

- `Dog` inherits from `Animal`.
- `Puppy` inherits from `Dog`.
- `Puppy` can access eligible inherited methods from both `Dog` and `Animal`.

---

## 7. Hierarchical Inheritance

Hierarchical inheritance occurs when multiple child classes inherit from the same parent class.

### Structure

```text
       Parent
       /    \
   Child1  Child2
```

### Example

```java
class Animal {

    void eat() {
        System.out.println("Animal eats");
    }
}

class Dog extends Animal {

    void bark() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {

    void meow() {
        System.out.println("Cat meows");
    }
}
```

### Explanation

- `Animal` is the common parent class.
- `Dog` and `Cat` inherit from `Animal`.
- Both child classes can access the inherited `eat()` method.

---

## 8. Multiple Inheritance

Multiple inheritance occurs when one child class inherits from more than one parent class.

### Structure

```text
Parent1    Parent2
    \       /
      Child
```

Java does not support multiple inheritance through classes.

### Invalid Example

```java
class A {

    void display() {
        System.out.println("Class A");
    }
}

class B {

    void display() {
        System.out.println("Class B");
    }
}

// Invalid Java syntax

class C extends A, B {

}
```

### Why Java Does Not Support Multiple Class Inheritance

One important reason is the Diamond Problem.

### Diamond Problem

Suppose two parent classes contain methods with the same signature, and one child class attempts to inherit both.

The compiler may face ambiguity about which implementation should be used.

```text
       A
      / \
     B   C
      \ /
       D
```

Java avoids this ambiguity by not allowing a class to extend multiple classes.

---

## 9. Hybrid Inheritance

Hybrid inheritance is a combination of two or more types of inheritance.

For example, a combination of hierarchical and multiple inheritance.

Java does not support hybrid inheritance through classes when it requires multiple class inheritance.

However, hybrid structures can be implemented using interfaces.

### Example

```java
interface Camera {

    void takePhoto();
}

interface MusicPlayer {

    void playMusic();
}

class Smartphone implements Camera, MusicPlayer {

    public void takePhoto() {
        System.out.println("Taking photo");
    }

    public void playMusic() {
        System.out.println("Playing music");
    }
}
```

Here, one class implements multiple interfaces.

---

## 10. Constructor Execution in Inheritance

Constructors are not inherited by child classes.

However, when a child class object is created, its parent class constructor executes first.

### Example

```java
class Parent {

    Parent() {
        System.out.println("Parent constructor");
    }
}

class Child extends Parent {

    Child() {
        System.out.println("Child constructor");
    }
}

public class Main {

    public static void main(String[] args) {

        Child obj = new Child();
    }
}
```

**Output:**

```text
Parent constructor
Child constructor
```

### Explanation

When `new Child()` executes:

1. The parent constructor executes first.
2. The child constructor executes afterward.

This ensures that the inherited part of the object is initialized before the child-specific part.

---

## 11. super Keyword

The `super` keyword refers to the immediate parent class object portion of the current child object.

It is used to access parent class members.

Three common uses:

1. Access parent class variables.
2. Call parent class methods.
3. Call parent class constructors.

### 11.1 Access Parent Class Variables

```java
class Parent {

    int number = 10;
}

class Child extends Parent {

    int number = 20;

    void display() {

        System.out.println(number);
        System.out.println(super.number);
    }
}
```

**Output:**

```text
20
10
```

`number` accesses the child variable.

`super.number` accesses the parent variable.

### 11.2 Call Parent Class Methods

```java
class Parent {

    void display() {
        System.out.println("Parent method");
    }
}

class Child extends Parent {

    void display() {

        super.display();

        System.out.println("Child method");
    }
}
```

**Output:**

```text
Parent method
Child method
```

### 11.3 Call Parent Class Constructor

```java
class Parent {

    Parent() {
        System.out.println("Parent constructor");
    }
}

class Child extends Parent {

    Child() {

        super();

        System.out.println("Child constructor");
    }
}
```

**Output:**

```text
Parent constructor
Child constructor
```

### Important Rules

- `super()` calls the immediate parent class constructor.
- `super()` must be the first statement in a constructor.
- If no constructor invocation is explicitly written, Java inserts an implicit no-argument `super()` call when applicable.
- `this()` and `super()` cannot both be used as explicit constructor invocations in the same constructor.
- `super` cannot directly access private parent members.

---

## 12. Constructor Chaining Using super()

Constructor chaining means calling one constructor from another constructor.

In inheritance, `super()` is used to invoke a parent class constructor.

### Example

```java
class Person {

    String name;

    Person(String name) {

        this.name = name;

        System.out.println("Person constructor");
    }
}

class Student extends Person {

    int age;

    Student(String name, int age) {

        super(name);

        this.age = age;

        System.out.println("Student constructor");
    }
}
```

### Explanation

- `Student` calls the parameterized constructor of `Person`.
- `super(name)` passes the name to the parent constructor.
- The parent constructor executes before the child constructor body.

---

## 13. Method Overriding

Method overriding occurs when a child class provides its own implementation of an inherited instance method.

The overriding method must have the same method signature, subject to Java's overriding rules.

### Example

```java
class Animal {

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}
```

**Output:**

```text
Dog barks
```

### Explanation

- `Animal` defines the `sound()` method.
- `Dog` overrides the inherited method.
- The `@Override` annotation tells the compiler that overriding is intended.

### Important Rules of Method Overriding

- The method name and parameter list must match.
- The return type must be the same or covariant.
- The overriding method cannot reduce visibility.
- Static methods are hidden, not overridden.
- Private methods are not overridden.
- Final methods cannot be overridden.
- Constructors cannot be overridden.
- Checked exceptions must follow overriding restrictions.

---

## 14. Runtime Polymorphism

Runtime polymorphism occurs when an overridden method is selected at runtime based on the actual object.

It is achieved through method overriding and dynamic method dispatch.

### Example

```java
class Animal {

    void sound() {
        System.out.println("Animal makes a sound");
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

        Animal animal = new Dog();

        animal.sound();
    }
}
```

**Output:**

```text
Dog barks
```

### Explanation

- The reference type is `Animal`.
- The actual object type is `Dog`.
- The overridden `Dog.sound()` method executes.

The method implementation is determined by the actual object's class at runtime.

---

## 15. Upcasting

Upcasting means converting a child class reference into a parent class reference.

It can happen implicitly.

### Example

```java
class Animal {

    void eat() {
        System.out.println("Animal eats");
    }
}

class Dog extends Animal {

    void bark() {
        System.out.println("Dog barks");
    }
}

public class Main {

    public static void main(String[] args) {

        Animal animal = new Dog();

        animal.eat();
    }
}
```

### Explanation

- `Dog` is a child class of `Animal`.
- A `Dog` object can be referred to using an `Animal` reference.
- Upcasting is generally safe.
- Through the parent reference, only members accessible through the parent type can be called directly.

---

## 16. Downcasting

Downcasting means converting a parent class reference into a child class reference.

It requires an explicit cast.

### Example

```java
class Animal {

    void eat() {
        System.out.println("Animal eats");
    }
}

class Dog extends Animal {

    void bark() {
        System.out.println("Dog barks");
    }
}

public class Main {

    public static void main(String[] args) {

        Animal animal = new Dog();

        Dog dog = (Dog) animal;

        dog.bark();
    }
}
```

**Output:**

```text
Dog barks
```

### Important Points

- Downcasting requires an explicit cast.
- The actual object must be compatible with the target type.
- An invalid downcast causes `ClassCastException` at runtime.
- Use `instanceof` to check the object's type before casting when necessary.

---

## 17. instanceof Operator

The `instanceof` operator checks whether an object is an instance of a particular class or implements a particular interface.

It returns a boolean value.

### Example

```java
class Animal {
}

class Dog extends Animal {
}

public class Main {

    public static void main(String[] args) {

        Animal animal = new Dog();

        System.out.println(animal instanceof Animal);
        System.out.println(animal instanceof Dog);
    }
}
```

**Output:**

```text
true
true
```

### Explanation

The actual object is `Dog`.

Since `Dog` extends `Animal`, the object is an instance of both types.

---

## 18. Inheritance and Access Modifiers

Access modifiers control the visibility of class members.

| Modifier | Same Class | Same Package | Subclass in Different Package | Other Classes |
|---|---|---|---|---|
| private | Yes | No | No | No |
| default | Yes | Yes | No | No |
| protected | Yes | Yes | Yes, subject to access rules | No |
| public | Yes | Yes | Yes | Yes |

### Important Points

- Private members are not directly accessible in child classes.
- Default members are accessible within the same package.
- Protected members are accessible in subclasses, including subclasses in other packages, subject to Java's protected-access rules.
- Public members are accessible wherever their declaring class is accessible.

A child class can use public or protected parent methods to work with private parent data.

---

## 19. IS-A Relationship

Inheritance represents an IS-A relationship.

It means that a child class is a specialized type of its parent class.

### Example

```java
class Animal {
}

class Dog extends Animal {
}
```

A Dog IS-A Animal.

A Car IS-A Vehicle.

A Developer IS-A Employee.

### Important Point

Inheritance should represent a genuine IS-A relationship, not just code reuse.

---

## 20. Composition vs Inheritance

Composition and inheritance are two different ways to establish relationships between classes.

### Inheritance

Inheritance represents an IS-A relationship.

Example:

A Dog IS-A Animal.

### Composition

Composition represents a HAS-A relationship.

Example:

A Car HAS-A Engine.

### Example of Composition

```java
class Engine {

    void start() {
        System.out.println("Engine started");
    }
}

class Car {

    private Engine engine = new Engine();

    void startCar() {
        engine.start();
        System.out.println("Car started");
    }
}
```

### Comparison

| Inheritance | Composition |
|---|---|
| IS-A relationship | HAS-A relationship |
| Uses extends | Uses object references |
| Creates a class hierarchy | Combines objects |
| Can tightly couple child and parent classes | Often provides more flexibility |
| Supports method overriding | Supports delegation |

### When to Use

Use inheritance when a genuine IS-A relationship exists.

Use composition when one object needs to use the functionality of another object.

---

## 21. Advantages of Inheritance

1. Code reusability.
2. Reduces code duplication.
3. Supports method overriding.
4. Enables runtime polymorphism.
5. Improves code organization.
6. Makes extending existing functionality easier.

## 22. Disadvantages of Inheritance

1. Can increase coupling between classes.
2. Deep inheritance hierarchies become difficult to understand.
3. Changes in parent classes may affect child classes.
4. Inappropriate inheritance can make code harder to maintain.
5. It can reduce flexibility compared with composition.

---

## 23. Important Interview Concepts

### Inheritance vs Method Overriding

Inheritance allows a child class to acquire accessible parent members.

Method overriding allows a child class to provide a different implementation of an inherited instance method.

### Inheritance vs Polymorphism

Inheritance establishes a class relationship.

Polymorphism allows the same interface or method call to behave differently depending on the actual object or implementation.

### Why Are Constructors Not Inherited?

Constructors initialize objects of their own class. A child class has its own constructor, which invokes a parent constructor as part of initialization.

### Can We Override a Static Method?

No. Static methods belong to the class and are hidden when a child class declares a compatible static method.

### Can We Override a Private Method?

No. Private methods are not inherited as accessible methods and cannot be overridden.

### Can We Override a Final Method?

No. A final method cannot be overridden.

### Can an Abstract Class Be Inherited?

Yes. A concrete child class must implement all inherited abstract methods unless it is also abstract.

### Can an Interface Extend Another Interface?

Yes. An interface can extend one or multiple interfaces.

### Can a Class Extend Multiple Classes?

No. A Java class can directly extend only one class.

---

## 24. Key Takeaways

- Inheritance is one of the four pillars of OOP.
- Java uses `extends` for class inheritance.
- Java supports single, multilevel and hierarchical class inheritance.
- Java does not support multiple inheritance through classes.
- Constructors are not inherited.
- The parent constructor executes before the child constructor.
- `super` accesses the immediate parent class.
- Method overriding enables runtime polymorphism.
- Upcasting is implicit and generally safe.
- Downcasting requires an explicit cast.
- `instanceof` checks object compatibility.
- Inheritance represents an IS-A relationship.
- Composition represents a HAS-A relationship.