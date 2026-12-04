# Constructors in Java – Complete Theory

## 1. Introduction to Constructors

A constructor in Java is a special member of a class used to initialize objects.

Whenever we create an object using the `new` keyword, its constructor is called automatically.

### Why Do We Need Constructors?

Without constructors, we would need to initialize object variables separately after creating an object.

Constructors allow us to initialize an object at the time of its creation.

**Example:**

```java
class Student {

    String name;
    int age;

    // Constructor
    Student() {
        name = "Tanisha";
        age = 18;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();

        student1.display();
    }
}
```

**Output:**

```text
Tanisha
18
```

Here:
- `Student()` is the constructor.
- `new Student()` creates an object.
- The constructor initializes the object's variables.
- The constructor is called automatically.

---

## 2. Rules of Constructors

Constructors follow specific rules in Java.

1. A constructor must have the same name as its class.
2. A constructor does not have a return type.
3. A constructor is called automatically when an object is created.
4. Constructors can be overloaded.
5. Constructors cannot be overridden.
6. Constructors cannot be `static`.
7. Constructors cannot be `final`.
8. Constructors cannot be `abstract`.
9. Constructors can have access modifiers such as `public`, `protected`, `private`, or package-private access.
10. A constructor can call another constructor using `this()`.
11. A constructor can call a parent class constructor using `super()`.
12. If no constructor is declared, the compiler provides a default constructor.

**Important:**

```java
class Student {

    // Valid constructor
    Student() {
        System.out.println("Constructor Called");
    }

    // Invalid constructor because it has a return type.
    // void Student() {
    // }
}
```

`void Student()` is treated as a normal method, not a constructor.

---

## 3. Default Constructor

A default constructor is a constructor automatically provided by the Java compiler when a class does not declare any constructor.

It initializes instance variables with their default values.

**Example:**

```java
class Student {

    String name;
    int age;

    void display() {
        System.out.println(name);
        System.out.println(age);
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();

        student1.display();
    }
}
```

**Output:**

```text
null
0
```

Here:
- We did not write any constructor.
- The compiler provides a default constructor.
- The instance variables receive their default values.

### Default Values of Instance Variables

| Data Type | Default Value |
|---|---|
| byte | 0 |
| short | 0 |
| int | 0 |
| long | 0L |
| float | 0.0f |
| double | 0.0d |
| char | `'\u0000'` |
| boolean | false |
| Reference types | null |

**Important Interview Point:**

The compiler-generated default constructor is provided only when no constructor is explicitly declared.

---

## 4. No-Argument Constructor

A no-argument constructor is a constructor explicitly written by the programmer that does not accept any parameters.

**Example:**

```java
class Student {

    String name;
    int age;

    // No-argument constructor
    Student() {
        name = "Tanisha";
        age = 18;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();

        student1.display();
    }
}
```

**Output:**

```text
Tanisha
18
```

### Default Constructor vs No-Argument Constructor

| Default Constructor | No-Argument Constructor |
|---|---|
| Provided by the compiler. | Written by the programmer. |
| Exists when no constructor is declared. | Can be declared explicitly. |
| Initializes fields to default values. | Can initialize fields with custom values. |
| Disappears as an automatic compiler provision when another constructor is declared. | Remains available if explicitly declared. |

**Important:** In everyday conversations, developers sometimes use these terms interchangeably. Technically, a compiler-generated default constructor and a programmer-written no-argument constructor are different.

---

## 5. Parameterized Constructor

A parameterized constructor accepts parameters to initialize object variables with specific values.

**Example:**

```java
class Student {

    String name;
    int age;

    // Parameterized constructor
    Student(String studentName, int studentAge) {
        name = studentName;
        age = studentAge;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student("Tanisha", 18);
        Student student2 = new Student("Rahul", 20);

        student1.display();

        student2.display();
    }
}
```

**Output:**

```text
Name: Tanisha
Age: 18
Name: Rahul
Age: 20
```

### Advantages

- Initializes objects during creation.
- Allows different objects to have different values.
- Reduces repetitive initialization code.
- Makes object creation more convenient.

---

## 6. Constructor Overloading

Constructor overloading means defining multiple constructors in the same class with different parameter lists.

Constructors can differ by:
- Number of parameters.
- Type of parameters.
- Order of parameter types.

**Example:**

```java
class Student {

    String name;
    int age;

    Student() {
        name = "Unknown";
        age = 0;
    }

    Student(String studentName) {
        name = studentName;
        age = 18;
    }

    Student(String studentName, int studentAge) {
        name = studentName;
        age = studentAge;
    }

    void display() {
        System.out.println(name + " " + age);
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();

        Student student2 = new Student("Tanisha");

        Student student3 = new Student("Rahul", 20);

        student1.display();
        student2.display();
        student3.display();
    }
}
```

**Output:**

```text
Unknown 0
Tanisha 18
Rahul 20
```

### Important Points

- Constructor overloading is an example of compile-time polymorphism.
- The compiler determines which constructor to call based on the arguments.
- Constructors cannot be overloaded by changing only parameter names.
- Constructors cannot be overloaded by changing only the return type because constructors have no return type.

---

## 7. `this` Keyword in Constructors

The `this` keyword refers to the current object.

It is commonly used when constructor parameters and instance variables have the same names.

**Example:**

```java
class Student {

    String name;
    int age;

    Student(String name, int age) {

        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student("Tanisha", 18);

        student1.display();
    }
}
```

**Output:**

```text
Tanisha
18
```

### Understanding `this`

```java
this.name = name;
```

- `this.name` refers to the instance variable.
- `name` refers to the constructor parameter.

Without `this`, Java may treat both references as the parameter, leaving the instance variable unchanged.

---

## 8. Constructor Chaining

Constructor chaining means calling one constructor from another constructor.

It helps reuse initialization logic and avoid code duplication.

Java supports constructor chaining using:
- `this()`
- `super()`

### 8.1 Using `this()`

The `this()` statement calls another constructor in the same class.

**Example:**

```java
class Student {

    String name;
    int age;

    Student() {
        this("Tanisha", 18);
    }

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();

        student1.display();
    }
}
```

**Output:**

```text
Tanisha
18
```

### Rules of `this()`

1. It calls another constructor in the same class.
2. It must be the first statement in the constructor.
3. It cannot be used to call itself directly.
4. It helps reuse constructor initialization logic.

---

## 9. `super()` Keyword in Constructors

The `super()` keyword is used to call the constructor of the immediate parent class.

It is useful when a child class needs to initialize the parent class portion of an object.

**Example:**

```java
class Animal {

    Animal() {
        System.out.println("Animal Constructor");
    }
}

class Dog extends Animal {

    Dog() {
        super();
        System.out.println("Dog Constructor");
    }
}

public class Main {

    public static void main(String[] args) {

        Dog dog1 = new Dog();
    }
}
```

**Output:**

```text
Animal Constructor
Dog Constructor
```

### Important Rules

- `super()` calls the immediate parent class constructor.
- It must be the first statement in a constructor when explicitly written.
- If no constructor invocation is written, Java implicitly inserts `super()` when applicable.
- If the parent class has no accessible no-argument constructor, the child constructor must explicitly invoke an accessible parent constructor using `super(arguments)`.

---

## 10. Copy Constructor (User-Defined)

Java does not provide a built-in copy constructor like C++.

However, programmers can create a constructor that accepts another object of the same class and copies its values.

**Example:**

```java
class Student {

    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // User-defined copy constructor
    Student(Student student) {
        this.name = student.name;
        this.age = student.age;
    }

    void display() {
        System.out.println(name + " " + age);
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student("Tanisha", 18);

        Student student2 = new Student(student1);

        student1.display();
        student2.display();
    }
}
```

**Output:**

```text
Tanisha 18
Tanisha 18
```

### Important Point

This example copies primitive and immutable reference values directly. If the class contains mutable objects, a copy constructor may need to perform a deep copy to avoid sharing nested mutable objects.

---

## 11. Private Constructor

A private constructor prevents objects from being created directly from outside the class.

It is commonly used in:
- Singleton design pattern.
- Utility classes.
- Factory methods.

**Example:**

```java
class Database {

    private Database() {
        System.out.println("Database Object Created");
    }

    static Database createObject() {
        return new Database();
    }
}

public class Main {

    public static void main(String[] args) {

        Database database1 = Database.createObject();
    }
}
```

**Output:**

```text
Database Object Created
```

### Important Point

A private constructor does not prevent object creation completely. Methods inside the class can still invoke it.

---

## 12. Constructor vs Method

| Constructor | Method |
|---|---|
| Initializes an object. | Performs an operation. |
| Name must match the class name. | Can have any valid name. |
| Has no return type. | Must declare a return type, including `void`. |
| Called during object creation or through constructor chaining. | Called explicitly or through other method calls. |
| Cannot be overridden. | Can be overridden when applicable. |
| Can be overloaded. | Can be overloaded. |
| Is not inherited. | Can be inherited depending on access and method type. |

---

## 13. Constructor Execution Order

When an object of a child class is created, Java initializes the parent class before completing child class initialization.

The general order is:

1. Parent class initialization.
2. Parent constructor execution.
3. Child class initialization.
4. Child constructor execution.

**Example:**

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

        Child child1 = new Child();
    }
}
```

**Output:**

```text
Parent Constructor
Child Constructor
```

---

## 14. Constructors and Inheritance

Constructors are not inherited by child classes.

However, a child class constructor can invoke a parent class constructor using `super()`.

**Example:**

```java
class Animal {

    Animal(String name) {
        System.out.println("Animal: " + name);
    }
}

class Dog extends Animal {

    Dog() {
        super("Dog");
        System.out.println("Dog Constructor");
    }
}

public class Main {

    public static void main(String[] args) {

        Dog dog1 = new Dog();
    }
}
```

**Output:**

```text
Animal: Dog
Dog Constructor
```

### Important Points

- Constructors are not inherited.
- Parent constructors execute during child object creation.
- `super()` is used to invoke a parent constructor.
- A child constructor cannot directly access a parent's private constructor.

---

## 15. Constructor and `super()` vs `this()`

| `this()` | `super()` |
|---|---|
| Calls another constructor in the same class. | Calls a constructor in the parent class. |
| Used for constructor chaining within one class. | Used for constructor chaining across inheritance. |
| Must be the first statement when used. | Must be the first statement when used. |
| Cannot be used together with `super()` in the same constructor body. | Cannot be used together with `this()` in the same constructor body. |

---

## 16. Default Values and Constructor Initialization

Java assigns default values to instance variables before the constructor body executes.

**Example:**

```java
class Student {

    String name;
    int age;

    Student() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);

        name = "Tanisha";
        age = 18;
    }

    void display() {
        System.out.println("Updated Name: " + name);
        System.out.println("Updated Age: " + age);
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();

        student1.display();
    }
}
```

**Output:**

```text
Name: null
Age: 0
Updated Name: Tanisha
Updated Age: 18
```

**Important:** Local variables do not receive automatic default values. They must be initialized before use.

---

## 17. Common Constructor Mistakes

### Mistake 1: Giving a Constructor a Return Type

```java
class Student {

    void Student() {
        System.out.println("Hello");
    }
}
```

This is a method, not a constructor.

### Mistake 2: Using the Wrong Constructor Name

```java
class Student {

    Students() {
        System.out.println("Hello");
    }
}
```

This produces a compilation error because the constructor name does not match the class name.

### Mistake 3: Using `this()` After Another Statement

```java
class Student {

    Student() {
        System.out.println("Hello");
        // this("Tanisha"); // Compilation error
    }

    Student(String name) {
        System.out.println(name);
    }
}
```

`this()` must be the first statement in a constructor.

### Mistake 4: Assuming Java Always Provides a Default Constructor

If a programmer declares a parameterized constructor, Java does not automatically provide a no-argument constructor.

---

## 18. Real-World Applications of Constructors

Constructors are used in real applications to initialize objects with valid starting values.

Examples:

1. **Banking Systems:** Initialize account holder, account number, and initial balance.
2. **E-commerce:** Initialize product name, price, and product ID.
3. **Student Management:** Initialize student name, roll number, and course.
4. **Employee Management:** Initialize employee ID, department, and salary.
5. **Database Applications:** Initialize configuration and connection-related objects.

---

## 19. Important Interview Concepts – Quick Revision

- A constructor initializes an object.
- A constructor has the same name as its class.
- A constructor has no return type.
- A compiler-generated default constructor is provided only when no constructor is declared.
- A programmer can explicitly write a no-argument constructor.
- Parameterized constructors accept arguments.
- Constructor overloading means multiple constructors with different parameter lists.
- `this` refers to the current object.
- `this()` invokes another constructor in the same class.
- `super()` invokes a parent class constructor.
- Constructors cannot be overridden.
- Constructors are not inherited.
- Constructors can be private.
- Java does not provide a built-in copy constructor.
- Constructors execute as part of object initialization.

---

## 20. Completion Checklist

- [ ] Introduction to Constructors
- [ ] Rules of Constructors
- [ ] Default Constructor
- [ ] No-Argument Constructor
- [ ] Parameterized Constructor
- [ ] Constructor Overloading
- [ ] `this` Keyword
- [ ] Constructor Chaining
- [ ] `this()` Keyword
- [ ] `super()` Keyword
- [ ] Copy Constructor
- [ ] Private Constructor
- [ ] Constructor vs Method
- [ ] Constructor Execution Order
- [ ] Constructors and Inheritance
- [ ] Common Constructor Mistakes
- [ ] Real-World Applications