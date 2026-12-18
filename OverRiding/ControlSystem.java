class Vehicle {
    protected void startEngine() {
        System.out.println("Vehicle Engine Started");
    }
    protected double calculateMileage() {
        return 0;
    }
    public void displayVehicleDetails() {
        System.out.println("General Vehicle");
    }
    public final void serviceVehicle() {
        System.out.println("Vehicle Servicing Completed");
    }
}
class PetrolCar extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("Petrol Engine Started");
    }
    @Override
    public double calculateMileage() {
        return 20.5;
    }
    @Override
    public void displayVehicleDetails() {
        System.out.println("Petrol Car");
    }
}
class ElectricCar extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("Electric Motor Started");
    }
    @Override
    public double calculateMileage() {
        return 8.5;
    }
    @Override
    public void displayVehicleDetails() {
        System.out.println("Electric Car");
    }
}
class HybridCar extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("Petrol and Electric Engine Started");
    }
    @Override
    public double calculateMileage() {
        return 25.0;
    }
    @Override
    public void displayVehicleDetails() {
        System.out.println("Hybrid Car");
    }
}
public class Main {
    public static void main(String[] args) {
        Vehicle v;

        v = new PetrolCar();
        v.displayVehicleDetails();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.serviceVehicle();

        System.out.println();

        v = new ElectricCar();
        v.displayVehicleDetails();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.serviceVehicle();

        System.out.println();

        v = new HybridCar();
        v.displayVehicleDetails();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.serviceVehicle();
    }
}
