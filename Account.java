class Account {

    int accountNumber;
    double balance;

    Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    void transfer(double amount, Account to,
                  String remark) {

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        if (balance >= amount) {

            balance -= amount;
            to.balance += amount;

            System.out.println(
                "Transferred Rs. " + amount +
                " from " + accountNumber +
                " to " + to.accountNumber
            );

            System.out.println("Remark: " + remark);
        }
        else {
            System.out.println("Insufficient balance");
        }
    }
    void transfer(double amount, Account to) {
        transfer(amount, to, "Normal Transfer");
    }
    void transfer(double amount, Account to, boolean notifyBySms) {

        transfer(amount, to, notifyBySms ? "SMS Notification Enabled": "SMS Notification Disabled");
    }
    void transfer(Account to, double amount) {
        transfer(amount, to, "Account Transfer");
    }

    void display() {
        System.out.println("Account: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println();
    }
}

public class Main {

    public static void main(String[] args) {

        Account a1 = new Account(101, 10000);
        Account a2 = new Account(102, 5000);

        a1.transfer(1000, a2);

        a1.transfer(500, a2, "College Fees");

        a1.transfer(300, a2, true);

        a1.transfer(a2, 200);

        System.out.println("\nFinal Balances:");

        a1.display();
        a2.display();
    }
}
