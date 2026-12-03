public class StringOperations {

    public static void main(String[] args) {

        // Example 1: Reverse a String
        String text = "Java";
        String reversed = new StringBuilder(text).reverse().toString();

        System.out.println("Reversed: " + reversed);


        // Example 2: Check Palindrome
        String word = "madam";
        String reverseWord = new StringBuilder(word).reverse().toString();

        System.out.println("Is Palindrome: " + word.equals(reverseWord));


        // Example 3: Count Vowels and Consonants
        String sentence = "Hello Java";
        int vowels = 0;
        int consonants = 0;

        for (int i = 0; i < sentence.length(); i++) {

            char ch = Character.toLowerCase(sentence.charAt(i));

            if (ch >= 'a' && ch <= 'z') {

                if (ch == 'a' || ch == 'e' || ch == 'i'
                        || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);


        // Example 4: Convert String to Character Array
        String language = "Java";
        char[] characters = language.toCharArray();

        System.out.print("Characters: ");

        for (char ch : characters) {
            System.out.print(ch + " ");
        }

        System.out.println();


        // Example 5: Split a String
        String languages = "Java,Python,SQL";

        String[] result = languages.split(",");

        System.out.println("Split Result:");

        for (String item : result) {
            System.out.println(item);
        }


        // Example 6: Count Words
        String sentence2 = "Java is a programming language";

        String[] words = sentence2.trim().split("\\s+");

        System.out.println("Word Count: " + words.length);
    }
}

/*
Expected Output:

Reversed: avaJ
Is Palindrome: true
Vowels: 4
Consonants: 4
Characters: J a v a
Split Result:
Java
Python
SQL
Word Count: 5
*/