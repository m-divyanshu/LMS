import java.util.*;
import manager.*;
import model.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryManager library = new LibraryManager();
        LoginManager login = new LoginManager();

        library.loadUsersFromFile();
        library.loadBooksFromFile();

        library.addUser(new User(1001, "Admin", "admin", "admin123", true, new ArrayList<>()));
        library.addUser(new User(1002, "Abhishek", "Abhi", "asdf123", false, new ArrayList<>()));

        library.addBook(new Book(101, "Basic of Java", "Mishra", "ABCPres", 2023, 10, 10));
        library.addBook(new Book(102, "Python", "Sharma", "Ganga Press", 2024, 3, 3));

        User currentUser = null;

        while (currentUser == null) {
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter your username: ");
                    String username = sc.next();
                    System.out.print("Enter your password: ");
                    String password = sc.next();
                    currentUser = login.userLogin(username, password, library.getAllUsers());
                    if (currentUser == null) {
                        System.out.println("Unable to login");
                    } else {
                        System.out.println("Login successful!");
                    }
                }
                case 2 -> {
                    System.out.print("Enter full name: ");
                    String name = sc.next();
                    System.out.print("Enter username: ");
                    String uname = sc.next();
                    System.out.print("Enter password: ");
                    String pass = sc.next();
                    int newId = library.getAllUsers().size() + 1003;
                    library.addUser(new User(newId, name, uname, pass, false, new ArrayList<>()));
                    System.out.println("User registered successfully!");
                }
                case 3 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }

        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. View All Books");
            System.out.println("2. Search Book");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Logout");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1 -> library.viewAllBooks();
                case 2 -> {
                    System.out.print("Enter book title to search: ");
                    String title = sc.nextLine();
                    library.searchBookByTitle(title);
                }
                case 3 -> {
                    System.out.print("Enter Book ID to borrow: ");
                    int bookId = sc.nextInt();
                    library.borrowBook(bookId, currentUser.getUserId());
                }
                case 4 -> {
                    System.out.print("Enter Book ID to return: ");
                    int bookId = sc.nextInt();
                    library.returnBook(bookId, currentUser.getUserId());
                }
                case 5 -> {
                    System.out.println("Logged out!");
                    currentUser = null;
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
