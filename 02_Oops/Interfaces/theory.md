# Java Interfaces – Complete Theory

## 1. Introduction to Interfaces

An interface in Java is a blueprint that defines a contract for classes.

It specifies what a class must do, but generally does not specify how the class should do it.

- Interfaces are declared using the `interface` keyword.
- Classes implement interfaces using the `implements` keyword.
- Interfaces are primarily used to achieve abstraction.
- A class can implement multiple interfaces.
- Interfaces support multiple inheritance of type.

### Example

```java
interface Animal {

    void sound();

}

class Dog implements Animal {

    @Override
    public void sound() {
        System.out.println("Dog barks.");
    }

}

public class Main {

    public static void main(String[] args) {

        Dog dog = new Dog();

        dog.sound();

    }
}
```

**Output:**

```text
Dog barks.
```

## 2. Declaring an Interface

An interface is declared using the `interface` keyword.

### Syntax

```java
interface InterfaceName {

    // Abstract methods
    void methodName();

}
```

### Example

```java
interface Vehicle {

    void start();

    void stop();

}
```

### Important Points

- An interface is declared using the `interface` keyword.
- An interface can contain abstract methods.
- An interface can contain default and static methods.
- An interface cannot be instantiated directly.

## 3. Implementing an Interface Using `implements`

A class uses the `implements` keyword to implement an interface.

The implementing class must provide implementations for all inherited abstract methods unless the class itself is declared abstract.

### Example

```java
interface Animal {

    void sound();

}

class Cat implements Animal {

    @Override
    public void sound() {
        System.out.println("Cat meows.");
    }

}
```

### Important Points

- Use `implements` to implement an interface.
- Implemented abstract methods must be `public`.
- A class can implement multiple interfaces.
- An abstract class can implement an interface without implementing all its abstract methods.

## 4. Implementing Multiple Interfaces

Java allows a class to implement multiple interfaces.

This provides multiple inheritance of type.

### Example

```java
interface Camera {

    void takePhoto();

}

interface MusicPlayer {

    void playMusic();

}

class Smartphone implements Camera, MusicPlayer {

    @Override
    public void takePhoto() {
        System.out.println("Taking a photo.");
    }

    @Override
    public void playMusic() {
        System.out.println("Playing music.");
    }

}
```

### Important Points

- A class can implement multiple interfaces.
- Separate interface names are separated by commas.
- The class must implement all inherited abstract methods unless declared abstract.
- This feature supports multiple inheritance of type.

## 5. Interface Variables and Constants

Every variable declared inside an interface is implicitly:

- `public`
- `static`
- `final`

Therefore, interface variables are constants.

### Example

```java
interface Configuration {

    int MAX_USERS = 100;

}

public class Main {

    public static void main(String[] args) {

        System.out.println(Configuration.MAX_USERS);

    }
}
```

**Output:**

```text
100
```

### Equivalent Declaration

```java
interface Configuration {

    public static final int MAX_USERS = 100;

}
```

### Important Points

- Interface variables must be initialized when declared.
- Their values cannot be changed.
- They belong to the interface, not individual objects.
- They can be accessed using the interface name.

## 6. Abstract Methods in Interfaces

By default, methods declared inside an interface without a body are implicitly `public` and `abstract`.

### Example

```java
interface Payment {

    void pay(double amount);

}
```

### Equivalent Declaration

```java
interface Payment {

    public abstract void pay(double amount);

}
```

### Important Points

- Abstract methods do not have method bodies.
- They must be implemented by a concrete implementing class.
- Their access modifier is implicitly `public`.
- An implementing method cannot reduce the visibility of the interface method.

## 7. Default Methods in Interfaces

Java 8 introduced default methods.

A default method is a method inside an interface that has a method body and uses the `default` keyword.

### Example

```java
interface Vehicle {

    default void start() {
        System.out.println("Vehicle is starting.");
    }

}

class Car implements Vehicle {
}

public class Main {

    public static void main(String[] args) {

        Car car = new Car();

        car.start();

    }
}
```

**Output:**

```text
Vehicle is starting.
```

### Important Points

- Default methods have a method body.
- Implementing classes inherit them.
- A class can override a default method.
- Default methods help add functionality to existing interfaces without forcing every implementing class to implement the new method.

## 8. Static Methods in Interfaces

Java 8 introduced static methods in interfaces.

A static method belongs to the interface itself.

### Example

```java
interface Calculator {

    static int add(int a, int b) {
        return a + b;
    }

}

public class Main {

    public static void main(String[] args) {

        int result = Calculator.add(10, 20);

        System.out.println(result);

    }
}
```

**Output:**

```text
30
```

### Important Points

- Static interface methods have a method body.
- They are called using the interface name.
- They are not inherited as instance methods by implementing classes.
- They cannot be overridden like instance methods.

## 9. Private Methods in Interfaces

Java 9 introduced private methods in interfaces.

Private methods help avoid duplicate code inside default and static methods.

### Example

```java
interface Notification {

    private void displayMessage() {
        System.out.println("Sending notification.");
    }

    default void send() {
        displayMessage();
    }

}

class EmailNotification implements Notification {
}

public class Main {

    public static void main(String[] args) {

        EmailNotification email = new EmailNotification();

        email.send();

    }
}
```

**Output:**

```text
Sending notification.
```

### Important Points

- Private interface methods must have a method body.
- They cannot be accessed directly by implementing classes.
- They can be used internally by other methods of the interface.
- They help reuse code within an interface.

## 10. Interface Inheritance Using `extends`

An interface can inherit another interface using the `extends` keyword.

### Example

```java
interface Animal {

    void eat();

}

interface Dog extends Animal {

    void bark();

}

class Labrador implements Dog {

    @Override
    public void eat() {
        System.out.println("Dog eats food.");
    }

    @Override
    public void bark() {
        System.out.println("Dog barks.");
    }

}
```

### Important Points

- An interface uses `extends` to inherit another interface.
- A child interface inherits the abstract methods of its parent interface.
- A class implementing the child interface must implement all inherited abstract methods unless it is abstract.

## 11. Multiple Inheritance Through Interfaces

Java does not allow a class to extend multiple classes.

However, a class can implement multiple interfaces.

### Example

```java
interface A {

    void methodA();

}

interface B {

    void methodB();

}

class C implements A, B {

    @Override
    public void methodA() {
        System.out.println("Method A");
    }

    @Override
    public void methodB() {
        System.out.println("Method B");
    }

}
```

### Default Method Conflict

If two interfaces provide default methods with the same signature, the implementing class must resolve the conflict by overriding that method.

### Example

```java
interface A {

    default void show() {
        System.out.println("Interface A");
    }

}

interface B {

    default void show() {
        System.out.println("Interface B");
    }

}

class C implements A, B {

    @Override
    public void show() {
        System.out.println("Class C");
    }

}
```

**Output:**

```text
Class C
```

### Important Points

- A class can implement multiple interfaces.
- Multiple abstract method declarations with compatible signatures can share one implementation.
- Conflicting default methods must be resolved explicitly.
- Java provides rules to avoid ambiguity.

## 12. Functional Interfaces

A functional interface is an interface containing exactly one abstract method.

It can contain:

- Default methods
- Static methods
- Private methods
- Methods inherited from `Object` that do not count toward its single abstract method requirement.

The `@FunctionalInterface` annotation is used to indicate the intention to create a functional interface.

### Example

```java
@FunctionalInterface
interface Calculator {

    int add(int a, int b);

}
```

### Important Points

- It must have exactly one abstract method.
- It supports lambda expressions.
- It can have multiple default and static methods.
- The `@FunctionalInterface` annotation is optional but recommended.

## 13. Lambda Expressions with Functional Interfaces

Lambda expressions provide a shorter way to implement functional interfaces.

### Example Without Lambda

```java
@FunctionalInterface
interface Greeting {

    void sayHello();

}

public class Main {

    public static void main(String[] args) {

        Greeting greeting = new Greeting() {

            @Override
            public void sayHello() {
                System.out.println("Hello!");
            }

        };

        greeting.sayHello();

    }
}
```

### Example With Lambda

```java
@FunctionalInterface
interface Greeting {

    void sayHello();

}

public class Main {

    public static void main(String[] args) {

        Greeting greeting = () -> System.out.println("Hello!");

        greeting.sayHello();

    }
}
```

**Output:**

```text
Hello!
```

### Important Points

- Lambda expressions were introduced in Java 8.
- They provide a concise implementation of functional interfaces.
- They reduce boilerplate code.
- They are commonly used with collections and streams.

## 14. Marker Interfaces

A marker interface is an interface that does not declare any methods or fields.

It is used to indicate that a class has a particular property or capability.

### Example

```java
interface Important {
}

class Document implements Important {
}

public class Main {

    public static void main(String[] args) {

        Document document = new Document();

        if (document instanceof Important) {
            System.out.println("Important document.");
        }

    }
}
```

**Output:**

```text
Important document.
```

### Built-in Marker Interfaces

- `Serializable`
- `Cloneable`

### Important Points

- Marker interfaces have no declared methods or fields.
- They communicate metadata or a capability.
- Some Java APIs use them to identify special behavior.

## 15. Nested Interfaces

An interface declared inside another class or interface is called a nested interface.

### Example

```java
class Outer {

    interface Inner {

        void display();

    }

}

class Demo implements Outer.Inner {

    @Override
    public void display() {
        System.out.println("Nested Interface");
    }

}

public class Main {

    public static void main(String[] args) {

        Demo demo = new Demo();

        demo.display();

    }
}
```

**Output:**

```text
Nested Interface
```

### Important Points

- Nested interfaces help logically group related contracts.
- They can be declared inside classes or interfaces.
- A nested interface declared inside a class is implicitly static.
- A nested interface declared inside another interface is also implicitly public and static.

## 16. Interface vs Abstract Class

| Feature | Interface | Abstract Class |
|---|---|---|
| Declaration | `interface` | `abstract class` |
| Methods | Abstract, default, static, private | Abstract and concrete |
| Variables | `public static final` by default | Instance and static variables |
| Constructor | Cannot have constructors | Can have constructors |
| Multiple inheritance | A class can implement multiple interfaces | A class can extend only one class |
| Access modifiers | Abstract methods are public | Methods can use different access modifiers |
| State | Cannot have instance variables | Can maintain instance state |
| Purpose | Define a contract | Share state and behavior |

### When to Use an Interface

Use an interface when:

- Different classes need to follow the same contract.
- You need multiple inheritance of type.
- You want loose coupling.
- You want interchangeable implementations.

### When to Use an Abstract Class

Use an abstract class when:

- Related classes share common state.
- You want constructors.
- You want to share common implementation.
- You need protected or private instance members.

## 17. Real-World Applications of Interfaces

Interfaces are widely used in real-world software development.

### Example: Payment System

```java
interface Payment {

    void pay(double amount);

}

class CreditCardPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid using Credit Card: " + amount);
    }

}

class UPIPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid using UPI: " + amount);
    }

}

public class Main {

    public static void main(String[] args) {

        Payment payment = new CreditCardPayment();

        payment.pay(5000);

        payment = new UPIPayment();

        payment.pay(2000);

    }
}
```

**Output:**

```text
Paid using Credit Card: 5000.0
Paid using UPI: 2000.0
```

### Real-World Applications

- Payment processing systems
- Notification services
- Database connectivity
- Logging frameworks
- Authentication systems
- Dependency injection
- Spring Boot applications

## 18. Advantages of Interfaces

1. **Abstraction:** Interfaces hide implementation details.
2. **Loose Coupling:** Classes depend on contracts rather than concrete implementations.
3. **Multiple Inheritance of Type:** A class can implement multiple interfaces.
4. **Flexibility:** Different classes can provide different implementations.
5. **Maintainability:** Implementations can be changed without changing the interface contract.
6. **Testability:** Interfaces make it easier to create mock implementations for testing.
7. **Extensibility:** New implementations can be added without changing existing client code.

## 19. Limitations of Interfaces

1. Interfaces cannot have constructors.
2. Interfaces cannot maintain instance variables.
3. Interfaces cannot be instantiated directly.
4. Interface abstract methods must be implemented by concrete classes.
5. Interfaces cannot extend classes.
6. Conflicting default methods require explicit resolution.

## 20. Important Java Interface Rules

| Rule | Explanation |
|---|---|
| Declaration | Use `interface` |
| Implementation | Use `implements` |
| Interface inheritance | Use `extends` |
| Variables | Implicitly `public static final` |
| Abstract methods | Implicitly `public abstract` |
| Default methods | Introduced in Java 8 |
| Static methods | Introduced in Java 8 |
| Private methods | Introduced in Java 9 |
| Constructors | Not allowed |
| Object creation | Cannot instantiate directly |
| Multiple inheritance | Supported through interfaces |
| Functional interface | Exactly one abstract method |

## 21. Interface and Runtime Polymorphism

An interface reference can hold an object of any class that implements that interface.

When an overridden instance method is called, Java executes the implementation belonging to the actual object at runtime.

### Example

```java
interface Animal {

    void sound();

}

class Dog implements Animal {

    @Override
    public void sound() {
        System.out.println("Dog barks.");
    }

}

class Cat implements Animal {

    @Override
    public void sound() {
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

**Output:**

```text
Dog barks.
Cat meows.
```

### Important Points

- An interface reference can hold an implementing class object.
- The reference type determines which methods can be accessed directly.
- The actual object determines which overridden instance method executes.
- This supports runtime polymorphism.

## 22. Key Takeaways

- An interface defines a contract.
- Classes implement interfaces using `implements`.
- Interfaces can extend other interfaces using `extends`.
- A class can implement multiple interfaces.
- Interface variables are implicitly `public static final`.
- Abstract interface methods are implicitly `public abstract`.
- Default and static methods were introduced in Java 8.
- Private interface methods were introduced in Java 9.
- Functional interfaces support lambda expressions.
- Marker interfaces contain no declared methods or fields.
- Interfaces support multiple inheritance of type.
- Interfaces are important for abstraction and loose coupling.
- Interfaces are widely used in professional Java development and Spring Boot applications.