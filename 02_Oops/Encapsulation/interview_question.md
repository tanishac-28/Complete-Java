# Encapsulation in Java – Interview Questions

## 1. Basic Level Questions

### Q1. What is encapsulation in Java?

Encapsulation is an OOP principle that combines data and methods into a single unit (class) and controls access to the internal data.

### Q2. What are the four pillars of OOP?

1. Encapsulation
2. Inheritance
3. Polymorphism
4. Abstraction

### Q3. How is encapsulation achieved in Java?

Encapsulation is commonly achieved using:
- Private instance variables
- Public getter methods
- Public setter methods

### Q4. What is data hiding?

Data hiding means restricting direct access to the internal data of a class.

### Q5. Which access modifier is commonly used to achieve data hiding?

The `private` access modifier.

### Q6. What is a getter method?

A getter method retrieves the value of a private variable.

### Q7. What is a setter method?

A setter method modifies the value of a private variable.

### Q8. Why are instance variables declared private?

To prevent uncontrolled direct access and modification from outside the class.

### Q9. What is the purpose of the `this` keyword in setters?

It refers to the current object's instance variable when a parameter has the same name.

### Q10. Does Java provide an encapsulation keyword?

No. Java does not have a dedicated encapsulation keyword.

### Q11. Can we achieve encapsulation without getters and setters?

Yes. A class can expose only the methods needed to perform controlled operations without providing getters or setters.

### Q12. Can a private variable be accessed outside its class directly?

No. It cannot be accessed directly outside its declaring class.

### Q13. What is the difference between a getter and a setter?

A getter retrieves a value, while a setter modifies a value.

### Q14. What is the default access modifier of a class member?

If no access modifier is specified, the member has package-private access.

### Q15. Is encapsulation only about making variables private?

No. It also involves designing a controlled public interface for accessing and modifying an object's state.

---

## 2. Intermediate Level Questions

### Q16. What are the advantages of encapsulation?

- Data hiding
- Controlled access
- Data validation
- Better maintainability
- Improved flexibility
- Data consistency

### Q17. What happens if we make all variables public?

Other classes can directly modify the variables, potentially creating invalid object states.

### Q18. Can a setter method contain validation logic?

Yes. A setter can validate incoming values before assigning them.

### Q19. Can a getter method return a calculated value?

Yes. A getter can calculate and return a value instead of directly returning an instance variable.

### Q20. Can a class have getters without setters?

Yes. Such a class can expose read-only properties through its public API.

### Q21. Can a class have setters without getters?

Yes. Such a class can expose write-only properties through its public API.

### Q22. What is a read-only property?

A property that can be retrieved but cannot be modified through its public API.

### Q23. What is a write-only property?

A property that can be modified through its public API but cannot be retrieved through a public getter.

### Q24. What is an immutable class?

An immutable class is a class whose object state cannot be changed after creation.

### Q25. How can you create an immutable class in Java?

- Make the class final when subclassing must be prevented.
- Make fields private and final.
- Initialize fields through the constructor.
- Do not provide setters.
- Use defensive copies for mutable objects.

### Q26. What is the relationship between encapsulation and abstraction?

Encapsulation controls access to internal state, while abstraction hides implementation complexity and exposes essential functionality.

### Q27. Is encapsulation possible without inheritance?

Yes. Encapsulation does not require inheritance.

### Q28. Can constructors initialize private variables?

Yes. Constructors can access and initialize private variables declared in their own class.

### Q29. Can a private method be part of encapsulation?

Yes. Private methods can hide internal implementation details.

### Q30. Why should we avoid unnecessary setter methods?

Unnecessary setters allow external code to modify state without a valid business requirement, making objects harder to control.

---

## 3. Tricky Conceptual Questions

### Q31. Does declaring a variable private automatically make a class fully encapsulated?

No. Private variables restrict direct access, but the public API must also be designed carefully to protect the object's state.

### Q32. Can a getter method modify an object's state?

Yes. Java does not prevent a getter from modifying state, although getters should generally avoid side effects.

### Q33. Can a setter method return a value instead of void?

Yes. Java allows setters to return any type, although conventional setters generally return void.

### Q34. Can we overload getter and setter methods?

Yes. Methods can be overloaded if their parameter lists differ.

### Q35. Can static variables be encapsulated?

Yes. Static variables can be private and accessed through controlled static methods.

### Q36. Can a final variable be modified through a setter?

A final variable cannot be reassigned after initialization. A setter cannot legally assign it again.

### Q37. Can a private variable be accessed by another object of the same class?

Yes. Any code inside the same class can access private members of another object of that class.

Example:

```java
class Student {

    private int age;

    void copyAge(Student student) {
        this.age = student.age;
    }
}
```

### Q38. Does encapsulation guarantee complete security?

No. Encapsulation controls access through the class API. It is not a complete security mechanism against reflection, unsafe code, or other privileged access.

### Q39. Can we make a class encapsulated without using private variables?

It is possible to design controlled access using other access modifiers and carefully designed APIs, but private fields are the standard approach.

### Q40. What is the difference between validation in a constructor and validation in a setter?

Constructor validation ensures valid initial state. Setter validation ensures subsequent modifications preserve valid state.

### Q41. Why should mutable objects not be returned directly from getters?

External code could modify the internal object without using the class's validation logic. Defensive copies can prevent this.

### Q42. What is defensive copying?

Defensive copying means creating a copy of mutable data when accepting or returning it to prevent external modification of internal state.

### Q43. Can an abstract class provide encapsulation?

Yes. An abstract class can contain private fields and controlled public or protected methods.

### Q44. Can an interface achieve encapsulation?

An interface can hide implementation behind a public contract, but it does not encapsulate an object's private instance state in the same way as a class.

### Q45. Is encapsulation a compile-time or runtime concept?

Encapsulation is an object-oriented design principle. Access control is largely enforced by the compiler and also checked by the JVM at runtime.

---

## 4. Code-Based and Output Questions

### Q46. What is the output?

```java
class Student {

    private int age = 18;

    public int getAge() {
        return age;
    }
}

public class Main {

    public static void main(String[] args) {

        Student student = new Student();

        System.out.println(student.getAge());
    }
}
```

**Expected Answer:**

```text
18
```

### Q47. What happens when we try to access a private variable directly?

```java
class Student {

    private int age = 18;
}

public class Main {

    public static void main(String[] args) {

        Student student = new Student();

        System.out.println(student.age);
    }
}
```

**Expected Answer:**

Compilation error because `age` is private.

### Q48. What is the output?

```java
class Student {

    private String name;

    public void setName(String name) {
        name = name;
    }

    public String getName() {
        return name;
    }
}

public class Main {

    public static void main(String[] args) {

        Student student = new Student();

        student.setName("Tanisha");

        System.out.println(student.getName());
    }
}
```

**Expected Answer:**

```text
null
```

**Reason:** The setter assigns the parameter to itself. It should use `this.name = name`.

### Q49. What is the output?

```java
class Student {

    private int age;

    public void setAge(int age) {

        if (age > 0) {
            this.age = age;
        }
    }

    public int getAge() {
        return age;
    }
}

public class Main {

    public static void main(String[] args) {

        Student student = new Student();

        student.setAge(-5);

        System.out.println(student.getAge());
    }
}
```

**Expected Answer:**

```text
0
```

**Reason:** The condition is false, so the instance variable retains its default value.

### Q50. What is the output?

```java
class Student {

    private int age = 20;

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}

public class Main {

    public static void main(String[] args) {

        Student student = new Student();

        student.setAge(25);

        System.out.println(student.getAge());
    }
}
```

**Expected Answer:**

```text
25
```

### Q51. What is the output?

```java
class Student {

    private static int count = 0;

    public Student() {
        count++;
    }

    public static int getCount() {
        return count;
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();
        Student student2 = new Student();
        Student student3 = new Student();

        System.out.println(Student.getCount());
    }
}
```

**Expected Answer:**

```text
3
```

### Q52. What is the output?

```java
class Student {

    private String name = "Tanisha";

    public String getName() {
        return name.toUpperCase();
    }
}

public class Main {

    public static void main(String[] args) {

        Student student = new Student();

        System.out.println(student.getName());
    }
}
```

**Expected Answer:**

```text
TANISHA
```

### Q53. Is this code valid?

```java
class Student {

    private final int age = 18;

    public void setAge(int age) {
        this.age = age;
    }
}
```

**Expected Answer:**

No. Compilation error because a final variable cannot be reassigned after initialization.

### Q54. What is the output?

```java
class Student {

    private int age;

    Student(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}

public class Main {

    public static void main(String[] args) {

        Student student = new Student(21);

        System.out.println(student.getAge());
    }
}
```

**Expected Answer:**

```text
21
```

### Q55. What is the output?

```java
class Student {

    private int age = 18;

    public void updateAge(Student student) {
        student.age = 25;
    }

    public int getAge() {
        return age;
    }
}

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student();
        Student student2 = new Student();

        student1.updateAge(student2);

        System.out.println(student1.getAge());
        System.out.println(student2.getAge());
    }
}
```

**Expected Answer:**

```text
18
25
```

**Reason:** A class can access private fields of another instance of the same class.

---

## 5. Advanced Level Questions

### Q56. How would you design an immutable class containing a mutable ArrayList?

Make the list field private and final, copy the incoming list in the constructor, and return a defensive copy from the getter. Do not expose the internal list.

### Q57. How does encapsulation help in large-scale software development?

It reduces dependencies on internal implementation, protects object invariants, and makes changes easier without affecting callers that use the public API.

### Q58. What is an invariant in object-oriented programming?

An invariant is a condition that must remain true for an object throughout its valid lifetime.

Example: A bank account balance should never become negative if the business rules prohibit overdrafts.

### Q59. How would you implement a secure BankAccount class?

Use private fields and expose controlled operations such as deposit and withdrawal. Validate transaction amounts and maintain balance invariants.

### Q60. Why is exposing internal mutable collections dangerous?

External code can change the collection without going through the owning class's validation or business logic.

### Q61. What is the difference between an unmodifiable collection and a defensive copy?

An unmodifiable collection prevents modification through that collection reference. A defensive copy creates a separate object so changes to the returned object cannot affect the original internal collection.

### Q62. Can reflection access private variables?

Yes. Reflection can sometimes access private members when module and runtime access restrictions permit it. It should not be treated as a normal public access mechanism.

### Q63. How does encapsulation support loose coupling?

It hides internal implementation and exposes a stable public interface, reducing dependence on internal details.

### Q64. What is the difference between an object's state and behavior?

State represents its data, while behavior represents the operations it can perform.

### Q65. How would you refactor a class with public fields into an encapsulated class?

Make fields private, introduce suitable constructors and controlled methods, add validation, and update callers to use the new API.

---

## 6. FAANG / MAANG-Level Conceptual Questions

### Q66. Why might providing getters and setters for every field be considered poor design?

It can expose unnecessary implementation details and allow unrestricted state changes. Methods should represent meaningful operations and business rules.

### Q67. How would you maintain thread safety in an encapsulated mutable class?

Use appropriate synchronization, locks, atomic variables, or immutable state depending on the concurrency requirements. Encapsulation alone does not provide thread safety.

### Q68. How can encapsulation prevent invalid state transitions?

Expose only operations that validate preconditions and enforce business rules before changing internal state.

### Q69. How would you design a thread-safe BankAccount class?

Protect shared mutable state using synchronization or suitable locking, and ensure each transaction preserves account invariants.

### Q70. Why is returning a mutable internal object from a getter a violation of good encapsulation?

Because callers can modify internal state without invoking the class's controlled methods.

### Q71. How does encapsulation help with backward compatibility?

A stable public API allows internal implementation changes without forcing callers to change, provided the API's behavior remains compatible.

### Q72. Is an immutable class always thread-safe?

Not automatically. Properly constructed immutable objects with safely published, immutable or defensively copied state are generally thread-safe. Mutable references and unsafe publication can undermine this.

### Q73. How would you design a class that allows salary increases but prevents arbitrary salary modification?

Expose a method such as `increaseSalary()` with validation and business rules instead of a general-purpose setter.

### Q74. What is the difference between encapsulation and access control?

Encapsulation is an object-oriented design principle. Access control is a language mechanism that controls visibility of classes and members.

### Q75. Can encapsulation be achieved in a class with no getters or setters?

Yes. A class can expose meaningful operations such as `deposit()`, `withdraw()`, or `placeOrder()` while keeping its internal data private.

---

## 7. Interview Revision Checklist

- [ ] Explain encapsulation in your own words.
- [ ] Explain data hiding.
- [ ] Explain private variables.
- [ ] Implement getters and setters.
- [ ] Explain the `this` keyword.
- [ ] Write validation logic.
- [ ] Explain read-only and write-only properties.
- [ ] Design an immutable class.
- [ ] Explain defensive copying.
- [ ] Explain encapsulation vs abstraction.
- [ ] Solve output-based questions.
- [ ] Design a BankAccount class.
- [ ] Explain encapsulation in multithreaded applications.
