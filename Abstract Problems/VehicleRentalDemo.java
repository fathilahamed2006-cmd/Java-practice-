abstract class RentalVehicle {
    final String registrationNumber;
    double rentalRate;
    RentalVehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }
    abstract double calculateRental(int days);
    void displayDetails() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Rate: " + rentalRate);
    }
}
class CarRental extends RentalVehicle {
    CarRental(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }
    @Override
    double calculateRental(int days) {
        return rentalRate * days;
    }
}
class BikeRental extends RentalVehicle {
    BikeRental(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }
    @Override
    double calculateRental(int days) {
        return (rentalRate * days) + 100;
    }
}
public class VehicleRentalDemo {
    public static void main(String[] args) {
        CarRental car = new CarRental("TN49AB1234", 2000);

        System.out.println("CAR DETAILS");
        car.displayDetails();
        System.out.println("Rental Days: 3");
        System.out.println("Total Rental: " + car.calculateRental(3));

        System.out.println();

        BikeRental bike = new BikeRental("TN49CD5678", 500);

        System.out.println("BIKE DETAILS");
        bike.displayDetails();
        System.out.println("Rental Days: 3");
        System.out.println("Total Rental: " + bike.calculateRental(3));
    }
}
