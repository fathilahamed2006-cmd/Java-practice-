class Billing {
    static long toPaise(String rupees) {
        String[] parts = rupees.split("\\.");
        long whole = Long.parseLong(parts[0]);
        String decimal = "00";
        if (parts.length > 1) {
            decimal = (parts[1] + "00").substring(0, 2);
        }

        long fraction = Long.parseLong(decimal);
        return whole * 100 + fraction;
    }
    static long applyDiscount(long paise, int percent) {

        return (paise * (100 - percent) + 50) / 100;
    }
    static long addGst(long paise, int rate) {

        return (paise * (100 + rate) + 50) / 100;
    }
    static String format(long paise) {
        long rupees = paise / 100;
        long remaining = paise % 100;
        return "Rs. " + rupees + "." + (remaining < 10 ? "0" : "") + remaining;
    }
}

public class Main {
    public static void main(String[] args) {
        long a = Billing.toPaise("0.10");
        long b = Billing.toPaise("0.20");
        long sum = a + b;
        System.out.println("0.10 + 0.20 = " + Billing.format(sum));
        long item1 = Billing.toPaise("100.00");
        long item2 = Billing.toPaise("200.00");
        long item3 = Billing.toPaise("300.00");
        long total = item1 + item2 + item3;
        System.out.println("\nOriginal Total: " + Billing.format(total));
        long discount = Billing.applyDiscount(total, 12);
        System.out.println("After 12% Discount: " + Billing.format(discount));
        long finalAmount = Billing.addGst(discount, 18);
        System.out.println("Final Bill with GST: " + Billing.format(finalAmount));
    }
}
