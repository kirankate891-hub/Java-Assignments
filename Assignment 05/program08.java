// Additional 2: Bank Account Hierarchy
class BankAccount {
    private long accountNumber;
    private String holderName;
    private double balance;

    public BankAccount(long accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public void display() {
        System.out.println("Account No: " + accountNumber + ", Holder: " + holderName + ", Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    private double interestRate;
    private double minimumBalance;

    public SavingsAccount(long accountNumber, String holderName, double balance,
                          double interestRate, double minimumBalance) {
        super(accountNumber, holderName, balance);
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Interest Rate: " + interestRate + "%, Minimum Balance: " + minimumBalance);
    }
}

class CurrentAccount extends BankAccount {
    private double overdraftLimit;
    private String businessName;

    public CurrentAccount(long accountNumber, String holderName, double balance,
                          double overdraftLimit, String businessName) {
        super(accountNumber, holderName, balance);
        this.overdraftLimit = overdraftLimit;
        this.businessName = businessName;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Overdraft Limit: " + overdraftLimit + ", Business: " + businessName);
    }
}

public class BankAccountDemo {
    public static void main(String[] args) {
        BankAccount[] accounts = {
            new SavingsAccount(1001L, "Kiran", 25000, 4.0, 1000),
            new CurrentAccount(2001L, "Sachin", 150000, 50000, "Kate Traders")
        };
        for (BankAccount acc : accounts) {
            acc.display();
            System.out.println("------------------");
        }
    }
}
