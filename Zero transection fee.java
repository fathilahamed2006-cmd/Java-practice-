
class FundTransfer {

    double balance = 500000;

    // 1. Net Banking – Zero transaction fee
    void transfer(long accountNumber, double amount) {

        if (amount <= 0 || amount > balance) {
            System.out.println("Invalid amount or insufficient balance");
            return;
        }

        balance -= amount;

        System.out.println("Net Banking Transfer Successful");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Amount: Rs." + amount);
        System.out.println("Transaction Fee: Rs.0");
        System.out.println("Remaining Balance: Rs." + balance);
    }

    // 2. UPI – Reject transfers above Rs.1 lakh
    void transfer(String upiId, double amount) {

        if (amount <= 0 || amount > 100000) {
            System.out.println("UPI Transfer Rejected");
            System.out.println("Maximum limit is Rs.1,00,000");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient Balance");
            return;
        }

        balance -= amount;

        System.out.println("UPI Transfer Successful");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Amount: Rs." + amount);
        System.out.println("Remaining Balance: Rs." + balance);
    }

    // 3. IMPS – Immediate transfer with Rs.5 fee + 18% GST
    void transfer(long accountNumber, double amount,
                  boolean isImmediate) {

        if (isImmediate) {

            double fee = 5;
            double gst = fee * 0.18;
            double totalFee = fee + gst;
            double totalDeduction = amount + totalFee;

            if (amount <= 0 || totalDeduction > balance) {
                System.out.println("IMPS Transfer Failed");
                return;
            }

            balance -= totalDeduction;

            System.out.println("IMPS Transfer Successful");
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Transfer Amount: Rs." + amount);
            System.out.println("Transaction Fee: Rs." + fee);
            System.out.println("GST (18%): Rs." + gst);
            System.out.println("Total Deduction: Rs." + totalDeduction);
            System.out.println("Remaining Balance: Rs." + balance);

        } else {

            // Calls the existing Net Banking method
            transfer(accountNumber, amount);
        }
    }

    // 4. Mobile Wallet
    void transfer(String mobileNumber, int amount) {

        if (amount <= 0 || amount > balance) {
            System.out.println("Mobile Wallet Transfer Failed");
            return;
        }

        balance -= amount;

        System.out.println("Mobile Wallet Transfer Successful");
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Amount: Rs." + amount);
        System.out.println("Remaining Balance: Rs." + balance);
    }
}

public class Main {

    public static void main(String[] args) {

        FundTransfer ft = new FundTransfer();
        ft.transfer(1234567890L, 10000.0);

        System.out.println("--------------------");
        ft.transfer("fathil@upi", 5000.0);

        System.out.println("--------------------");
        ft.transfer(9876543210L, 20000.0, true);
        System.out.println("--------------------");
        ft.transfer("9944728388", 2000);
    }
}
