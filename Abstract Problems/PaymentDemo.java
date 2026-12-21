abstract class PaymentGateway {
    final int transactionId;
    double amount;
    PaymentGateway(int transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }
    void validateTransaction() {
        System.out.println("Transaction Validated");
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Payment Amount: " + amount);
    }
    abstract void processPayment();
}
class CreditCardPayment extends PaymentGateway {
    CreditCardPayment(int id, double amount) {
        super(id, amount);
    }
    @Override
    void processPayment() {
        System.out.println("Processing Credit Card Payment");
        System.out.println("Credit Card Payment Successful");
    }
}
class UPIPayment extends PaymentGateway {
    UPIPayment(int id, double amount) {
        super(id, amount);
    }
    @Override
    void processPayment() {
        System.out.println("Processing UPI Payment");
        System.out.println("UPI Payment Successful");
    }
}
class NetBankingPayment extends PaymentGateway {
    NetBankingPayment(int id, double amount) {
        super(id, amount);
    }
    @Override
    void processPayment() {
        System.out.println("Processing Net Banking Payment");
        System.out.println("Net Banking Payment Successful");
    }
}
public class PaymentDemo {
    public static void main(String[] args) {
        CreditCardPayment c = new CreditCardPayment(101, 5000);

        System.out.println("CREDIT CARD");
        c.validateTransaction();
        c.processPayment();

        System.out.println();

        UPIPayment u = new UPIPayment(102, 2000);

        System.out.println("UPI PAYMENT");
        u.validateTransaction();
        u.processPayment();
        System.out.println();

        NetBankingPayment n = new NetBankingPayment(103, 3000);
        System.out.println("NET BANKING");
        n.validateTransaction();
        n.processPayment();
    }
}
