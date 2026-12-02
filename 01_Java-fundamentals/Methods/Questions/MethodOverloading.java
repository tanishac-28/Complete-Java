public class MethodOverloading {

    // Same method name with different number of parameters
    static int add(int a, int b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }

    // Same method name with different parameter types
    static double add(double a, double b) {
        return a + b;
    }

    // Same method name with different parameter order
    static void display(String name, int age) {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    static void display(int age, String name) {
        System.out.println("Age: " + age + ", Name: " + name);
    }

    public static void main(String[] args) {

        System.out.println("Sum: " + add(10, 20));

        System.out.println("Sum: " + add(10, 20, 30));

        System.out.println("Sum: " + add(10.5, 20.5));

        display("Rahul", 20);

        display(21, "Aman");
    }
}

/*
Expected Output:

Sum: 30
Sum: 60
Sum: 31.0
Name: Rahul, Age: 20
Age: 21, Name: Aman
*/