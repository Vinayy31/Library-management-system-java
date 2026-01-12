
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class Book {
    private String title;
    private String author;
    private String isbn;
    private boolean available;

   
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.available = true;
    }

   
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void borrowBook() {
        available = false;
    }

    public void returnBook() {
        available = true;
    }

    public void getDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
        System.out.println("Availability: " + (available ? "Available" : "Borrowed"));
    }
}

class Library {
    private List<Book> books = new ArrayList<>();

  
    public void addBook(String title, String author, String isbn) {
        books.add(new Book(title, author, isbn));
        System.out.println("Book added successfully!");
    }

    
    public void searchBook(String keyword) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(keyword) ||
                book.getAuthor().equalsIgnoreCase(keyword)) {
                book.getDetails();
                return;
            }
        }
        System.out.println("Book not found!");
    }

    public void borrowBook(String keyword) {
        for (Book book : books) {
            if ((book.getTitle().equalsIgnoreCase(keyword) ||
                 book.getAuthor().equalsIgnoreCase(keyword)) &&
                 book.isAvailable()) {
                book.borrowBook();
                System.out.println("Book borrowed successfully!");
                return;
            }
        }
        System.out.println("Book not available or not found!");
    }

    
    public void returnBook(String keyword) {
        for (Book book : books) {
            if ((book.getTitle().equalsIgnoreCase(keyword) ||
                 book.getAuthor().equalsIgnoreCase(keyword)) &&
                 !book.isAvailable()) {
                book.returnBook();
                System.out.println("Book returned successfully!");
                return;
            }
        }
        System.out.println("Book not found or already available!");
    }

    
    public void listAvailableBooks() {
        boolean found = false;
        System.out.println("\nAvailable Books:");
        for (Book book : books) {
            if (book.isAvailable()) {
                book.getDetails();
                System.out.println("--------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books available!");
        }
    }
}


public class Library1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        int choice;

        do {
            System.out.println("\nLibrary Management System");
            System.out.println("1. Add Book");
            System.out.println("2. Search Book");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. List Available Books");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter book author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter book ISBN: ");
                    String isbn = sc.nextLine();
                    library.addBook(title, author, isbn);
                    break;

                case 2:
                    System.out.print("Enter book title or author: ");
                    library.searchBook(sc.nextLine());
                    break;

                case 3:
                    System.out.print("Enter book title or author to borrow: ");
                    library.borrowBook(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter book title or author to return: ");
                    library.returnBook(sc.nextLine());
                    break;

                case 5:
                    library.listAvailableBooks();
                    break;

                case 6:
                    System.out.println("Exiting Library Management System...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
