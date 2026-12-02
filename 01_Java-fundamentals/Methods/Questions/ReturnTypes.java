public class ReturnTypes {

    // void method: does not return a value
    static void greet() {
        System.out.println("Hello, Java!");
    }

    // Returns an integer
    static int add(int a, int b) {
        return a + b;
    }

    // Returns a decimal value
    static double calculateArea(double radius) {
        return 3.14 * radius * radius;
    }

    // Returns a String
    static String getName() {
        return "Java";
    }

    // Returns a boolean
    static boolean isAdult(int age) {
        return age >= 18;
    }

    public static void main(String[] args) {

        greet();

        int sum = add(10, 20);
        System.out.println("Sum: " + sum);

        double area = calculateArea(2.0);
        System.out.println("Area: " + area);

        String language = getName();
        System.out.println("Language: " + language);

        boolean result = isAdult(20);
        System.out.println("Is Adult: " + result);
    }
}

/*
Expected Output:

Hello, Java!
Sum: 30
Area: 12.56
Language: Java
Is Adult: true
*/