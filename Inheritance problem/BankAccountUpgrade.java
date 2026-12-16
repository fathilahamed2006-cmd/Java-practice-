class BankAccount {
    int accountNumber;
    String holderName;
    double balance;
    BankAccount(int accountNumber, String holderName,
                double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }
    BankAccount(BankAccount account) {
        this.accountNumber = account.accountNumber;
        this.holderName = account.holderName;
        this.balance = account.balance;
    }
}
class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;
    SavingsAccount(BankAccount account,double interestRate,double minimumBalance) {

        super(account);
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }
    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful: " + amount);
        } else {
            System.out.println("Withdrawal Rejected: " + amount);
            System.out.println("Minimum balance must be maintained!");
        }
    }
    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;

        System.out.println("Interest Credited: " + interest);
    }
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}
public class BankAccountUpgrade {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(101, "Arun", 10000);
        SavingsAccount s1 = new SavingsAccount(b1, 5, 2000);

        System.out.println("Savings Account Details");
        s1.display();

        System.out.println("\nWithdrawal Operations");
        s1.withdraw(3000);
        s1.withdraw(6000);
        System.out.println("\nInterest Calculation");
        s1.creditInterest();
        System.out.println("\nFinal Account Details");
        s1.display();
    }
}
