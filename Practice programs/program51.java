import java.util.Scanner;

// 1. Student class
class Student {
    String name;
    int rollNo;
    double marks;

    Student(String name, int rollNo, double marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    void display() {
        System.out.println("Name: " + name + ", Roll No: " + rollNo + ", Marks: " + marks);
    }
}

// 2. Employee class with constructor overloading
class Employee {
    String name;
    int id;
    double salary;

    Employee() {
        this("Unknown", 0, 0.0);
    }

    Employee(String name) {
        this(name, 0, 0.0);
    }

    Employee(String name, int id) {
        this(name, id, 0.0);
    }

    Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    void display() {
        System.out.println("Employee -> Name: " + name + ", ID: " + id + ", Salary: " + salary);
    }
}

// 3. BankAccount class
class BankAccount {
    private String holder;
    private double balance;

    BankAccount(String holder, double balance) {
        this.holder = holder;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited Rs. " + amount);
        } else {
            System.out.println("Invalid amount");
        }
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
            System.out.println("Withdrawn Rs. " + amount);
        }
    }

    void checkBalance() {
        System.out.println(holder + "'s balance: Rs. " + balance);
    }
}

// 4. this and static: counting objects
class Counter {
    static int count = 0;
    int id;

    Counter() {
        count++;
        this.id = count;
    }

    static void showCount() {
        System.out.println("Objects created: " + count);
    }
}

// 5. Rectangle class
class Rectangle {
    double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    double area() {
        return length * breadth;
    }

    double perimeter() {
        return 2 * (length + breadth);
    }
}

public class ClassObjectPrograms {

    static void bankMenu(Scanner sc) {
        BankAccount acc = new BankAccount("Kiran", 1000);
        int choice;
        do {
            System.out.println("\n1. Deposit  2. Withdraw  3. Check Balance  4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Amount: ");
                    acc.deposit(sc.nextDouble());
                    break;
                case 2:
                    System.out.print("Amount: ");
                    acc.withdraw(sc.nextDouble());
                    break;
                case 3:
                    acc.checkBalance();
                    break;
                case 4:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 4);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Student (input from user)
        System.out.print("Enter name, roll no, marks: ");
        sc.nextLine();
        Student s1 = new Student(sc.next(), sc.nextInt(), sc.nextDouble());
        s1.display();

        // Employee overloading
        new Employee().display();
        new Employee("Rahul").display();
        new Employee("Sneha", 101).display();
        new Employee("Amit", 102, 45000).display();

        // Counter
        new Counter();
        new Counter();
        new Counter();
        Counter.showCount();

        // Rectangle
        Rectangle r = new Rectangle(5, 3);
        System.out.println("Area = " + r.area() + ", Perimeter = " + r.perimeter());

        // Bank account menu
        bankMenu(sc);

        sc.close();
    }
}
