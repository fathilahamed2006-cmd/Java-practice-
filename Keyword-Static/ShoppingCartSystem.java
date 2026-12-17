class Customer {
    String name;
    int cartCount = 0;
    static int totalProducts = 0;
    Customer(String n) {
        name = n;
    }
    void addProducts(int n) {
        cartCount += n;
        totalProducts += n;
    }
    void display() {
        System.out.println("Customer Name: " + name);
        System.out.println("Products in Cart: " + cartCount);
        System.out.println();
    }
    static void displayTotal() {
        System.out.println("Total Products Added: " + totalProducts);
    }
}
public class ShoppingCartSystem {
    public static void main(String[] args) {

        Customer c1 = new Customer("Arun");
        Customer c2 = new Customer("Bala");
        Customer c3 = new Customer("David");

        c1.addProducts(3);
        c2.addProducts(5);
        c3.addProducts(2);

        c1.display();
        c2.display();
        c3.display();

        Customer.displayTotal();
    }
}
