import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        Scanner sc = new Scanner(System.in);

        // Add some sample books and users
        lib.addBook(new Book(1, "Clean Code", "Robert C. Martin"));
        lib.addBook(new Book(2, "Effective Java", "Joshua Bloch"));
        lib.addBook(new Book(3, "Thinking in Java", "Bruce Eckel"));

        lib.addUser(new User(101, "Alice"));
        lib.addUser(new User(102, "Bob"));

        boolean running = true;
        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1) List books");
            System.out.println("2) List users");
            System.out.println("3) Add book");
            System.out.println("4) Add user");
            System.out.println("5) Issue book");
            System.out.println("6) Return book");
            System.out.println("7) Exit");
            System.out.print("Choose option: ");

            String option = sc.nextLine().trim();
            try {
                switch (option) {
                    case "1": lib.listBooks(); break;
                    case "2": lib.listUsers(); break;
                    case "3":
                        System.out.print("Book id: "); int bid = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Title: "); String title = sc.nextLine().trim();
                        System.out.print("Author: "); String author = sc.nextLine().trim();
                        lib.addBook(new Book(bid, title, author));
                        System.out.println("Book added.");
                        break;
                    case "4":
                        System.out.print("User id: "); int uid = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Name: "); String name = sc.nextLine().trim();
                        lib.addUser(new User(uid, name));
                        System.out.println("User added.");
                        break;
                    case "5":
                        System.out.print("Book id to issue: "); int ib = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("User id: "); int iu = Integer.parseInt(sc.nextLine().trim());
                        lib.issueBook(ib, iu);
                        break;
                    case "6":
                        System.out.print("Book id to return: "); int rb = Integer.parseInt(sc.nextLine().trim());
                        lib.returnBook(rb);
                        break;
                    case "7": running = false; break;
                    default: System.out.println("Invalid option. Try again.");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Invalid number entered. Try again.");
            }
        }
        sc.close();
        System.out.println("Goodbye!");
    }
}
