class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    double withdraw(double amount) {
        System.out.println("General Withdrawal");
        return balance;
    }
}
class SavingsAccount extends BankAccount {
    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }
    @Override
    public double withdraw(double amount) {
        if (balance - amount >= 5000) {
            balance = balance - amount;
            System.out.println("Savings Account Withdrawal Successful");
        } else {
            System.out.println("Minimum balance of 5000 must be maintained");
        }
        return balance;
    }
}
class CurrentAccount extends BankAccount {
    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }
    @Override
    public double withdraw(double amount) {
        if (balance - amount >= -50000) {
            balance = balance - amount;
            System.out.println("Current Account Withdrawal Successful");
        } else {
            System.out.println("Overdraft limit exceeded");
        }
        return balance;
    }
}
class SeniorCitizenAccount extends BankAccount {
    SeniorCitizenAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }
    @Override
    public double withdraw(double amount) {
        if (amount <= balance + 2000) {
            balance = balance - amount;
            System.out.println("Senior Citizen Withdrawal Successful");
        } else {
            System.out.println("Withdrawal limit exceeded");
        }
        return balance;
    }
}
public class Main {
    public static void main(String[] args) {
        BankAccount b;
        b = new SavingsAccount(101, 20000);
        System.out.println("Remaining Balance: " + b.withdraw(10000));
        System.out.println();
        b = new CurrentAccount(102, 30000);
        System.out.println("Remaining Balance: " + b.withdraw(50000));
        System.out.println();
        b = new SeniorCitizenAccount(103, 15000);
        System.out.println("Remaining Balance: " + b.withdraw(16000));
    }
}
