abstract class Payment {
    protected int paymentId;
    protected double amount;
    protected String payerName;
    protected String status;

    public Payment(int paymentId, double amount, String payerName) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.payerName = payerName;
        this.status = "PENDING";
    }

    public void printSummary() {
        System.out.println("---------- Payment Summary ----------");
        System.out.println("Payment ID  : " + paymentId);
        System.out.println("Payer Name  : " + payerName);
        System.out.println("Amount      : Rs. " + amount);
        System.out.println("Status      : " + status);
        System.out.println("-------------------------------------\n");
    }

    public final void process() {
        System.out.println("Processing payment " + paymentId + "...");
        if (validate()) {
            deductAmount();
            sendNotification();
            status = "SUCCESS";
        } else {
            status = "FAILED";
            System.out.println("Validation failed. Payment cancelled.");
        }
    }

    abstract boolean validate();
    abstract void deductAmount();
    abstract void sendNotification();
}

class CardPayment extends Payment {
    private String cardNumber;
    private String cvv;

    public CardPayment(int paymentId, double amount, String payerName,
                       String cardNumber, String cvv) {
        super(paymentId, amount, payerName);
        this.cardNumber = cardNumber;
        this.cvv = cvv;
    }

    @Override
    boolean validate() {
        return cardNumber.matches("\\d{16}") && cvv.matches("\\d{3}") && amount > 0;
    }

    @Override
    void deductAmount() {
        System.out.println("Rs. " + amount + " deducted from card ending with "
                + cardNumber.substring(12));
    }

    @Override
    void sendNotification() {
        System.out.println("Notification sent to " + payerName + ": Card payment successful.");
    }
}

class UPIPayment extends Payment {
    private String upiId;

    public UPIPayment(int paymentId, double amount, String payerName, String upiId) {
        super(paymentId, amount, payerName);
        this.upiId = upiId;
    }

    @Override
    boolean validate() {
        return upiId.contains("@") && amount >= 1 && amount <= 100000;
    }

    @Override
    void deductAmount() {
        System.out.println("Rs. " + amount + " deducted from UPI ID " + upiId);
    }

    @Override
    void sendNotification() {
        System.out.println("Notification sent to " + payerName + ": UPI payment successful.");
    }
}

public class PaymentMain {
    public static void main(String[] args) {
        Payment[] payments = {
            new CardPayment(101, 5000, "Kiran", "1234567890123456", "123"),
            new UPIPayment(102, 2500, "Rahul", "rahul@upi"),
            new CardPayment(103, 3000, "Sneha", "12345", "12"),
            new UPIPayment(104, 150000, "Amit", "amit@upi")
        };

        for (Payment p : payments) {
            p.process();
            p.printSummary();
        }
    }
}
