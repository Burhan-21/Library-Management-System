import java.util.*;

public class Library {
    private final Map<Integer, Book> books = new HashMap<>();
    private final Map<Integer, User> users = new HashMap<>();
    private final Map<Integer, Set<Integer>> userToBookIds = new HashMap<>();

    public void addBook(Book book) {
        books.put(book.id(), book);
    }

    public void addUser(User user) {
        users.put(user.userId(), user);
    }

    public void showBooks() {
        System.out.println("\nCurrent Books:");
        books.values().forEach(System.out::println);
    }

    public void showUsers() {
        System.out.println("\nRegistered Users:");
        users.values().forEach(System.out::println);
    }

    public Optional<Book> getBook(int id) {
        return Optional.ofNullable(books.get(id));
    }

    public Optional<User> getUser(int id) {
        return Optional.ofNullable(users.get(id));
    }

    public boolean issueBook(int userId, int bookId) {
        var userOpt = getUser(userId);
        var bookOpt = getBook(bookId);

        if (userOpt.isEmpty()) {
            System.out.println("No such user.");
            return false;
        }
        if (bookOpt.isEmpty()) {
            System.out.println("No such book.");
            return false;
        }
        Book book = bookOpt.get();
        if (book.isIssued()) {
            System.out.println("Book is already issued.");
            return false;
        }
        book.issue();
        userToBookIds.computeIfAbsent(userId, k -> new HashSet<>()).add(bookId);

        System.out.println("Book issued!");
        return true;
    }

    public boolean returnBook(int userId, int bookId) {
        Set<Integer> issuedBooks = userToBookIds.get(userId);
        if (issuedBooks == null || !issuedBooks.contains(bookId)) {
            System.out.println("This user did not issue this book.");
            return false;
        }
        getBook(bookId).ifPresent(Book::returnBook);
        issuedBooks.remove(bookId);

        // Clean up mapping if user has returned all books
        if (issuedBooks.isEmpty()) userToBookIds.remove(userId);

        System.out.println("Book returned!");
        return true;
    }

    public void showUserIssuedBooks(int userId) {
        Set<Integer> issuedBooks = userToBookIds.get(userId);
        if (issuedBooks == null || issuedBooks.isEmpty()) {
            System.out.println("No books issued by this user.");
            return;
        }
        issuedBooks.stream()
                .map(books::get)
                .forEach(System.out::println);
    }
}
