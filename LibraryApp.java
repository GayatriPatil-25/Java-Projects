 import java.util.ArrayList;
import java.util.Scanner;

class Book {
    String title;
    String author;
    boolean borrowed;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.borrowed = false;
    }

    @Override
    public String toString() {
        return title + " by " + author + (borrowed ? " (Borrowed)" : " (Available)");
    }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();

    void addBook(String title, String author) {
        books.add(new Book(title, author));
        System.out.println("✅ Book Added Successfully!");
    }

    void showBooks() {
        System.out.println("\n📚 Library Books:");
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        int i = 1;
        for (Book b : books) {
            System.out.println(i++ + ". " + b);
        }
    }

    void borrowBook(int index) {
        if (books.get(index).borrowed) {
            System.out.println("⚠️ Book already borrowed!");
        } else {
            books.get(index).borrowed = true;
            System.out.println("✅ Book Borrowed Successfully!");
        }
    }

    void returnBook(int index) {
        if (!books.get(index).borrowed) {
            System.out.println("⚠️ Book is not borrowed!");
        } else {
            books.get(index).borrowed = false;
            System.out.println("✅ Book Returned Successfully!");
        }
    }
}

public class LibraryApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();
        int choice;

        do {
            System.out.println("\n===== 📚 Library Management System =====");
            System.out.println("1️⃣ Add Book");
            System.out.println("2️⃣ View Books");
            System.out.println("3️⃣ Borrow Book");
            System.out.println("4️⃣ Return Book");
            System.out.println("5️⃣ Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    lib.addBook(title, author);
                    break;

                case 2:
                    lib.showBooks();
                    break;

                case 3:
                    lib.showBooks();
                    System.out.print("Enter book number to borrow: ");
                    lib.borrowBook(sc.nextInt() - 1);
                    break;

                case 4:
                    lib.showBooks();
                    System.out.print("Enter book number to return: ");
                    lib.returnBook(sc.nextInt() - 1);
                    break;

                case 5:
                    System.out.println("👋 Exiting... Thank you!");
                    break;

                default:
                    System.out.println("❌ Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}
 