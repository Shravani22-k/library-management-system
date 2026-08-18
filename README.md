# Library Management System (Java)

A console-based Library Management System with file-based persistence,
built to practice core Java concepts: OOP, Collections, java.time, and File I/O.

## Features
- Add / remove books
- Search books by title, author, or genre
- Register members
- Issue books (with a 14-day loan period and a 3-book borrow limit per member)
- Return books with automatic late fine calculation (₹5/day, edit `FineCalculator.java` to change)
- View active loans
- All data is saved to plain text files in `data/` so it persists between runs

## Project Structure
```
LibraryManagementSystem/
├── src/
│   ├── Book.java
│   ├── Member.java
│   ├── Transaction.java
│   ├── FineCalculator.java
│   ├── Library.java
│   └── Main.java
├── data/                  <- created automatically on first run
│   ├── books.txt
│   ├── members.txt
│   └── transactions.txt
└── README.md
```

## How to Compile and Run

You need a JDK installed (Java 11+ recommended; the code uses `var` and `java.time`).

1. Open a terminal in the `LibraryManagementSystem` folder.
2. Compile all source files into a `bin` folder:
   ```
   javac -d bin src/*.java
   ```
3. Run the program (must run from the project root so it can find/create the `data/` folder):
   ```
   java -cp bin Main
   ```
4. You'll see a menu like this:
   ```
   ----------------------------------
   1. Add Book
   2. Remove Book
   3. Search Books
   4. List All Books
   5. Add Member
   6. List All Members
   7. Issue Book
   8. Return Book
   9. List Active Loans
   0. Exit
   Choose an option:
   ```

## Try it out
1. Choose `1` to add a couple of books.
2. Choose `5` to add a member.
3. Choose `7` to issue a book to that member.
4. Choose `8` to return it — if you want to test the fine logic, you can temporarily
   change `LOAN_PERIOD_DAYS` in `Library.java` to `-1` so the book is instantly "overdue."

## Where to Extend
- Add a login system (admin vs member roles)
- Add a reservation queue for books that are currently borrowed
- Replace the text-file persistence with SQLite/MySQL via JDBC
- Build a JavaFX or Swing GUI on top of the existing `Library` class (the logic layer
  is already separated from the console UI, so this should be a clean swap)
