import java.util.Scanner;

public class Conditions {

    static void checkSign(int n) {
        if (n > 0) System.out.println("Positive");
        else if (n < 0) System.out.println("Negative");
        else System.out.println("Zero");
    }

    static void leapYear(int y) {
        if ((y % 4 == 0 && y % 100 != 0) || y % 400 == 0)
            System.out.println(y + " is a leap year");
        else
            System.out.println(y + " is not a leap year");
    }

    static void largest(int a, int b, int c) {
        int max = a;
        if (b > max) max = b;
        if (c > max) max = c;
        System.out.println("Largest = " + max);
    }

    static void calculator(Scanner sc) {
        System.out.print("Enter two numbers: ");
        double a = sc.nextDouble(), b = sc.nextDouble();
        System.out.print("Enter operator (+ - * / %): ");
        char op = sc.next().charAt(0);

        switch (op) {
            case '+': System.out.println("Result = " + (a + b)); break;
            case '-': System.out.println("Result = " + (a - b)); break;
            case '*': System.out.println("Result = " + (a * b)); break;
            case '/':
                if (b != 0) System.out.println("Result = " + (a / b));
                else System.out.println("Cannot divide by zero");
                break;
            case '%': System.out.println("Result = " + (a % b)); break;
            default:  System.out.println("Invalid operator");
        }
    }

    static void grade(int marks) {
        if (marks > 100 || marks < 0) System.out.println("Invalid marks");
        else if (marks >= 90) System.out.println("Grade A");
        else if (marks >= 75) System.out.println("Grade B");
        else if (marks >= 60) System.out.println("Grade C");
        else if (marks >= 40) System.out.println("Grade D");
        else System.out.println("Fail");
    }

    static void vowelOrConsonant(char ch) {
        ch = Character.toLowerCase(ch);
        if (!Character.isLetter(ch)) System.out.println("Not an alphabet");
        else if ("aeiou".indexOf(ch) != -1) System.out.println("Vowel");
        else System.out.println("Consonant");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        checkSign(sc.nextInt());

        System.out.print("Enter a year: ");
        leapYear(sc.nextInt());

        System.out.print("Enter three numbers: ");
        largest(sc.nextInt(), sc.nextInt(), sc.nextInt());

        calculator(sc);

        System.out.print("Enter marks: ");
        grade(sc.nextInt());

        System.out.print("Enter a character: ");
        vowelOrConsonant(sc.next().charAt(0));

        sc.close();
    }
}
