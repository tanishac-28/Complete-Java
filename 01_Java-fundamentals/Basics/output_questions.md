Java Variables – Output-Based Questions

Q1. Local Variable

class Main {
    public static void main(String[] args) {
        int age = 18;
        System.out.println(age);
    }
}

Output:
18

Explanation: Local variable "age" is initialized with 18.

Q2. Instance Variable Default Value

class Student {
    int age;

    public static void main(String[] args) {
        Student s = new Student();
        System.out.println(s.age);
    }
}

Output:
0

Explanation: The default value of an instance variable of type "int" is 0.

Q3. Static Variable

class Student {
    static String college = "Acropolis";

    public static void main(String[] args) {
        System.out.println(Student.college);
    }
}

Output:
Acropolis

Explanation: Static variables can be accessed using the class name.

Q4. Shared Static Variable

class Student {
    static int count = 0;

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.count++;
        s2.count++;

        System.out.println(Student.count);
    }
}

Output:
2

Explanation: Both objects access the same static variable.

Q5. Instance Variables Are Separate

class Student {
    int age = 18;

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.age = 20;

        System.out.println(s1.age);
        System.out.println(s2.age);
    }
}

Output:
20
18

Explanation: Each object has its own copy of the instance variable.