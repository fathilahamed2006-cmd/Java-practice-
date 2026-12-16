class LibraryItem {
    int id, year;
    String title;
    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
    }
    void display() {
        System.out.println(id + " " + title + " " + year);
    }
    double lateFee(int days) {
        return 0;
    }}
class Book extends LibraryItem {
    String author;
    Book(int id, String title, int year, String author) {
        super(id, title, year);
        this.author = author;
    }
    Book(Book b) {
        this(b.id, b.title, b.year, b.author);
    }
    double lateFee(int days) {
        return days * 2;
    }
    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Late Fee: Rs." + lateFee(5));
    }}
class ReferenceBook extends Book {
    ReferenceBook(int id, String title, int year, String author) {
        super(id, title, year, author);
    }
    double lateFee(int days) {
        return 0;
    }
    void display() {
        super.display();
        System.out.println("Reference Book - Cannot Borrow");
        System.out.println("Late Fee: Rs.0");
    }}
class Magazine extends LibraryItem {
    Magazine(int id, String title, int year) {
        super(id, title, year);
    }
    double lateFee(int days) {
        return days;
    }
    void display() {
        super.display();
        System.out.println("Late Fee: Rs." + lateFee(5));
    }}
public class LibraryManagement {
    public static void main(String[] args) {
        Book b1 = new Book(101, "Java", 2024, "James");
        Book b2 = new Book(b1); // Duplicate
        ReferenceBook r1 = new ReferenceBook(102, "Java Guide", 2025, "Robert");
        Magazine m1 = new Magazine(103, "Science", 2025);
        LibraryItem[] items = {b1, b2, r1, m1};
        for (LibraryItem item : items) {
            System.out.println("\n----------------");
            item.display();
        }
        System.out.println("\nTotal Items: " + items.length);
    }}
