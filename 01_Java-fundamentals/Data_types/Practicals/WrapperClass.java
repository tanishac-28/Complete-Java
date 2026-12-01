public class WrapperClass{
    public static void main(String[] args) {

        // Example 1: Integer
        int number = 100;
        Integer integerObject = Integer.valueOf(number);
        System.out.println("Integer: " + integerObject);

        // Example 2: Double
        double price = 99.99;
        Double doubleObject = Double.valueOf(price);
        System.out.println("Double: " + doubleObject);

        // Example 3: Character
        char grade = 'A';
        Character charObject = Character.valueOf(grade);
        System.out.println("Character: " + charObject);

        // Example 4: Boolean
        boolean isJavaEasy = true;
        Boolean booleanObject = Boolean.valueOf(isJavaEasy);
        System.out.println("Boolean: " + booleanObject);

        // Example 5: String to Integer conversion
        String value = "500";
        int convertedValue = Integer.parseInt(value);
        System.out.println("Converted String to int: " + convertedValue);

        // Example 6: Useful wrapper method
        System.out.println("Maximum int value: " + Integer.MAX_VALUE);
        System.out.println("Minimum int value: " + Integer.MIN_VALUE);
    }
}