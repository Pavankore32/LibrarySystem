import java.util.*;

public class Library {
    private Map<Integer, Book> books = new HashMap<>();
    private Map<Integer, User> users = new HashMap<>();
    private Map<Integer, Integer> issued = new HashMap<>(); // bookId -> userId

    public void addBook(Book book) { books.put(book.getId(), book); }
    public void addUser(User user) { users.put(user.getId(), user); }

    public boolean issueBook(int bookId, int userId) {
        Book b = books.get(bookId);
        User u = users.get(userId);
        if (b == null) {
            System.out.println("Error: Book not found (id=" + bookId + ")");
            return false;
        }
        if (u == null) {
            System.out.println("Error: User not found (id=" + userId + ")");
            return false;
        }
        if (b.isIssued()) {
            System.out.println("Error: Book is already issued.");
            return false;
        }
        b.setIssued(true);
        issued.put(bookId, userId);
        System.out.println("Success: Issued '" + b.getTitle() + "' to " + u.getName());
        return true;
    }

    public boolean returnBook(int bookId) {
        Book b = books.get(bookId);
        if (b == null) {
            System.out.println("Error: Book not found (id=" + bookId + ")");
            return false;
        }
        if (!b.isIssued()) {
            System.out.println("Error: Book is not currently issued.");
            return false;
        }
        b.setIssued(false);
        int userId = issued.remove(bookId);
        User u = users.get(userId);
        String userInfo = (u != null) ? u.getName() : ("userId=" + userId);
        System.out.println("Success: Book returned: '" + b.getTitle() + "' from " + userInfo);
        return true;
    }

    public void listBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }
        System.out.println("=== Books ===");
        for (Book b : books.values()) System.out.println(b);
    }

    public void listUsers() {
        if (users.isEmpty()) {
            System.out.println("No users registered.");
            return;
        }
        System.out.println("=== Users ===");
        for (User u : users.values()) System.out.println(u);
    }
}
