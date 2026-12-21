import java.util.Scanner;

abstract class ElectricityBill {
    protected String customerName;
    protected int units;

    public ElectricityBill(String customerName, int units) {
        this.customerName = customerName;
        this.units = units;
    }

    public void showUsage() {
        System.out.println("Customer Name  : " + customerName);
        System.out.println("Units Consumed : " + units);
    }

    abstract double calculateBill();

    public final void generateBill() {
        showUsage();
        double bill = calculateBill();
        double tax = bill * 0.05;
        double finalBill = bill + tax + 50;

        System.out.println("Base Bill      : Rs. " + String.format("%.2f", bill));
        System.out.println("Tax (5%)       : Rs. " + String.format("%.2f", tax));
        System.out.println("Fixed Charge   : Rs. 50.00");
        System.out.println("Final Bill     : Rs. " + String.format("%.2f", finalBill));
    }
}

class ResidentialBill extends ElectricityBill {

    public ResidentialBill(String customerName, int units) {
        super(customerName, units);
    }

    @Override
    double calculateBill() {
        double bill;

        if (units <= 100) {
            bill = units * 2.5;
        } else if (units <= 300) {
            bill = (100 * 2.5) + (units - 100) * 3.5;
        } else {
            bill = (100 * 2.5) + (200 * 3.5) + (units - 300) * 5;
        }

        if (units > 500) {
            bill += 150;
        }
        return bill;
    }
}

class CommercialBill extends ElectricityBill {

    public CommercialBill(String customerName, int units) {
        super(customerName, units);
    }

    @Override
    double calculateBill() {
        double bill = units * 6.5;

        if (units < 200) {
            bill = 1500;
        }
        if (units > 1000) {
            bill += bill * 0.08;
        }
        return bill;
    }
}

public class ElectricityBillMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Select Customer Type:");
        System.out.println("1. Residential");
        System.out.println("2. Commercial");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        System.out.print("Enter units consumed: ");
        int units = sc.nextInt();

        ElectricityBill bill;

        if (choice == 1) {
            bill = new ResidentialBill(name, units);
        } else if (choice == 2) {
            bill = new CommercialBill(name, units);
        } else {
            System.out.println("Invalid choice!");
            sc.close();
            return;
        }

        System.out.println();
        bill.generateBill();
        sc.close();
    }
}
