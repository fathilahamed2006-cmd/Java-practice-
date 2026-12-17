class Product {
    int productId;
    String name;
    double price;
    static double taxPercentage = 18.0;
    Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }
    static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100);
    }
    static void changeTax(double tax) {
        taxPercentage = tax;
    }
    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Original Price: " + price);
        System.out.println("Final Price: " + calculateFinalPrice(price));
        System.out.println();
    }
} 
public class ProductInventorySystem {
    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Headphones", 5000);

        System.out.println("Tax Percentage: " + Product.taxPercentage + "%");

        System.out.println("\nBefore Tax Change:");
        p1.display();
        p2.display();
        p3.display();
        Product.changeTax(12.0);
        System.out.println("Tax Percentage: " + Product.taxPercentage + "%");
        System.out.println("\nAfter Tax Change:");
        p1.display();
        p2.display();
        p3.display();
        System.out.println("Static Method Example:");
        System.out.println("Final Price: " + Product.calculateFinalPrice(1000));
    }
}
