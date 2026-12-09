public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private String borrowerId; // null when available

    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getBorrowerId() { return borrowerId; }
    public void setBorrowerId(String borrowerId) { this.borrowerId = borrowerId; }
    public boolean isAvailable() { return borrowerId == null; }

    @Override public String toString() {
        return isbn + " | " + title + " | " + author + " | "
                + (isAvailable() ? "Available" : "Issued to " + borrowerId);
    }
}
