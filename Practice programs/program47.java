import java.util.Scanner;

public class Basics {

    static void hello() {
        System.out.println("Hello World");
        System.out.println("My name is Kiran");
    }

    static void arithmetic(Scanner sc) {
        System.out.print("Enter two numbers: ");
        double a = sc.nextDouble(), b = sc.nextDouble();
        System.out.println("Sum        = " + (a + b));
        System.out.println("Difference = " + (a - b));
        System.out.println("Product    = " + (a * b));
        if (b != 0) System.out.println("Quotient   = " + (a / b));
        else System.out.println("Cannot divide by zero");
    }

    static void swap(Scanner sc) {
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt(), b = sc.nextInt();

        int temp = a; a = b; b = temp;                 // with third variable
        System.out.println("With temp    : a=" + a + " b=" + b);

        a = a + b; b = a - b; a = a - b;               // without third variable
        System.out.println("Without temp : a=" + a + " b=" + b);
    }

    static void interest(Scanner sc) {
        System.out.print("Enter principal, rate(%), time(years): ");
        double p = sc.nextDouble(), r = sc.nextDouble(), t = sc.nextDouble();
        double si = (p * r * t) / 100;
        double ci = p * Math.pow(1 + r / 100, t) - p;
        System.out.println("Simple Interest   = " + si);
        System.out.println("Compound Interest = " + ci);
    }

    static void temperature(Scanner sc) {
        System.out.print("Enter temperature in Celsius: ");
        double c = sc.nextDouble();
        System.out.println("Fahrenheit = " + (c * 9 / 5 + 32));
        System.out.print("Enter temperature in Fahrenheit: ");
        double f = sc.nextDouble();
        System.out.println("Celsius = " + ((f - 32) * 5 / 9));
    }

    static void areas(Scanner sc) {
        System.out.print("Circle radius: ");
        double r = sc.nextDouble();
        System.out.println("Circle area = " + Math.PI * r * r
                + ", perimeter = " + 2 * Math.PI * r);

        System.out.print("Rectangle length and breadth: ");
        double l = sc.nextDouble(), b = sc.nextDouble();
        System.out.println("Rectangle area = " + l * b + ", perimeter = " + 2 * (l + b));

        System.out.print("Triangle base, height, side1, side2, side3: ");
        double base = sc.nextDouble(), h = sc.nextDouble();
        double s1 = sc.nextDouble(), s2 = sc.nextDouble(), s3 = sc.nextDouble();
        System.out.println("Triangle area = " + 0.5 * base * h
                + ", perimeter = " + (s1 + s2 + s3));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        hello();
        arithmetic(sc);
        swap(sc);
        interest(sc);
        temperature(sc);
        areas(sc);
        sc.close();
    }
}
