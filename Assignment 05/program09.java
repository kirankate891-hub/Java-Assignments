// Additional 3: Person Hierarchy
class Person {
    private String name;
    private int age;
    private String city;

    public Person(String name, int age, String city) {
        this.name = name;
        this.age = age;
        this.city = city;
    }

    public void display() {
        System.out.println("Name: " + name + ", Age: " + age + ", City: " + city);
    }
}

class Student extends Person {
    private int rollNumber;
    private String course;
    private double percentage;

    public Student(String name, int age, String city, int rollNumber, String course, double percentage) {
        super(name, age, city);
        this.rollNumber = rollNumber;
        this.course = course;
        this.percentage = percentage;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Roll No: " + rollNumber + ", Course: " + course + ", Percentage: " + percentage);
    }
}

class Teacher extends Person {
    private String subject;
    private int experienceYears;
    private double salary;

    public Teacher(String name, int age, String city, String subject, int experienceYears, double salary) {
        super(name, age, city);
        this.subject = subject;
        this.experienceYears = experienceYears;
        this.salary = salary;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Subject: " + subject + ", Experience: " + experienceYears
                + " yrs, Salary: " + salary);
    }
}

public class PersonDemo {
    public static void main(String[] args) {
        Person[] people = {
            new Student("Kiran", 22, "Nashik", 35, "MCA", 78.5),
            new Teacher("Mrs. Patil", 40, "Nashik", "Java", 15, 60000)
        };
        for (Person p : people) {
            p.display();
            System.out.println("------------------");
        }
    }
}
