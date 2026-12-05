# Encapsulation in Java – Complete Theory

## 1. Introduction to Encapsulation

Encapsulation is one of the four fundamental principles of Object-Oriented Programming (OOP).

Encapsulation is the process of wrapping data (variables) and methods into a single unit (class) and restricting direct access to the data.

In Java, encapsulation is mainly achieved using:
- Private instance variables
- Public getter methods
- Public setter methods

### Example

```java
class Student {

    private String name;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
```

Here:
- `name` is declared private.
- `setName()` modifies the value.
- `getName()` retrieves the value.
- Direct access to `name` from outside the class is restricted.

## 2. What Is Data Hiding?

Data hiding means restricting direct access to the internal data of a class.

Java provides access modifiers to control visibility.

The `private` access modifier is commonly used to hide instance variables.

### Example

```java
class BankAccount {

    private double balance;

    public double getBalance() {
        return balance;
    }
}
```

The `balance` variable cannot be accessed directly outside the `BankAccount` class.

## 3. Why Is Encapsulation Needed?

Without encapsulation, other classes can directly modify an object's data.

This can cause invalid or unexpected values.

### Without Encapsulation

```java
class Student {

    String name;
    int age;
}

public class Main {

    public static void main(String[] args) {

        Student student = new Student();

        student.age = -10;

        System.out.println(student.age);
    }
}
```

Output:

```text
-10
```

The program accepts an invalid age.

### With Encapsulation

```java
class Student {

    private int age;

    public void setAge(int age) {

        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Invalid age.");
        }
    }

    public int getAge() {
        return age;
    }
}
```

Now the class controls how its data is modified.

## 4. Private Instance Variables

A private variable can only be accessed directly within the class where it is declared.

### Syntax

```java
private dataType variableName;
```

### Example

```java
class Employee {

    private int employeeId;
    private String employeeName;
    private double salary;
}
```

All three variables are hidden from direct access outside the `Employee` class.

## 5. Getter Methods

A getter method is used to retrieve the value of a private variable.

Getter methods generally:
- Are declared public.
- Return a value.
- Do not accept parameters.
- Usually start with `get`.

### Syntax

```java
public dataType getVariableName() {
    return variableName;
}
```

### Example

```java
class Student {

    private String name;

    public String getName() {
        return name;
    }
}
```

## 6. Setter Methods

A setter method is used to modify the value of a private variable.

Setter methods generally:
- Are declared public.
- Accept a parameter.
- Usually return `void`.
- Usually start with `set`.

### Syntax

```java
public void setVariableName(dataType variableName) {
    this.variableName = variableName;
}
```

### Example

```java
class Student {

    private String name;

    public void setName(String name) {
        this.name = name;
    }
}
```

## 7. The `this` Keyword in Getters and Setters

The `this` keyword refers to the current object.

It is useful when instance variables and method parameters have the same name.

### Example

```java
class Student {

    private String name;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
}
```

Explanation:

- `this.name` refers to the instance variable.
- `name` refers to the method parameter.

## 8. Complete Encapsulation Example

```java
class Student {

    private String name;
    private int age;
    private String course;

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {

        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Invalid age.");
        }
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }
}

public class Main {

    public static void main(String[] args) {

        Student student = new Student();

        student.setName("Tanisha");
        student.setAge(18);
        student.setCourse("BCA");

        System.out.println(student.getName());
        System.out.println(student.getAge());
        System.out.println(student.getCourse());
    }
}
```

Output:

```text
Tanisha
18
BCA
```

## 9. Validation Using Setter Methods

Encapsulation allows a class to validate data before accepting it.

### Example

```java
class Employee {

    private double salary;

    public void setSalary(double salary) {

        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Salary cannot be negative.");
        }
    }

    public double getSalary() {
        return salary;
    }
}
```

Benefits:
- Prevents invalid values.
- Maintains data consistency.
- Gives control over object modification.

## 10. Read-Only Properties

A read-only property allows users to retrieve a value but not modify it through public methods.

It can be implemented by:
- Declaring the variable private.
- Providing a getter.
- Not providing a setter.

### Example

```java
class Student {

    private final String collegeName = "Acropolis";

    public String getCollegeName() {
        return collegeName;
    }
}
```

The college name cannot be modified after initialization.

## 11. Write-Only Properties

A write-only property allows users to set a value but does not provide a public getter to retrieve it.

### Example

```java
class User {

    private String password;

    public void setPassword(String password) {
        this.password = password;
    }
}
```

Note: Not providing a getter restricts retrieval through that public API, but does not automatically make the stored value secure.

## 12. Constructor-Based Initialization

Private variables can also be initialized through constructors.

### Example

```java
class Student {

    private String name;
    private int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
```

This approach allows initialization while creating an object.

## 13. Encapsulation with Multiple Objects

Each object maintains its own private instance variables.

### Example

```java
class Student {

    private String name;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
```

```java
public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();
        Student student2 = new Student();

        student1.setName("Tanisha");
        student2.setName("Rahul");

        System.out.println(student1.getName());
        System.out.println(student2.getName());
    }
}
```

Output:

```text
Tanisha
Rahul
```

Each object has its own independent state.

## 14. Immutable Classes

An immutable class is a class whose object state cannot be changed after creation.

Common techniques:
- Declare the class final when inheritance-based mutation must be prevented.
- Make fields private and final.
- Initialize fields through the constructor.
- Do not provide setter methods.
- Make defensive copies of mutable objects when needed.

### Example

```java
final class Student {

    private final String name;
    private final int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
```

Once the object is created, its state cannot be changed through its public API.

## 15. Advantages of Encapsulation

1. Data hiding: Restricts direct access to internal data.
2. Data validation: Allows validation before modifying values.
3. Better security: Limits uncontrolled access to object state.
4. Maintainability: Internal implementation can change without changing the public API.
5. Flexibility: Access logic can be modified inside getter and setter methods.
6. Reusability: Encapsulated classes can be reused in different applications.
7. Data consistency: Helps maintain valid object states.

## 16. Real-World Applications

### Banking System

A bank account should not allow direct modification of its balance.

Instead, operations such as deposit and withdrawal control balance changes.

### Employee Management System

Salary and employee information can be accessed and modified through controlled methods.

### E-commerce Application

Product prices and stock quantities should be modified through methods that enforce business rules.

### User Authentication

Sensitive values should be handled through carefully designed methods rather than exposed directly.

## 17. Encapsulation vs Data Hiding

| Encapsulation | Data Hiding |
|---|---|
| Wraps data and methods together. | Restricts direct access to data. |
| Achieved through class design. | Commonly achieved using private access. |
| Focuses on bundling and controlled access. | Focuses on restricting visibility. |
| A broader OOP concept. | One aspect commonly used within encapsulation. |

## 18. Encapsulation vs Abstraction

| Encapsulation | Abstraction |
|---|---|
| Focuses on data protection and controlled access. | Focuses on hiding implementation complexity. |
| Commonly uses private variables and public methods. | Commonly uses abstract classes and interfaces. |
| Controls how data is accessed or modified. | Shows essential functionality while hiding implementation details. |
| Answers: How is data controlled? | Answers: What functionality is exposed? |

## 19. Best Practices

- Keep instance variables private by default.
- Provide getters and setters only when needed.
- Validate values before modifying object state.
- Avoid unnecessary setter methods.
- Use constructors to establish valid initial state.
- Do not expose mutable internal objects directly.
- Use immutable objects where appropriate.
- Keep business logic inside the class that owns the data.
- Do not assume private fields alone guarantee complete security.

## 20. Important Interview Points

1. Encapsulation is one of the four pillars of OOP.
2. It combines data and methods into a single unit.
3. Private variables help achieve data hiding.
4. Getters retrieve private variable values.
5. Setters modify private variable values.
6. Encapsulation allows validation and controlled modification.
7. Java does not have a special `encapsulation` keyword.
8. Encapsulation and data hiding are related but not identical.
9. A class can be encapsulated without providing both getters and setters.
10. Making variables private is useful, but good encapsulation also requires thoughtful control of the public API.

## 21. Revision Checklist

- [ ] Understand encapsulation.
- [ ] Understand data hiding.
- [ ] Understand private variables.
- [ ] Implement getter methods.
- [ ] Implement setter methods.
- [ ] Understand the `this` keyword.
- [ ] Perform validation using setters.
- [ ] Understand read-only and write-only properties.
- [ ] Initialize private fields through constructors.
- [ ] Understand immutable classes.
- [ ] Compare encapsulation and abstraction.
- [ ] Understand real-world applications.