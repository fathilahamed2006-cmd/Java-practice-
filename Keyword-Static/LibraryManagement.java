class Book {
    int isbn;
    String title;
    String author;
    static int count = 0;
    static {
        System.out.println("Library Management System is Ready!");
        System.out.println();
    }
    Book(int i, String t, String a) {
        isbn = i;
        title = t;
        author = a;
        count++;
    }
    void display() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println();
    }
    static void totalBooks() {
        System.out.println("Total Books: " + count);
    }
}
public class LibraryManagement {
    public static void main(String[] args) {

        Book b1 = new Book(101, "Java Programming", "James");
        Book b2 = new Book(102, "Python Basics", "Guido");
        Book b3 = new Book(103, "C Programming", "Dennis");
        Book b4 = new Book(104, "Web Development", "Tim");

        b1.display();
        b2.display();
        b3.display();
        b4.display();

        Book.totalBooks();
    }
}
