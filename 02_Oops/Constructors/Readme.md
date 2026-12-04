# Constructors in Java

## 1. Introduction

A constructor in Java is a special member of a class that is used to initialize objects.

- A constructor is automatically called when an object is created.
- Its name must be exactly the same as the class name.
- A constructor does not have a return type, not even `void`.
- Constructors are mainly used to initialize instance variables.

## 2. Topics Covered

1. Introduction to Constructors
2. Rules of Constructors
3. Default Constructor
4. No-Argument Constructor
5. Parameterized Constructor
6. Constructor Overloading
7. Constructor Chaining
8. `this()` Keyword in Constructors
9. `this` Keyword for Variable Differentiation
10. Copy Constructor (User-Defined)
11. Private Constructor
12. Constructor vs Method
13. Constructor Execution Order
14. Constructor and Inheritance
15. Constructor with `super()` Keyword
16. Default Values and Constructor Initialization
17. Common Constructor Mistakes
18. Real-World Applications of Constructors

## 3. Folder Structure

```text
02_Constructors/
│
├── README.md
├── theory.md
├── interview_questions.md
│
└── questions/
    ├── Question1.java
    ├── Question2.java
    ├── Question3.java
    └── ...
```

## 4. Practical Questions

### Basic Level

1. Create a class with a default constructor and display a message.
2. Create a class with a no-argument constructor to initialize variables.
3. Create a parameterized constructor to initialize student details.
4. Initialize employee details using a parameterized constructor.
5. Demonstrate constructor execution when an object is created.

### Intermediate Level

6. Demonstrate constructor overloading.
7. Create multiple constructors with different parameter lists.
8. Use the `this` keyword to differentiate instance variables and parameters.
9. Demonstrate constructor chaining using `this()`.
10. Create a user-defined copy constructor.
11. Demonstrate the execution order of constructors.
12. Create a BankAccount class and initialize account details using a constructor.

### Advanced Level

13. Demonstrate private constructors.
14. Demonstrate constructor execution in inheritance.
15. Use `super()` to call a parent class constructor.
16. Demonstrate constructor chaining in inheritance.
17. Create a Singleton class using a private constructor.
18. Demonstrate what happens when a constructor is not explicitly defined.

## 5. Learning Objectives

After completing this topic, you should be able to:

- Understand why constructors are needed.
- Differentiate default, no-argument, and parameterized constructors.
- Create and use overloaded constructors.
- Understand constructor chaining.
- Use `this()` and `super()` correctly.
- Understand constructor execution in inheritance.
- Initialize objects using constructors.
- Explain constructor-related concepts in technical interviews.

## 6. Important Rules to Remember

- Constructor names must match class names.
- Constructors cannot have a return type.
- Constructors are called automatically during object creation.
- Constructors can be overloaded.
- Constructors cannot be overridden.
- A constructor cannot be `static`, `final`, or `abstract`.
- If no constructor is declared, Java provides a compiler-generated default constructor.
- If a constructor is explicitly declared, Java does not automatically provide a default constructor.
- `this()` must be the first statement in a constructor.
- `super()` must be the first statement in a constructor when explicitly used.

## 7. Interview Preparation

Focus on these important interview areas:

- Default constructor vs no-argument constructor.
- Constructor overloading.
- Constructor chaining.
- Difference between constructors and methods.
- Can constructors be private?
- Can constructors be inherited?
- Can constructors be overridden?
- What happens if a constructor is not defined?
- How does `super()` work?
- What is the execution order of constructors?

## 8. Completion Checklist

- [ ] README.md
- [ ] theory.md
- [ ] interview_questions.md
- [ ] Basic practical questions
- [ ] Intermediate practical questions
- [ ] Advanced practical questions
- [ ] Interview revision