// 1. INHERITANCE (multilevel): Person -> CollegeStudent -> GraduateStudent
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

class CollegeStudent extends Person {
    int rollNo;

    CollegeStudent(String name, int age, int rollNo) {
        super(name, age);
        this.rollNo = rollNo;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Roll No: " + rollNo);
    }
}

class GraduateStudent extends CollegeStudent {
    String degree;

    GraduateStudent(String name, int age, int rollNo, String degree) {
        super(name, age, rollNo);
        this.degree = degree;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Degree: " + degree);
    }
}

// 2. METHOD OVERLOADING (compile-time polymorphism)
class MathOps {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}

// 3. METHOD OVERRIDING + 4. POLYMORPHISM (runtime)
class Shape {
    double area() {
        return 0;
    }
}

class Circle extends Shape {
    double r;

    Circle(double r) {
        this.r = r;
    }

    @Override
    double area() {
        return Math.PI * r * r;
    }
}

class Rect extends Shape {
    double l, b;

    Rect(double l, double b) {
        this.l = l;
        this.b = b;
    }

    @Override
    double area() {
        return l * b;
    }
}

// 5. ABSTRACTION
abstract class Vehicle {
    abstract void start();

    void fuelInfo() {
        System.out.println("Every vehicle needs energy to run.");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car starts with a key / button.");
    }
}

class Bike extends Vehicle {
    @Override
    void start() {
        System.out.println("Bike starts with a kick / self start.");
    }
}

// 6. INTERFACE
interface PaymentMethod {
    void pay(double amount);
}

class CardPay implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using Card");
    }
}

class UpiPay implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using UPI");
    }
}

// 7. ENCAPSULATION
class Customer {
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 18 && age <= 100) {
            this.age = age;
        } else {
            System.out.println("Invalid age! Must be between 18 and 100.");
        }
    }
}

// 8. super and final keywords
class Animal {
    final String type = "Animal";   // final variable: cannot change
    String name;

    Animal(String name) {
        this.name = name;
    }

    void sound() {
        System.out.println(name + " makes a sound");
    }

    final void breathe() {          // final method: cannot be overridden
        System.out.println(name + " is breathing");
    }
}

class Dog extends Animal {
    Dog(String name) {
        super(name);                // super calls parent constructor
    }

    @Override
    void sound() {
        super.sound();              // super calls parent method
        System.out.println(name + " barks: Woof!");
    }
}

public class OOPPrograms {
    public static void main(String[] args) {

        System.out.println("===== 1. Inheritance =====");
        GraduateStudent g = new GraduateStudent("Kiran", 21, 35, "BSc Computer Science");
        g.display();

        System.out.println("\n===== 2. Overloading =====");
        MathOps m = new MathOps();
        System.out.println(m.add(2, 3));
        System.out.println(m.add(2, 3, 4));
        System.out.println(m.add(2.5, 3.5));

        System.out.println("\n===== 3 & 4. Overriding and Polymorphism =====");
        Shape[] shapes = { new Circle(7), new Rect(4, 5) };
        for (Shape s : shapes) {
            System.out.printf("Area = %.2f%n", s.area());
        }

        System.out.println("\n===== 5. Abstraction =====");
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();
        v1.start();
        v2.start();
        v1.fuelInfo();

        System.out.println("\n===== 6. Interface =====");
        PaymentMethod p1 = new CardPay();
        PaymentMethod p2 = new UpiPay();
        p1.pay(1500);
        p2.pay(800);

        System.out.println("\n===== 7. Encapsulation =====");
        Customer c = new Customer();
        c.setName("Kiran");
        c.setAge(15);     // rejected
        c.setAge(22);     // accepted
        System.out.println(c.getName() + ", " + c.getAge());

        System.out.println("\n===== 8. super and final =====");
        Dog d = new Dog("Tommy");
        d.sound();
        d.breathe();
        System.out.println("Type: " + d.type);
    }
}
