
class Booking {

    private final String guestName;
    private final int roomNumber;
    private final String[] services;
    
    Booking(String guestName, int roomNumber,
            String[] services) {

        this.guestName = guestName;
        this.roomNumber = roomNumber;

        this.services = services.clone();
    }
    String[] getServices() {
        return services.clone();
    }
    Booking(Booking b) {

        this.guestName = b.guestName;
        this.roomNumber = b.roomNumber;
        this.services = b.services.clone();
    }
    void display() {

        System.out.println("Guest: " + guestName);
        System.out.println("Room: " + roomNumber);

        System.out.print("Services: ");

        for (String s : services) {
            System.out.print(s + " ");
        }

        System.out.println("\n");
    }
}

public class Main {

    public static void main(String[] args) {

        String[] arr = {
            "Spa", "Breakfast", "Swimming"
        };

        Booking b1 = new Booking("Arun", 101, arr);
        arr[0] = "Changed";

        System.out.println("After changing original array:");
        b1.display();
        String[] copy = b1.getServices();

        copy[1] = "Changed Breakfast";

        System.out.println("After changing getter array:");
        b1.display();
        Booking b2 = new Booking(b1);

        System.out.println("Copied Booking:");
        b2.display();
    }
}
