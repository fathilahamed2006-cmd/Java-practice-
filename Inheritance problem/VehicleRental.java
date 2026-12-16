class Vehicle {
    String regNo, brand;
    double rent;
    Vehicle() {
        regNo = "Not Assigned";
        brand = "Unknown";
        rent = 0;
        System.out.println("Vehicle Constructor");
    }
    Vehicle(String r, String b, double rent) {
        regNo = r;
        brand = b;
        this.rent = rent;
        System.out.println("Vehicle Constructor");
    }
}
class Car extends Vehicle {
    int seats;
    boolean ac;
    Car() {
        super();
        seats = 0;
        ac = false;
        System.out.println("Car Constructor");
    }
    Car(String r, String b, double rent, int s, boolean a) {
        super(r, b, rent);
        seats = s;
        ac = a;
        System.out.println("Car Constructor");
    }
    double calculateRent(int days) {
        double total = rent * days;
        if (ac) {
            total = total + total * 10 / 100;
        }
        return total;
    }
    void display() {
        System.out.println("Registration No: " + regNo);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rent);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}
public class VehicleRental {
    public static void main(String[] args) {
        Car c1 = new Car("TN01AB1234", "Toyota", 1000, 5, true);
        c1.display();
        System.out.println("Rent for 5 days: " + c1.calculateRent(5));
        Car c2 = new Car();
        c2.display();
    }
}
