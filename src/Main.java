import java.util.List;
import java.util.Scanner;

public class Main {
    private static Library library = new Library();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("=== Welcome to the Library Management System ===");

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": addBook(); break;
                case "2": removeBook(); break;
                case "3": searchBooks(); break;
                case "4": listAllBooks(); break;
                case "5": addMember(); break;
                case "6": listAllMembers(); break;
                case "7": issueBook(); break;
                case "8": returnBook(); break;
                case "9": listActiveLoans(); break;
                case "0":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n----------------------------------");
        System.out.println("1. Add Book");
        System.out.println("2. Remove Book");
        System.out.println("3. Search Books");
        System.out.println("4. List All Books");
        System.out.println("5. Add Member");
        System.out.println("6. List All Members");
        System.out.println("7. Issue Book");
        System.out.println("8. Return Book");
        System.out.println("9. List Active Loans");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        int val = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return val;
    }

    private static void addBook() {
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Author: ");
        String author = scanner.nextLine();
        System.out.print("Genre: ");
        String genre = scanner.nextLine();

        var book = library.addBook(title, author, genre);
        System.out.println("Book added: " + book);
    }

    private static void removeBook() {
        int id = readInt("Book ID to remove: ");
        boolean success = library.removeBook(id);
        System.out.println(success ? "Book removed." : "Could not remove (not found or currently borrowed).");
    }

    private static void searchBooks() {
        System.out.print("Enter keyword (title/author/genre): ");
        String keyword = scanner.nextLine();
        List<Book> results = library.searchBooks(keyword);
        if (results.isEmpty()) {
            System.out.println("No matching books found.");
        } else {
            results.forEach(System.out::println);
        }
    }

    private static void listAllBooks() {
        List<Book> allBooks = library.getAllBooks();
        if (allBooks.isEmpty()) {
            System.out.println("No books in the catalog yet.");
        } else {
            allBooks.forEach(System.out::println);
        }
    }

    private static void addMember() {
        System.out.print("Member name: ");
        String name = scanner.nextLine();
        var member = library.addMember(name);
        System.out.println("Member added: " + member);
    }

    private static void listAllMembers() {
        List<Member> allMembers = library.getAllMembers();
        if (allMembers.isEmpty()) {
            System.out.println("No members registered yet.");
        } else {
            allMembers.forEach(System.out::println);
        }
    }

    private static void issueBook() {
        int bookId = readInt("Book ID: ");
        int memberId = readInt("Member ID: ");
        String result = library.issueBook(bookId, memberId);
        System.out.println(result);
    }

    private static void returnBook() {
        int bookId = readInt("Book ID: ");
        int memberId = readInt("Member ID: ");
        String result = library.returnBook(bookId, memberId);
        System.out.println(result);
    }

    private static void listActiveLoans() {
        List<Transaction> active = library.getActiveLoans();
        if (active.isEmpty()) {
            System.out.println("No active loans.");
        } else {
            active.forEach(System.out::println);
        }
    }
}
