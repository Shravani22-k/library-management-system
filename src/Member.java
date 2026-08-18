import java.util.ArrayList;
import java.util.List;

public class Member {
    private int id;
    private String name;
    private List<Integer> borrowedBookIds;

    public static final int MAX_BOOKS_ALLOWED = 3;

    public Member(int id, String name) {
        this.id = id;
        this.name = name;
        this.borrowedBookIds = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public List<Integer> getBorrowedBookIds() { return borrowedBookIds; }

    public boolean canBorrow() {
        return borrowedBookIds.size() < MAX_BOOKS_ALLOWED;
    }

    public void borrowBook(int bookId) {
        borrowedBookIds.add(bookId);
    }

    public void returnBook(int bookId) {
        borrowedBookIds.remove(Integer.valueOf(bookId));
    }

    // Format used for saving to file: id,name,bookId1|bookId2|...
    public String toFileString() {
        StringBuilder sb = new StringBuilder();
        sb.append(id).append(",").append(name).append(",");
        for (int i = 0; i < borrowedBookIds.size(); i++) {
            sb.append(borrowedBookIds.get(i));
            if (i < borrowedBookIds.size() - 1) sb.append("|");
        }
        return sb.toString();
    }

    public static Member fromFileString(String line) {
        String[] parts = line.split(",", -1);
        Member m = new Member(Integer.parseInt(parts[0]), parts[1]);
        if (parts.length > 2 && !parts[2].isEmpty()) {
            for (String idStr : parts[2].split("\\|")) {
                m.borrowedBookIds.add(Integer.parseInt(idStr));
            }
        }
        return m;
    }

    @Override
    public String toString() {
        return String.format("[%d] %s - Borrowed books: %s", id, name, borrowedBookIds);
    }
}
