// Additional 4: Product Hierarchy
class Product {
    private int productId;
    private String productName;
    private double price;

    public Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    public void display() {
        System.out.println("ID: " + productId + ", Name: " + productName + ", Price: " + price);
    }
}

class Electronics extends Product {
    private int warrantyMonths;
    private String brand;

    public Electronics(int productId, String productName, double price, int warrantyMonths, String brand) {
        super(productId, productName, price);
        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Warranty: " + warrantyMonths + " months, Brand: " + brand);
    }
}

class Clothing extends Product {
    private String size;
    private String fabric;

    public Clothing(int productId, String productName, double price, String size, String fabric) {
        super(productId, productName, price);
        this.size = size;
        this.fabric = fabric;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Size: " + size + ", Fabric: " + fabric);
    }
}

class Grocery extends Product {
    private String expiryDate;
    private double weightInKg;

    public Grocery(int productId, String productName, double price, String expiryDate, double weightInKg) {
        super(productId, productName, price);
        this.expiryDate = expiryDate;
        this.weightInKg = weightInKg;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Expiry Date: " + expiryDate + ", Weight: " + weightInKg + " kg");
    }
}

public class ProductDemo {
    public static void main(String[] args) {
        Product[] products = {
            new Electronics(1, "Headphones", 2500, 12, "boAt"),
            new Clothing(2, "T-Shirt", 799, "L", "Cotton"),
            new Grocery(3, "Basmati Rice", 120, "31-12-2027", 1.0)
        };
        for (Product p : products) {
            p.display();
            System.out.println("------------------");
        }
    }
}
