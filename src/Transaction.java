import java.time.LocalDate;

public class Transaction {
    private int bookId;
    private int memberId;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate; // null if not yet returned

    public Transaction(int bookId, int memberId, LocalDate issueDate, LocalDate dueDate) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.returnDate = null;
    }

    public int getBookId() { return bookId; }
    public int getMemberId() { return memberId; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public boolean isReturned() { return returnDate != null; }

    // Format: bookId,memberId,issueDate,dueDate,returnDate(or NULL)
    public String toFileString() {
        return bookId + "," + memberId + "," + issueDate + "," + dueDate + ","
                + (returnDate == null ? "NULL" : returnDate);
    }

    public static Transaction fromFileString(String line) {
        String[] parts = line.split(",");
        Transaction t = new Transaction(
                Integer.parseInt(parts[0]),
                Integer.parseInt(parts[1]),
                LocalDate.parse(parts[2]),
                LocalDate.parse(parts[3])
        );
        if (!parts[4].equals("NULL")) {
            t.setReturnDate(LocalDate.parse(parts[4]));
        }
        return t;
    }

    @Override
    public String toString() {
        return String.format("Book #%d -> Member #%d | Issued: %s | Due: %s | Returned: %s",
                bookId, memberId, issueDate, dueDate,
                returnDate == null ? "Not yet" : returnDate.toString());
    }
}
