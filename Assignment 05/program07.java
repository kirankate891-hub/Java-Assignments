// Additional 1: Animal Hierarchy
class Animal {
    private String name;
    private int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

class Dog extends Animal {
    private String breed;
    private boolean isTrained;

    public Dog(String name, int age, String breed, boolean isTrained) {
        super(name, age);
        this.breed = breed;
        this.isTrained = isTrained;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Breed: " + breed + ", Trained: " + isTrained);
    }
}

class Cat extends Animal {
    private String furColor;
    private int livesLeft;

    public Cat(String name, int age, String furColor, int livesLeft) {
        super(name, age);
        this.furColor = furColor;
        this.livesLeft = livesLeft;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Fur Color: " + furColor + ", Lives Left: " + livesLeft);
    }
}

class Bird extends Animal {
    private double wingSpan;
    private boolean canFly;

    public Bird(String name, int age, double wingSpan, boolean canFly) {
        super(name, age);
        this.wingSpan = wingSpan;
        this.canFly = canFly;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Wing Span: " + wingSpan + " cm, Can Fly: " + canFly);
    }
}

public class AnimalDemo {
    public static void main(String[] args) {
        Animal[] animals = {
            new Dog("Tommy", 3, "Labrador", true),
            new Cat("Kitty", 2, "White", 9),
            new Bird("Tweety", 1, 25.5, true)
        };
        for (Animal a : animals) {
            a.display();
            System.out.println("------------------");
        }
    }
}
