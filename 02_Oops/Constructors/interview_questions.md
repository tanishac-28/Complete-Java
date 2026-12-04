# Constructors in Java – Interview Questions

## 1. Basic Interview Questions

### Q1. What is a constructor in Java?

A constructor is a special member of a class used to initialize objects.

### Q2. Why do we use constructors?

Constructors initialize instance variables when an object is created and help ensure objects begin with the required state.

### Q3. What are the main rules of constructors?

- Constructor name must match the class name.
- A constructor has no return type.
- It is invoked during object creation.
- Constructors can be overloaded.
- Constructors cannot be overridden.

### Q4. What happens when an object is created?

- Memory is allocated for the object.
- Instance variables receive default values.
- Instance initializers and constructors execute in the prescribed initialization order.
- The object reference is returned after successful construction.

### Q5. What is a default constructor?

A constructor automatically provided by the compiler when the programmer does not declare any constructor.

### Q6. What is a no-argument constructor?

A constructor explicitly declared by a programmer that accepts no parameters.

### Q7. What is a parameterized constructor?

A constructor that accepts parameters to initialize an object's variables.

### Q8. Can a constructor have a return type?

No. A constructor cannot declare any return type, including `void`.

### Q9. Can constructors be overloaded?

Yes. A class can have multiple constructors with different parameter lists.

### Q10. Can constructors be inherited?

No. Constructors are not inherited by subclasses.

### Q11. Can constructors be overridden?

No. Constructor overriding is not supported in Java.

### Q12. Can a constructor be private?

Yes. Private constructors are commonly used in Singleton classes and utility classes.

### Q13. Can a constructor be static?

No. Constructors cannot be declared static.

### Q14. Can a constructor be final?

No. Constructors cannot be declared final.

### Q15. Can a constructor be abstract?

No. Constructors cannot be abstract.

---

## 2. Intermediate Interview Questions

### Q16. What is constructor overloading?

Constructor overloading means defining multiple constructors in the same class with different parameter lists.

### Q17. What is constructor chaining?

Constructor chaining means calling one constructor from another constructor.

### Q18. What is the purpose of `this()`?

`this()` calls another constructor in the same class.

### Q19. What is the purpose of `super()`?

`super()` calls the constructor of the immediate parent class.

### Q20. What is the difference between `this` and `this()`?

| this | this() |
|---|---|
| Refers to the current object. | Calls another constructor in the same class. |
| Can access instance members. | Used for constructor chaining. |
| Not restricted to the first statement. | Must be the first statement in a constructor when used. |

### Q21. What is the difference between `super` and `super()`?

| super | super() |
|---|---|
| Refers to the immediate parent class. | Calls the immediate parent class constructor. |
| Can access accessible parent members. | Used for constructor chaining in inheritance. |

### Q22. What happens if a constructor is not declared?

The compiler provides a default constructor if the class declares no constructor.

### Q23. What happens if we declare a parameterized constructor but do not declare a no-argument constructor?

The compiler does not provide a default no-argument constructor. Calling `new Student()` will produce a compilation error unless an accessible no-argument constructor exists.

### Q24. Can a constructor call another constructor?

Yes. It can use `this()` to call another constructor in the same class or `super()` to call a parent constructor.

### Q25. Can we use both `this()` and `super()` in the same constructor?

No. Both must be the first statement in a constructor, so they cannot both appear explicitly in the same constructor body.

### Q26. Can a constructor call itself?

A constructor cannot directly or indirectly invoke itself through a cycle of `this()` constructor calls. Such recursive constructor invocation causes a compilation error.

### Q27. Can a constructor be synchronized?

No. The `synchronized` modifier cannot be applied to constructors.

### Q28. Can a constructor throw an exception?

Yes. A constructor can declare and throw exceptions.

### Q29. Can we create an object without calling a constructor?

Under ordinary Java object creation using `new`, a constructor is invoked. Some specialized mechanisms, such as deserialization or low-level allocation APIs, can create objects without executing the usual constructor path.

### Q30. Does a constructor return an object?

A constructor does not have a declared return type. The `new` expression produces the reference to the successfully created object.

---

## 3. Tricky Code Output Questions

### Q31. What is the output?

```java
class Student {

    Student() {
        System.out.println("Constructor Called");
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();
        Student student2 = new Student();
    }
}
```

**Answer:**

```text
Constructor Called
Constructor Called
```

**Explanation:** The constructor executes every time a new object is created.

### Q32. What is the output?

```java
class Student {

    String name;

    Student() {
        name = "Tanisha";
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();

        System.out.println(student1.name);
    }
}
```

**Answer:**

```text
Tanisha
```

**Explanation:** The constructor initializes the instance variable.

### Q33. What is the output?

```java
class Student {

    Student() {
        System.out.println("No-Argument");
    }

    Student(String name) {
        System.out.println("Parameterized");
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();
        Student student2 = new Student("Tanisha");
    }
}
```

**Answer:**

```text
No-Argument
Parameterized
```

### Q34. What is the output?

```java
class Student {

    Student() {
        this("Tanisha");
        System.out.println("Default Constructor");
    }

    Student(String name) {
        System.out.println(name);
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();
    }
}
```

**Answer:**

```text
Tanisha
Default Constructor
```

**Explanation:** The constructor invoked through `this()` executes first.

### Q35. What is the output?

```java
class Parent {

    Parent() {
        System.out.println("Parent");
    }
}

class Child extends Parent {

    Child() {
        System.out.println("Child");
    }
}

public class Main {

    public static void main(String[] args) {

        Child child1 = new Child();
    }
}
```

**Answer:**

```text
Parent
Child
```

**Explanation:** The parent constructor executes before the child constructor.

### Q36. What is the output?

```java
class Student {

    int age;

    Student(int age) {
        age = age;
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student(18);

        System.out.println(student1.age);
    }
}
```

**Answer:**

```text
0
```

**Explanation:** The parameter is assigned to itself. The instance variable remains at its default value.

Correct assignment:

```java
this.age = age;
```

### Q37. What is the output?

```java
class Student {

    static int count = 0;

    Student() {
        count++;
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();
        Student student2 = new Student();
        Student student3 = new Student();

        System.out.println(Student.count);
    }
}
```

**Answer:**

```text
3
```

**Explanation:** The static variable is shared by all objects.

### Q38. What happens here?

```java
class Student {

    Student(String name) {
        System.out.println(name);
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();
    }
}
```

**Answer:** Compilation error.

**Explanation:** Only a parameterized constructor exists. There is no accessible no-argument constructor.

### Q39. What is the output?

```java
class Student {

    Student() {
        System.out.println("A");
    }

    Student(int age) {
        this();
        System.out.println("B");
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student(18);
    }
}
```

**Answer:**

```text
A
B
```

### Q40. What happens here?

```java
class Student {

    Student() {
        System.out.println("A");
        this(18);
    }

    Student(int age) {
        System.out.println("B");
    }
}
```

**Answer:** Compilation error.

**Explanation:** `this()` must be the first statement in a constructor.

---

## 4. Advanced Interview Questions

### Q41. What is the execution order when a child class object is created?

The general order is:

1. Parent class initialization.
2. Parent constructor execution.
3. Child class initialization.
4. Child constructor execution.

Static initialization of classes also occurs before their instances are initialized, when required.

### Q42. Are constructors polymorphic?

No. Constructors are not inherited or overridden, so constructor calls do not use runtime method overriding.

### Q43. Can we overload the main method with constructors?

Constructors and the `main()` method are separate concepts. Constructors can be overloaded independently of the main method.

### Q44. What is a copy constructor?

A user-defined constructor that accepts another object of the same class and copies its state.

Java does not provide a built-in copy constructor.

### Q45. What is the difference between shallow copy and deep copy?

- **Shallow copy:** Copies field values, so nested object references may still point to the same objects.
- **Deep copy:** Also copies the relevant nested mutable objects, creating independent object state.

### Q46. Why are constructors used in Singleton design patterns?

A private constructor prevents external code from directly creating instances. A controlled method provides access to the intended instance.

### Q47. Can a constructor be recursive?

A constructor can delegate to another constructor, but a cycle of constructor invocations using `this()` is illegal.

### Q48. What happens if the parent class has only a parameterized constructor?

The child constructor must explicitly invoke an accessible parent constructor using `super(arguments)`. Otherwise, the compiler attempts an implicit no-argument `super()` and compilation fails.

### Q49. Can an interface have a constructor?

No. Interfaces cannot be instantiated directly and cannot declare constructors.

### Q50. Can an abstract class have a constructor?

Yes. An abstract class can have constructors, which execute when a concrete subclass object is created.

### Q51. Can an enum have a constructor?

Yes. Enum constructors are allowed, but they cannot be called directly using `new`.

### Q52. What is the difference between object initialization and constructor execution?

Object initialization includes memory allocation, default field initialization, instance initializer execution, and constructor execution. The constructor is only one part of the complete initialization process.

### Q53. What happens if a constructor throws an exception?

Construction does not complete successfully, and the `new` expression does not return a usable reference to the partially constructed object.

### Q54. Can a constructor be overloaded with different parameter types?

Yes. For example:

```java
Student(int age) { }

Student(String name) { }

Student(String name, int age) { }
```

### Q55. Can a constructor be called directly like a method?

No. Constructors are invoked through object creation or constructor chaining, not by calling them as ordinary methods.

---

## 5. MAANG-Level Conceptual Questions

### Q56. Explain the complete object initialization process in Java.

A simplified instance initialization sequence is:

1. Memory for the object is allocated.
2. All instance fields receive default values.
3. The constructor chain begins with the superclass.
4. Each class's instance field initializers and instance initializer blocks execute in textual order before that class's constructor body.
5. Constructor bodies execute from parent to child.
6. The completed object reference is returned.

### Q57. Why must `this()` or `super()` be the first statement in a constructor?

Java requires constructor delegation to happen before the current constructor body executes, ensuring the constructor chain is established in a defined order.

**Modern Java note:** Since Java 25, flexible constructor bodies allow certain statements before an explicit constructor invocation, subject to strict restrictions. For traditional Java interview questions and the Java versions commonly used in many projects, follow the first-statement rule.

### Q58. What is the difference between constructor overloading and method overloading?

| Constructor Overloading | Method Overloading |
|---|---|
| Multiple constructors in one class. | Multiple methods in one class. |
| Used to initialize objects. | Used to provide different operations. |
| Constructor name matches class name. | Method names match each other. |
| No return type. | Has a return type. |

### Q59. Why can't constructors be overridden?

Constructors are not inherited by subclasses. Overriding requires an inherited method that can be replaced by a subclass implementation.

### Q60. How would you design a class to ensure every object starts in a valid state?

- Use appropriate constructors.
- Validate constructor arguments.
- Avoid exposing mutable fields unnecessarily.
- Use private fields and controlled methods.
- Prevent invalid object states.

### Q61. What is constructor injection?

Constructor injection is a dependency injection technique in which required dependencies are passed through a class constructor.

**Example:**

```java
class Engine {

    void start() {
        System.out.println("Engine Started");
    }
}

class Car {

    private final Engine engine;

    Car(Engine engine) {
        this.engine = engine;
    }

    void startCar() {
        engine.start();
    }
}
```

It makes dependencies explicit and helps with testing and maintainability.

### Q62. Why is constructor injection preferred for mandatory dependencies?

It ensures required dependencies are supplied when the object is created and supports immutable fields through `final`.

---

## 6. Important Coding-Based Interview Challenges

1. Create a class with default and parameterized constructors.
2. Demonstrate constructor overloading with three constructors.
3. Implement constructor chaining using `this()`.
4. Demonstrate parent and child constructor execution.
5. Implement a user-defined copy constructor.
6. Create a class with a private constructor.
7. Implement a Singleton class.
8. Demonstrate constructor injection.
9. Predict constructor execution order with inheritance.
10. Identify compilation errors in constructor chaining.

---

## 7. Quick Revision Checklist

- [ ] Constructor definition and purpose
- [ ] Constructor rules
- [ ] Default constructor
- [ ] No-argument constructor
- [ ] Parameterized constructor
- [ ] Constructor overloading
- [ ] `this` keyword
- [ ] `this()` keyword
- [ ] `super()` keyword
- [ ] Constructor chaining
- [ ] Copy constructor
- [ ] Private constructor
- [ ] Constructor execution order
- [ ] Constructors and inheritance
- [ ] Shallow copy vs deep copy
- [ ] Constructor injection
- [ ] Tricky output questions
- [ ] Advanced interview concepts