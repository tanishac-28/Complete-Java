package Topics.TreeMap;

import java.util.TreeMap;

public class TreeMapNaturalOrdering {

    // Topic: TreeMap - Natural Ordering
    // Question: Demonstrate natural ordering of Integer, String and Character keys.
    // Important Notes:
    // 1. TreeMap sorts keys in ascending natural order by default.
    // 2. Integer keys are sorted numerically.
    // 3. String keys are sorted lexicographically.
    // 4. Character keys are sorted by Unicode values.

    public static void main(String[] args) {

        // 1. Integer Ordering
        TreeMap<Integer, String> numbers = new TreeMap<>();

        numbers.put(40, "Forty");
        numbers.put(10, "Ten");
        numbers.put(30, "Thirty");
        numbers.put(20, "Twenty");

        System.out.println("Integer Ordering: " + numbers);

        // 2. String Ordering
        TreeMap<String, Integer> languages = new TreeMap<>();

        languages.put("Python", 1);
        languages.put("Java", 2);
        languages.put("C++", 3);
        languages.put("JavaScript", 4);

        System.out.println("String Ordering: " + languages);

        // 3. Character Ordering
        TreeMap<Character, String> characters = new TreeMap<>();

        characters.put('D', "Delta");
        characters.put('A', "Alpha");
        characters.put('C', "Charlie");
        characters.put('B', "Bravo");

        System.out.println("Character Ordering: " + characters);

        // 4. First and Last Key
        System.out.println("Smallest Number: " + numbers.firstKey());
        System.out.println("Largest Number: " + numbers.lastKey());
    }
}

/*
Expected Output:

Integer Ordering: {10=Ten, 20=Twenty, 30=Thirty, 40=Forty}
String Ordering: {C++=3, Java=2, JavaScript=4, Python=1}
Character Ordering: {A=Alpha, B=Bravo, C=Charlie, D=Delta}
Smallest Number: 10
Largest Number: 40

Time Complexity:
put()       - O(log n)
firstKey()  - O(log n)
lastKey()   - O(log n)

Space Complexity: O(n)
*/