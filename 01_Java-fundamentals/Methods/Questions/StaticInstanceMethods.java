public class StaticInstanceMethods {

    // Static method
    static void staticMethod() {
        System.out.println("This is a static method");
    }

    // Instance method
    void instanceMethod() {
        System.out.println("This is an instance method");
    }

    public static void main(String[] args) {

        // Calling a static method directly
        staticMethod();

        // Calling a static method using class name
        StaticInstanceMethods.staticMethod();

        // Creating an object
        StaticInstanceMethods obj = new StaticInstanceMethods();

        // Calling an instance method using object
        obj.instanceMethod();
    }
}

/*
Expected Output:

This is a static method
This is a static method
This is an instance method
*/