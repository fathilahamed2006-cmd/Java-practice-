class BankAccount {
    int accountNumber;
    double balance;
    static double interestRate = 6.0;
    BankAccount(int accNo, double bal) {
        accountNumber = accNo;
        balance = bal;
    }
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest: " + calculateInterest(balance));
        System.out.println();
    }
    static double calculateInterest(double balance) {
        return balance * interestRate / 100;
    }
    static void changeInterestRate(double rate) {
        interestRate = rate;
    }
}
public class BankManagement {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(101, 10000);
        BankAccount a2 = new BankAccount(102, 20000);
        BankAccount a3 = new BankAccount(103, 30000);
        System.out.println("Interest Rate: " + BankAccount.interestRate + "%");
        System.out.println("\nBefore Changing Interest Rate:");

        a1.display();
        a2.display();
        a3.display();

        BankAccount.changeInterestRate(8.0);
        System.out.println("After Changing Interest Rate:");
        a1.display();
        a2.display();
        a3.display();
    }
}
