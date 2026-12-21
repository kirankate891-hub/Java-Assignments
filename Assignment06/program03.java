import java.util.Scanner;

abstract class InsurancePolicy {
    protected String policyHolderName;
    protected double basePremium;

    public InsurancePolicy(String policyHolderName, double basePremium) {
        this.policyHolderName = policyHolderName;
        this.basePremium = basePremium;
    }

    abstract double calculatePremium();

    public void printPolicyDetails() {
        System.out.println("\n------ Policy Details ------");
        System.out.println("Policy Holder : " + policyHolderName);
        System.out.println("Base Premium  : Rs. " + String.format("%.2f", basePremium));
        System.out.println("Final Premium : Rs. " + String.format("%.2f", calculatePremium()));
    }
}

class CarInsurance extends InsurancePolicy {
    private int carAgeInYears;
    private boolean hadAccidentInLastYear;
    private double carValue;

    public CarInsurance(String name, double basePremium, int carAgeInYears,
                        boolean hadAccidentInLastYear, double carValue) {
        super(name, basePremium);
        this.carAgeInYears = carAgeInYears;
        this.hadAccidentInLastYear = hadAccidentInLastYear;
        this.carValue = carValue;
    }

    @Override
    double calculatePremium() {
        double premium = basePremium;

        if (carAgeInYears <= 3) {
            premium += basePremium * 0.10;
        } else if (carAgeInYears <= 7) {
            premium += basePremium * 0.20;
        } else {
            premium += basePremium * 0.30;
        }

        if (hadAccidentInLastYear) {
            premium += basePremium * 0.25;
        } else {
            premium -= basePremium * 0.10;
        }

        if (carValue > 1000000) {
            premium += 2000;
        }
        return premium;
    }
}

class HealthInsurance extends InsurancePolicy {
    private int age;
    private boolean isSmoker;
    private boolean hasPreExistingDisease;

    public HealthInsurance(String name, double basePremium, int age,
                           boolean isSmoker, boolean hasPreExistingDisease) {
        super(name, basePremium);
        this.age = age;
        this.isSmoker = isSmoker;
        this.hasPreExistingDisease = hasPreExistingDisease;
    }

    @Override
    double calculatePremium() {
        double premium = basePremium;

        if (age < 30) {
            premium += basePremium * 0.10;
        } else if (age <= 45) {
            premium += basePremium * 0.25;
        } else {
            premium += basePremium * 0.40;
        }

        if (isSmoker) {
            premium += basePremium * 0.30;
        } else {
            premium -= basePremium * 0.05;
        }

        if (hasPreExistingDisease) {
            premium += basePremium * 0.20;
        }
        return premium;
    }
}

public class InsuranceMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Policy Type:");
        System.out.println("1. Car Insurance");
        System.out.println("2. Health Insurance");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter policy holder name: ");
        String name = sc.nextLine();

        System.out.print("Enter base premium: ");
        double basePremium = sc.nextDouble();

        InsurancePolicy policy;

        if (choice == 1) {
            System.out.print("Enter car age (years): ");
            int carAge = sc.nextInt();
            System.out.print("Accident in last year? (true/false): ");
            boolean accident = sc.nextBoolean();
            System.out.print("Enter car value (Rs.): ");
            double carValue = sc.nextDouble();

            policy = new CarInsurance(name, basePremium, carAge, accident, carValue);

        } else if (choice == 2) {
            System.out.print("Enter age: ");
            int age = sc.nextInt();
            System.out.print("Are you a smoker? (true/false): ");
            boolean smoker = sc.nextBoolean();
            System.out.print("Pre-existing disease? (true/false): ");
            boolean disease = sc.nextBoolean();

            policy = new HealthInsurance(name, basePremium, age, smoker, disease);

        } else {
            System.out.println("Invalid choice!");
            sc.close();
            return;
        }

        policy.printPolicyDetails();
        sc.close();
    }
}
