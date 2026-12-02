# Methods in Java – Interview Questions

## Section 1: Basic Questions (1–15)

### 1. What is a method in Java?
A method is a block of code that performs a specific task and executes when called.

### 2. Why do we use methods?
- Code reusability
- Better organization
- Improved readability
- Easier debugging
- Reduced code duplication

### 3. What is method declaration?
It specifies the method's name, return type, and parameter list.

### 4. What is method definition?
It provides the actual implementation or body of a method.

### 5. What is method calling?
Invoking a method to execute its code.

### 6. What is the basic syntax of a method?
```java
accessModifier static returnType methodName(parameters) {
    // Method body
}
```

### 7. What is a parameter?
A variable declared in a method's parameter list.

### 8. What is an argument?
An actual value passed to a method during invocation.

### 9. What is the difference between parameters and arguments?
Parameters are variables in the method declaration, while arguments are actual values supplied during the method call.

### 10. What is a return type?
It specifies the type of value a method returns to its caller.

### 11. What is void in Java?
`void` indicates that a method does not return a value.

### 12. Can a void method use return?
Yes. It can use `return;` without a value to exit the method.

### 13. Can a method return multiple values?
A method can directly return only one value. Multiple values can be grouped inside an array, object, or collection.

### 14. Can a method be called multiple times?
Yes. A method can be called multiple times from different parts of a program.

### 15. Does a method execute automatically when declared?
No. It executes when invoked, except for special execution mechanisms such as constructors or class initialization.

---

## Section 2: Intermediate Questions (16–30)

### 16. What is a static method?
A method declared using `static` that belongs to the class rather than an individual object.

### 17. What is an instance method?
A non-static method that operates in the context of an object.

### 18. Can a static method access instance variables directly?
No. It needs an object reference to access instance variables.

### 19. Can an instance method access static variables?
Yes. Instance methods can access both static and instance members.

### 20. Can we call a static method without creating an object?
Yes. We can call it using the class name.

### 21. What is method overloading?
Defining multiple methods with the same name but different parameter lists.

### 22. What are the ways to overload a method?
- Different number of parameters.
- Different parameter types.
- Different order of parameter types.

### 23. Can we overload methods by changing only the return type?
No. Return type alone cannot distinguish overloaded methods.

### 24. What is compile-time polymorphism?
It is the selection of an overloaded method by the compiler based on the arguments and applicable method signatures.

### 25. Can static methods be overloaded?
Yes. Static methods can be overloaded.

### 26. Can a method be overloaded with different access modifiers?
Yes. Overloaded methods can have different access modifiers.

### 27. What is varargs in Java?
Varargs allow a method to accept a variable number of arguments using `...`.

### 28. What are the rules of varargs?
- Only one varargs parameter is allowed.
- It must be the last parameter.
- It is treated as an array inside the method.

### 29. Can we pass an array to a varargs method?
Yes. An array of the compatible type can be passed directly.

### 30. Can a varargs method accept zero arguments?
Yes. A varargs parameter can receive zero or more arguments.

---

## Section 3: Tricky Output-Based Questions (31–45)

### 31. What is the output?

```java
class Main {
    static void show() {
        System.out.println("Hello");
    }

    public static void main(String[] args) {
        show();
        show();
    }
}
```

**Answer:**
```text
Hello
Hello
```

### 32. What is the output?

```java
class Main {
    static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println(add(5, 10));
    }
}
```

**Answer:**
```text
15
```

### 33. What is the output?

```java
class Main {
    static void change(int x) {
        x = 100;
    }

    public static void main(String[] args) {
        int a = 10;
        change(a);
        System.out.println(a);
    }
}
```

**Answer:**
```text
10
```

**Reason:** Java passes a copy of the primitive value.

### 34. What is the output?

```java
class Main {
    static int calculate(int a) {
        return a * a;
    }

    public static void main(String[] args) {
        System.out.println(calculate(4));
    }
}
```

**Answer:**
```text
16
```

### 35. What is the output?

```java
class Main {
    static void display(int... nums) {
        System.out.println(nums.length);
    }

    public static void main(String[] args) {
        display(10, 20, 30);
        display(5, 6);
        display();
    }
}
```

**Answer:**
```text
3
2
0
```

### 36. What is the output?

```java
class Main {
    static void show(int a) {
        System.out.println("Integer");
    }

    static void show(double a) {
        System.out.println("Double");
    }

    public static void main(String[] args) {
        show(10);
    }
}
```

**Answer:**
```text
Integer
```

### 37. What is the output?

```java
class Main {
    static void show(long a) {
        System.out.println("Long");
    }

    static void show(double a) {
        System.out.println("Double");
    }

    public static void main(String[] args) {
        show(10);
    }
}
```

**Answer:**
```text
Long
```

**Reason:** Widening from int to long is preferred over widening from int to double.

### 38. What is the output?

```java
class Main {
    static void display(int a, int b) {
        System.out.println("Two parameters");
    }

    static void display(int... a) {
        System.out.println("Varargs");
    }

    public static void main(String[] args) {
        display(10, 20);
    }
}
```

**Answer:**
```text
Two parameters
```

**Reason:** The fixed-arity method is preferred over the varargs method when both are applicable.

### 39. What is the output?

```java
class Main {
    static void show(int a, double b) {
        System.out.println("First");
    }

    static void show(double a, int b) {
        System.out.println("Second");
    }

    public static void main(String[] args) {
        show(10, 10);
    }
}
```

**Answer:**
Compilation error due to ambiguous method invocation.

### 40. What is the output?

```java
class Main {
    static int count(int n) {
        if (n == 0) {
            return 0;
        }

        return n + count(n - 1);
    }

    public static void main(String[] args) {
        System.out.println(count(4));
    }
}
```

**Answer:**
```text
10
```

**Reason:** 4 + 3 + 2 + 1 = 10.

### 41. What is the output?

```java
class Main {
    static void test() {
        System.out.println("A");
        return;
        // System.out.println("B"); // Unreachable statement
    }

    public static void main(String[] args) {
        test();
    }
}
```

**Answer:**
```text
A
```

### 42. What is the output?

```java
class Main {
    static int show() {
        return 10;
    }

    public static void main(String[] args) {
        int result = show();
        System.out.println(result + 5);
    }
}
```

**Answer:**
```text
15
```

### 43. What is the output?

```java
class Main {
    static void display() {
        System.out.println("Static");
    }

    public static void main(String[] args) {
        Main obj = null;
        obj.display();
    }
}
```

**Answer:**
```text
Static
```

**Reason:** Static method invocation is resolved using the class, not an instance. Although this compiles, calling static methods through class names is preferred.

### 44. What is the output?

```java
class Main {
    static void show(int a) {
        System.out.println("int");
    }

    static void show(Integer a) {
        System.out.println("Integer");
    }

    public static void main(String[] args) {
        show(10);
    }
}
```

**Answer:**
```text
int
```

**Reason:** The exact primitive match is preferred over boxing.

### 45. What is the output?

```java
class Main {
    static void show(Object obj) {
        System.out.println("Object");
    }

    static void show(String str) {
        System.out.println("String");
    }

    public static void main(String[] args) {
        show(null);
    }
}
```

**Answer:**
```text
String
```

**Reason:** String is more specific than Object.

---

## Section 4: Advanced Java Questions (46–60)

### 46. Is Java pass-by-value or pass-by-reference?
Java is always pass-by-value. A copy of the argument's value is passed to the method.

### 47. What happens when an object is passed to a method?
A copy of the object's reference value is passed. The method can modify the object's state, but reassigning the copied reference does not change the caller's reference.

### 48. Can we change an object's state inside a method?
Yes. If the method receives a reference to a mutable object, it can modify that object's fields.

### 49. Can we reassign an object reference inside a method and affect the caller's reference?
No. Only the local copy of the reference is reassigned.

### 50. What is recursion?
Recursion is a programming technique in which a method calls itself to solve a smaller version of a problem.

### 51. What is a base case in recursion?
A condition that stops recursive calls.

### 52. What happens if recursion has no valid base case?
It may continue until the call stack is exhausted, causing StackOverflowError.

### 53. What is the call stack?
The call stack is a runtime memory structure that manages method invocations and their local execution state.

### 54. What is the difference between recursion and iteration?

| Recursion | Iteration |
|---|---|
| Method calls itself | Uses loops |
| Uses call stack for calls | Usually uses constant stack space |
| Can be elegant for recursive problems | Often more memory-efficient |
| May cause StackOverflowError | Avoids recursive stack growth |

### 55. Can a constructor be overloaded?
Yes. A class can have multiple constructors with different parameter lists.

### 56. Are constructors methods?
No. Constructors are special class members used to initialize objects. They do not have a return type.

### 57. Can the main method be overloaded?
Yes. However, the JVM starts program execution using the standard entry point:

```java
public static void main(String[] args)
```

Other overloaded main methods must be called explicitly.

### 58. Can a method call itself indirectly?
Yes. Method A can call Method B, which can call Method A. This is called indirect recursion.

### 59. What is method signature in Java?
A method signature consists of its method name and parameter types. Return type and access modifiers are not part of the signature.

### 60. Can two methods have the same signature but different return types?
No. They cannot coexist as separate overloaded methods in the same class because their signatures are identical.

---

## Important Concepts to Revise

- Method declaration vs definition
- Parameters vs arguments
- Static vs instance methods
- Method overloading
- Varargs rules
- Overload resolution and type promotion
- Primitive vs reference argument passing
- Java pass-by-value
- Recursion and base cases
- Method signatures
- Constructor vs method
- StackOverflowError

## Progress

- [x] Basic Questions (1–15)
- [x] Intermediate Questions (16–30)
- [x] Tricky Output-Based Questions (31–45)
- [x] Advanced Questions (46–60)