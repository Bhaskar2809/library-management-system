import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class Library {
    // LinkedHashMap keeps books in the order they were added, for listing.
    private final Map<String, Book> books = new LinkedHashMap<>();
    // HashMap gives fast member lookup by ID; order does not matter.
    private final Map<String, Member> members = new HashMap<>();
    private final Path file;

    public Library(Path file) throws IOException {
        this.file = file;
        load();
    }

    public void addBook(String isbn, String title, String author) throws LibraryException {
        requireText(isbn, title, author);
        if (books.containsKey(isbn)) throw new LibraryException("ISBN already exists.");
        books.put(isbn, new Book(isbn, title, author));
    }

    public void addMember(String id, String name, boolean faculty) throws LibraryException {
        requireText(id, name);
        if (members.containsKey(id)) throw new LibraryException("Member ID already exists.");
        members.put(id, faculty ? new Faculty(id, name) : new Student(id, name));
    }

    public List<Book> search(String keyword) {
        String key = keyword.toLowerCase();
        List<Book> found = new ArrayList<>();
        for (Book b : books.values()) {
            if (b.getTitle().toLowerCase().contains(key)
                    || b.getAuthor().toLowerCase().contains(key)
                    || b.getIsbn().equalsIgnoreCase(keyword)) {
                found.add(b);
            }
        }
        return found;
    }

    public void issue(String isbn, String memberId) throws LibraryException {
        Book book = findBook(isbn);
        Member member = members.get(memberId);
        if (member == null) throw new LibraryException("Member not found.");
        if (!book.isAvailable()) throw new BookUnavailableException("Book is already issued.");
        long held = books.values().stream()
                .filter(b -> memberId.equals(b.getBorrowerId())).count();
        if (held >= member.getBorrowLimit()) {
            throw new BorrowLimitException(member.getRole() + " limit of "
                    + member.getBorrowLimit() + " books reached.");
        }
        book.setBorrowerId(memberId);
    }

    public void giveBack(String isbn) throws LibraryException {
        Book book = findBook(isbn);
        if (book.isAvailable()) throw new LibraryException("Book was not issued.");
        book.setBorrowerId(null);
    }

    public void save() throws IOException {
        List<String> lines = new ArrayList<>();
        for (Member m : members.values()) {
            lines.add(String.join("\t", m.getRole(), m.getId(), m.getName()));
        }
        for (Book b : books.values()) {
            lines.add(String.join("\t", "BOOK", b.getIsbn(), b.getTitle(), b.getAuthor(),
                    b.isAvailable() ? "" : b.getBorrowerId()));
        }
        Files.write(file, lines, StandardCharsets.UTF_8);
    }

    private void load() throws IOException {
        if (!Files.exists(file)) return;
        for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
            String[] p = line.split("\t", -1);
            if (p[0].equals("BOOK")) {
                Book b = new Book(p[1], p[2], p[3]);
                if (!p[4].isEmpty()) b.setBorrowerId(p[4]);
                books.put(p[1], b);
            } else {
                members.put(p[1], p[0].equals("FACULTY")
                        ? new Faculty(p[1], p[2]) : new Student(p[1], p[2]));
            }
        }
    }

    private Book findBook(String isbn) throws LibraryException {
        Book book = books.get(isbn);
        if (book == null) throw new LibraryException("Book not found.");
        return book;
    }

    private void requireText(String... values) throws LibraryException {
        for (String v : values) {
            if (v.isEmpty() || v.contains("\t")) {
                throw new LibraryException("Fields cannot be empty or contain tabs.");
            }
        }
    }
}
