import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Library {
    private List<Book> books;
    private List<Member> members;
    private List<Transaction> transactions;

    private static final String BOOKS_FILE = "data/books.txt";
    private static final String MEMBERS_FILE = "data/members.txt";
    private static final String TRANSACTIONS_FILE = "data/transactions.txt";
    private static final int LOAN_PERIOD_DAYS = 14;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
        transactions = new ArrayList<>();
        loadAll();
    }

    // ---------- BOOK OPERATIONS ----------

    public Book addBook(String title, String author, String genre) {
        int newId = books.stream().mapToInt(Book::getId).max().orElse(0) + 1;
        Book book = new Book(newId, title, author, genre);
        books.add(book);
        saveBooks();
        return book;
    }

    public boolean removeBook(int bookId) {
        Optional<Book> book = findBookById(bookId);
        if (book.isPresent() && book.get().isAvailable()) {
            books.remove(book.get());
            saveBooks();
            return true;
        }
        return false; // either not found or currently borrowed
    }

    public Optional<Book> findBookById(int bookId) {
        return books.stream().filter(b -> b.getId() == bookId).findFirst();
    }

    public List<Book> searchBooks(String keyword) {
        String k = keyword.toLowerCase();
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(k)
                        || b.getAuthor().toLowerCase().contains(k)
                        || b.getGenre().toLowerCase().contains(k))
                .collect(Collectors.toList());
    }

    public List<Book> getAllBooks() {
        return books;
    }

    // ---------- MEMBER OPERATIONS ----------

    public Member addMember(String name) {
        int newId = members.stream().mapToInt(Member::getId).max().orElse(0) + 1;
        Member member = new Member(newId, name);
        members.add(member);
        saveMembers();
        return member;
    }

    public Optional<Member> findMemberById(int memberId) {
        return members.stream().filter(m -> m.getId() == memberId).findFirst();
    }

    public List<Member> getAllMembers() {
        return members;
    }

    // ---------- ISSUE / RETURN ----------

    public String issueBook(int bookId, int memberId) {
        Optional<Book> bookOpt = findBookById(bookId);
        Optional<Member> memberOpt = findMemberById(memberId);

        if (bookOpt.isEmpty()) return "Error: Book not found.";
        if (memberOpt.isEmpty()) return "Error: Member not found.";

        Book book = bookOpt.get();
        Member member = memberOpt.get();

        if (!book.isAvailable()) return "Error: Book is already borrowed.";
        if (!member.canBorrow()) return "Error: Member has reached the borrow limit (" + Member.MAX_BOOKS_ALLOWED + ").";

        LocalDate issueDate = LocalDate.now();
        LocalDate dueDate = issueDate.plusDays(LOAN_PERIOD_DAYS);

        book.setAvailable(false);
        member.borrowBook(bookId);
        transactions.add(new Transaction(bookId, memberId, issueDate, dueDate));

        saveBooks();
        saveMembers();
        saveTransactions();

        return "Success: Book issued. Due date: " + dueDate;
    }

    public String returnBook(int bookId, int memberId) {
        Optional<Book> bookOpt = findBookById(bookId);
        Optional<Member> memberOpt = findMemberById(memberId);

        if (bookOpt.isEmpty()) return "Error: Book not found.";
        if (memberOpt.isEmpty()) return "Error: Member not found.";

        Book book = bookOpt.get();
        Member member = memberOpt.get();

        // Find the active (unreturned) transaction for this book+member
        Optional<Transaction> txOpt = transactions.stream()
                .filter(t -> t.getBookId() == bookId && t.getMemberId() == memberId && !t.isReturned())
                .findFirst();

        if (txOpt.isEmpty()) return "Error: No active loan found for this book and member.";

        Transaction tx = txOpt.get();
        LocalDate returnDate = LocalDate.now();
        tx.setReturnDate(returnDate);

        book.setAvailable(true);
        member.returnBook(bookId);

        double fine = FineCalculator.calculateFine(tx.getDueDate(), returnDate);

        saveBooks();
        saveMembers();
        saveTransactions();

        if (fine > 0) {
            return String.format("Success: Book returned. Late by %d day(s). Fine: %.2f",
                    java.time.temporal.ChronoUnit.DAYS.between(tx.getDueDate(), returnDate), fine);
        }
        return "Success: Book returned on time. No fine.";
    }

    public List<Transaction> getActiveLoans() {
        return transactions.stream().filter(t -> !t.isReturned()).collect(Collectors.toList());
    }

    public List<Transaction> getAllTransactions() {
        return transactions;
    }

    // ---------- FILE PERSISTENCE ----------

    private void loadAll() {
        loadBooks();
        loadMembers();
        loadTransactions();
    }

    private void loadBooks() {
        List<String> lines = readLines(BOOKS_FILE);
        for (String line : lines) {
            if (!line.isBlank()) books.add(Book.fromFileString(line));
        }
    }

    private void loadMembers() {
        List<String> lines = readLines(MEMBERS_FILE);
        for (String line : lines) {
            if (!line.isBlank()) members.add(Member.fromFileString(line));
        }
    }

    private void loadTransactions() {
        List<String> lines = readLines(TRANSACTIONS_FILE);
        for (String line : lines) {
            if (!line.isBlank()) transactions.add(Transaction.fromFileString(line));
        }
    }

    private List<String> readLines(String path) {
        try {
            File f = new File(path);
            if (!f.exists()) return new ArrayList<>();
            return Files.readAllLines(Paths.get(path));
        } catch (IOException e) {
            System.out.println("Warning: could not read " + path + " (" + e.getMessage() + ")");
            return new ArrayList<>();
        }
    }

    private void saveBooks() {
        writeLines(BOOKS_FILE, books.stream().map(Book::toFileString).collect(Collectors.toList()));
    }

    private void saveMembers() {
        writeLines(MEMBERS_FILE, members.stream().map(Member::toFileString).collect(Collectors.toList()));
    }

    private void saveTransactions() {
        writeLines(TRANSACTIONS_FILE, transactions.stream().map(Transaction::toFileString).collect(Collectors.toList()));
    }

    private void writeLines(String path, List<String> lines) {
        try {
            File f = new File(path);
            f.getParentFile().mkdirs();
            Files.write(Paths.get(path), lines);
        } catch (IOException e) {
            System.out.println("Warning: could not write " + path + " (" + e.getMessage() + ")");
        }
    }
}
