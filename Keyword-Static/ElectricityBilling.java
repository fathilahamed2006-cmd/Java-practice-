class Consumer {
    int consumerNumber;
    double units;
    static double pricePerUnit = 5.50;
    Consumer(int number, double u) {
        consumerNumber = number;
        units = u;
    }
    void display() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + units);
        System.out.println("Bill Amount: Rs." + calculateBill(units));
        System.out.println();
    }
    static double calculateBill(double units) {
        return units * pricePerUnit;
    }
    static void changeRate(double rate) {
        pricePerUnit = rate;
    }
}
public class ElectricityBilling {
    public static void main(String[] args) {

        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);
        Consumer c3 = new Consumer(103, 300);

        System.out.println("Before Changing Rate:");
        System.out.println("Price Per Unit: Rs." + Consumer.pricePerUnit);

        c1.display();
        c2.display();
        c3.display();

        Consumer.changeRate(6.00);

        System.out.println("After Changing Rate:");
        System.out.println("Price Per Unit: Rs." + Consumer.pricePerUnit);

        c1.display();
        c2.display();
        c3.display();
    }
}
