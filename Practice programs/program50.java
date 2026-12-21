import java.util.Arrays;
import java.util.Scanner;

public class StringPrograms {

    static String reverse(String s) {
        String rev = "";
        for (int i = s.length() - 1; i >= 0; i--) rev += s.charAt(i);
        return rev;
    }

    static boolean isPalindrome(String s) {
        return s.equalsIgnoreCase(reverse(s));
    }

    static void countChars(String s) {
        int vowels = 0, consonants = 0, spaces = 0;
        for (char ch : s.toLowerCase().toCharArray()) {
            if (ch == ' ') spaces++;
            else if (Character.isLetter(ch)) {
                if ("aeiou".indexOf(ch) != -1) vowels++;
                else consonants++;
            }
        }
        System.out.println("Vowels = " + vowels + ", Consonants = " + consonants
                + ", Spaces = " + spaces);
    }

    static void charFrequency(String s) {
        int[] freq = new int[256];
        for (char ch : s.toCharArray()) freq[ch]++;
        System.out.println("Character frequency:");
        for (int i = 0; i < 256; i++)
            if (freq[i] > 0 && i != ' ')
                System.out.println("'" + (char) i + "' = " + freq[i]);
    }

    static boolean isAnagram(String a, String b) {
        a = a.replaceAll("\\s", "").toLowerCase();
        b = b.replaceAll("\\s", "").toLowerCase();
        if (a.length() != b.length()) return false;
        char[] x = a.toCharArray();
        char[] y = b.toCharArray();
        Arrays.sort(x);
        Arrays.sort(y);
        return Arrays.equals(x, y);
    }

    static int wordCount(String s) {
        s = s.trim();
        if (s.isEmpty()) return 0;
        return s.split("\\s+").length;
    }

    // Without using toUpperCase() / toLowerCase()
    static String toUpper(String s) {
        String result = "";
        for (char ch : s.toCharArray()) {
            if (ch >= 'a' && ch <= 'z') result += (char) (ch - 32);
            else result += ch;
        }
        return result;
    }

    static String toLower(String s) {
        String result = "";
        for (char ch : s.toCharArray()) {
            if (ch >= 'A' && ch <= 'Z') result += (char) (ch + 32);
            else result += ch;
        }
        return result;
    }

    static void compareStringTypes() {
        // String is immutable: every change creates a new object
        String s = "Java";
        s.concat(" Full Stack");
        System.out.println("String after concat (not stored): " + s);

        // StringBuilder is mutable and not thread-safe (faster)
        StringBuilder sb = new StringBuilder("Java");
        sb.append(" Full Stack");
        System.out.println("StringBuilder: " + sb);

        // StringBuffer is mutable and thread-safe (synchronized, slightly slower)
        StringBuffer sbf = new StringBuffer("Java");
        sbf.append(" Full Stack");
        System.out.println("StringBuffer : " + sbf);

        // Speed test
        long start = System.nanoTime();
        String str = "";
        for (int i = 0; i < 20000; i++) str += "a";
        long t1 = System.nanoTime() - start;

        start = System.nanoTime();
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < 20000; i++) b.append("a");
        long t2 = System.nanoTime() - start;

        start = System.nanoTime();
        StringBuffer bf = new StringBuffer();
        for (int i = 0; i < 20000; i++) bf.append("a");
        long t3 = System.nanoTime() - start;

        System.out.println("Time taken (nanoseconds):");
        System.out.println("String        : " + t1);
        System.out.println("StringBuilder : " + t2);
        System.out.println("StringBuffer  : " + t3);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        System.out.println("Reverse      : " + reverse(s));
        System.out.println(isPalindrome(s) ? "Palindrome" : "Not a palindrome");
        countChars(s);
        charFrequency(s);
        System.out.println("Word count   : " + wordCount(s));
        System.out.println("Uppercase    : " + toUpper(s));
        System.out.println("Lowercase    : " + toLower(s));

        System.out.print("Enter first string for anagram check: ");
        String a = sc.nextLine();
        System.out.print("Enter second string: ");
        String b = sc.nextLine();
        System.out.println(isAnagram(a, b) ? "Anagrams" : "Not anagrams");

        compareStringTypes();

        sc.close();
    }
}
