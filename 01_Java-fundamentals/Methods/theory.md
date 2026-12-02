# Methods in Java – Theory Notes

## 1. Introduction to Methods

A method is a block of code that performs a specific task. It executes when it is called.

### Advantages of Methods
- Code Reusability
- Better Code Organization
- Improved Readability
- Easy Debugging and Maintenance
- Avoids Code Duplication

---

## 2. Method Declaration and Definition

A method declaration specifies the method's name, return type, and parameters. Its implementation contains the actual code.

### Syntax

```java
accessModifier static returnType methodName(parameters) {
    // Method body
}
```

### Example

```java
public static void greet() {
    System.out.println("Hello, Java!");
}
```

### Components

- `public` – Access modifier.
- `static` – Method belongs to the class.
- `void` – Does not return a value.
- `greet` – Method name.
- `()` – Parameter list.
- `{}` – Method body.

**Important:** Java does not require a separate method prototype like C or C++.

---

## 3. Method Calling

Method calling means executing a method by using its name and passing the required arguments.

### Example

```java
public class Main {

    static void greet() {
        System.out.println("Hello, Java!");
    }

    public static void main(String[] args) {
        greet();
        greet();
    }
}
```

### Output

```text
Hello, Java!
Hello, Java!
```

### Important Points
- Defining a method does not execute it.
- A method executes when it is called.
- A method can be called multiple times.
- A method can call another method.
- A method can be called from another class if it is accessible.

---

## 4. Parameters and Arguments

**Parameters:** Variables declared inside a method's parentheses.

**Arguments:** Actual values passed when calling a method.

### Example

```java
static void add(int a, int b) {
    System.out.println(a + b);
}

public static void main(String[] args) {
    add(10, 20);
}
```

### Output

```text
30
```

Here:
- `int a, int b` – Parameters.
- `10, 20` – Arguments.

### Types of Arguments
- Primitive arguments
- Reference-type arguments

---

## 5. Return Types and void

A return type specifies the type of value a method sends back to its caller.

### void

The `void` keyword indicates that a method does not return a value.

```java
static void display() {
    System.out.println("Hello");
}
```

### int Return Type

```java
static int add(int a, int b) {
    return a + b;
}
```

Calling the method:

```java
int result = add(10, 20);
System.out.println(result);
```

### Output

```text
30
```

### Important Points
- A non-void method must return a compatible value on every possible path that completes normally.
- A void method cannot return a value.
- The `return` statement terminates the current method.
- A method can return primitive or reference types.
- A method can return an array or an object.

---

## 6. Static and Instance Methods

### Static Methods

A static method belongs to the class rather than an individual object.

Characteristics:
- Declared using the `static` keyword.
- Can be called using the class name.
- Does not require an object for invocation.
- Cannot directly access instance members without an object reference.
- Does not have `this` or `super` as an instance context.

Example:

```java
class Main {

    static void display() {
        System.out.println("Static Method");
    }

    public static void main(String[] args) {
        Main.display();
    }
}
```

### Instance Methods

An instance method belongs to an object of a class.

Characteristics:
- Does not use the `static` keyword.
- Requires an object for invocation from a static context.
- Can access both static and instance members.
- Can use `this` to refer to the current object.

Example:

```java
class Main {

    void display() {
        System.out.println("Instance Method");
    }

    public static void main(String[] args) {
        Main obj = new Main();
        obj.display();
    }
}
```

### Difference Between Static and Instance Methods

| Static Method | Instance Method |
|---|---|
| Belongs to class | Belongs to object |
| Uses `static` keyword | No `static` keyword |
| No object required for invocation | Object required from static context |
| Cannot directly access instance members | Can access instance members |
| Cannot use `this` | Can use `this` |

---

## 7. Method Overloading

Method overloading means defining multiple methods with the same name but different parameter lists in the same class.

It is an example of compile-time polymorphism.

### Ways to Overload Methods
1. Different number of parameters.
2. Different types of parameters.
3. Different order of parameter types.

### Example

```java
class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}
```

### Important Rules
- Changing only the return type does not create valid overloading.
- Changing parameter names does not create overloading.
- Changing parameter order can create overloading if the parameter types differ by position.
- Overloaded methods can have different access modifiers and return types, provided their parameter lists differ.
- The compiler selects the applicable overloaded method at compile time.

---

## 8. Varargs (Variable Arguments)

Varargs allow a method to accept a variable number of arguments.

They are represented using three dots (`...`).

### Syntax

```java
static void display(int... numbers) {
    for (int number : numbers) {
        System.out.println(number);
    }
}
```

### Method Calling

```java
display(10, 20);
display(10, 20, 30, 40);
display();
```

### Important Rules
- Only one varargs parameter is allowed in a method.
- Varargs must be the last parameter.
- Internally, varargs are handled as an array.
- A varargs method can accept zero or more arguments.
- A normal array can also be passed to a varargs parameter.

### Example with Normal Parameters

```java
static void display(String name, int... marks) {
    System.out.println(name);
}
```

---

## 9. Pass-by-Value in Java

Java is always pass-by-value.

This means a copy of the argument's value is passed to the method.

### Primitive Types

A copy of the primitive value is passed.

```java
static void change(int number) {
    number = 100;
}

public static void main(String[] args) {
    int value = 10;
    change(value);

    System.out.println(value);
}
```

Output:

```text
10
```

The original variable remains unchanged.

### Reference Types

For objects, a copy of the reference value is passed.

- A method can modify the object's internal state through the copied reference.
- Reassigning the copied reference does not change the caller's reference.
- Java does not pass objects by reference.

**Important:** Java is not pass-by-reference.

---

## 10. Recursion Basics

Recursion occurs when a method calls itself.

A recursive method must have a base case to stop further recursive calls.

### Two Main Components

1. **Base Case:** Stops recursion.
2. **Recursive Case:** Calls the same method with a smaller or simpler problem.

### Example

```java
static void count(int number) {

    if (number == 0) {
        return;
    }

    System.out.println(number);
    count(number - 1);
}
```

Calling:

```java
count(5);
```

Output:

```text
5
4
3
2
1
```

### Important Points
- Every recursive method should have a valid stopping condition.
- Recursive calls use the call stack.
- Each call has its own local variables and parameters.
- Excessive recursion can cause `StackOverflowError`.
- Recursion can sometimes be replaced with iteration.

---

## 11. Important Interview Points

- Java is always pass-by-value.
- Method overloading is compile-time polymorphism.
- Return type alone cannot distinguish overloaded methods.
- Static methods belong to classes.
- Instance methods belong to objects.
- A static method cannot directly access instance variables.
- Varargs are internally represented as arrays.
- Varargs must be the last parameter.
- A recursive method requires a base case.
- The `return` statement exits the current method.
- Constructors are not methods.
- Java does not support standalone functions outside classes.

---

## 12. Summary

| Concept | Key Point |
|---|---|
| Method | Reusable block of code |
| Declaration | Specifies method signature |
| Definition | Provides implementation |
| Calling | Executes a method |
| Parameter | Variable in method declaration |
| Argument | Value passed during method call |
| Return Type | Type of value returned |
| void | No returned value |
| Static Method | Belongs to class |
| Instance Method | Belongs to object |
| Overloading | Same name, different parameter lists |
| Varargs | Variable number of arguments |
| Pass-by-Value | Copy of value is passed |
| Recursion | Method calls itself |