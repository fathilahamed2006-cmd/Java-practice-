class Vehicle {
    int registrationNumber;
    String vehicleType;
    static int count = 0;
    Vehicle(int number, String type) {
        registrationNumber = number;
        vehicleType = type;
        count++;
    }
    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println();
    }
    static boolean compareCategory(String type1, String type2) {
        return type1.equalsIgnoreCase(type2);
    }
    static void totalVehicles() {
        System.out.println("Total Vehicles: " + count);
    }
}
public class VehicleRental {
    public static void main(String[] args) {

        Vehicle v1 = new Vehicle(101, "Car");
        Vehicle v2 = new Vehicle(102, "Bike");
        Vehicle v3 = new Vehicle(103, "Car");
        Vehicle v4 = new Vehicle(104, "Bus");

        v1.display();
        v2.display();
        v3.display();
        v4.display();
        Vehicle.totalVehicles();
        System.out.println("Comparing Vehicle Categories:");
        System.out.println("Car and Bike: " + Vehicle.compareCategory("Car", "Bike"));
        System.out.println("Car and Car: " + Vehicle.compareCategory("Car", "Car"));
    }
}
