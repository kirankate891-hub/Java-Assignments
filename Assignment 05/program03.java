// 3. Shape Hierarchy
class Shape {
    private double area;

    protected void setArea(double area) { this.area = area; }
    public double getArea() { return area; }

    public void display() {
        System.out.println("Area: " + area);
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
        setArea(Math.PI * radius * radius);
    }

    @Override
    public void display() {
        System.out.println("Circle -> Radius: " + radius);
        super.display();
    }
}

class Triangle extends Shape {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
        setArea(0.5 * base * height);
    }

    @Override
    public void display() {
        System.out.println("Triangle -> Base: " + base + ", Height: " + height);
        super.display();
    }
}

class Rectangle extends Shape {
    private double length;
    private double breadth;

    public Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
        setArea(length * breadth);
    }

    @Override
    public void display() {
        System.out.println("Rectangle -> Length: " + length + ", Breadth: " + breadth);
        super.display();
    }
}

public class ShapeDemo {
    public static void main(String[] args) {
        Shape[] shapes = { new Circle(7), new Triangle(10, 5), new Rectangle(8, 4) };
        for (Shape s : shapes) {
            s.display();
            System.out.println("------------------");
        }
    }
}
