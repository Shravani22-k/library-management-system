public class Book {
    private int id;
    private String title;
    private String author;
    private String genre;
    private boolean isAvailable;

    public Book(int id, String title, String author, String genre) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.isAvailable = true;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    // Format used for saving to file: id,title,author,genre,isAvailable
    public String toFileString() {
        return id + "," + title + "," + author + "," + genre + "," + isAvailable;
    }

    public static Book fromFileString(String line) {
        String[] parts = line.split(",");
        Book b = new Book(Integer.parseInt(parts[0]), parts[1], parts[2], parts[3]);
        b.setAvailable(Boolean.parseBoolean(parts[4]));
        return b;
    }

    @Override
    public String toString() {
        return String.format("[%d] \"%s\" by %s (%s) - %s",
                id, title, author, genre, isAvailable ? "Available" : "Borrowed");
    }
}
