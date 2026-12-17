import java.util.*;

class StringDemo {
    public static void main(String[] args) {

        String str = "This is Kolkata. It is a beautiful city";

        // a) Length of string
        System.out.println("Length: " + str.length());

        // b) Number of blank spaces
        int spaces = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ')
                spaces++;
        }
        System.out.println("Blank spaces: " + spaces);

        // c) Number of character 'a'
        System.out.println("Number of a: " +
                (str.length() - str.replace("a", "").length()));

        // d) Number of character 'i'
        System.out.println("Number of i: " +
                (str.length() - str.replace("i", "").length()));

        // e) Replace i with a
        System.out.println("Replace i with a: " +
                str.replace('i', 'a'));

        // f) Convert to uppercase
        System.out.println("Uppercase: " + str.toUpperCase());

        // g) Unique characters
        String unique = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (unique.indexOf(ch) == -1) {
                unique += ch;
            }
        }
        System.out.println("Unique characters: " + unique);
    }
}