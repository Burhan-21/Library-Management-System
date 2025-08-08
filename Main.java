import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();

        // Seed data
        lib.addBook(new Book(1, "The Alchemist", "Paulo Coelho"));
        lib.addBook(new Book(2, "Java: The Complete Reference", "Herbert Schildt"));
        lib.addBook(new Book(3, "Clean Code", "Robert C. Martin"));

        lib.addUser(new User(101, "Alice"));
        lib.addUser(new User(102, "Bob"));

        try (Scanner sc = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                System.out.println("""
                        \n=== Library Menu ===
                        1. Show all Books
                        2. Show all Users
                        3. Issue Book
                        4. Return Book
                        5. Show User's Issued Books
                        0. Exit
                        """);
                System.out.print("Choice: ");
                int ch = sc.nextInt();
                switch (ch) {
                    case 1 -> lib.showBooks();
                    case 2 -> lib.showUsers();
                    case 3 -> {
                        System.out.print("Enter User ID: ");
                        int uid = sc.nextInt();
                        System.out.print("Enter Book ID: ");
                        int bid = sc.nextInt();
                        lib.issueBook(uid, bid);
                    }
                    case 4 -> {
                        System.out.print("Enter User ID: ");
                        int uid = sc.nextInt();
                        System.out.print("Enter Book ID: ");
                        int bid = sc.nextInt();
                        lib.returnBook(uid, bid);
                    }
                    case 5 -> {
                        System.out.print("Enter User ID: ");
                        int uid = sc.nextInt();
                        lib.showUserIssuedBooks(uid);
                    }
                    case 0 -> {
                        System.out.println("Goodbye!");
                        running = false;
                    }
                    default -> System.out.println("Invalid selection.");
                }
            }
        }
    }
}
