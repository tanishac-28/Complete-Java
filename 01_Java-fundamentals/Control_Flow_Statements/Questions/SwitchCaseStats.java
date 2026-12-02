public class SwitchCaseStats {

    public static void main(String[] args) {

        // 1. Traditional Switch
        int day = 2;

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            default:
                System.out.println("Invalid Day");
        }

        // 2. Switch with String
        String language = "Java";

        switch (language) {
            case "Java":
                System.out.println("Programming Language");
                break;

            case "Python":
                System.out.println("Scripting Language");
                break;

            default:
                System.out.println("Unknown Language");
        }

        // 3. Fall-through Example
        int number = 1;

        switch (number) {
            case 1:
                System.out.println("One");

            case 2:
                System.out.println("Two");
                break;

            default:
                System.out.println("Other");
        }

        // 4. Modern Switch Expression
        int choice = 2;

        String result = switch (choice) {
            case 1 -> "One";
            case 2 -> "Two";
            case 3 -> "Three";
            default -> "Invalid";
        };

        System.out.println("Result: " + result);

        // 5. Switch Expression with yield
        int value = 2;

        String output = switch (value) {
            case 1 -> "First";

            case 2 -> {
                System.out.println("Matched case 2");
                yield "Second";
            }

            default -> "Other";
        };

        System.out.println("Output: " + output);
    }
}

/*
Expected Output:

Tuesday
Programming Language
One
Two
Result: Two
Matched case 2
Output: Second
*/