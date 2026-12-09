import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);

    private static String ask(String prompt) {
        System.out.print(prompt);
        return in.nextLine().trim();
    }

    public static void main(String[] args) throws IOException {
        Library library = new Library(Paths.get("library.txt"));
        try {
            while (true) {
                System.out.println("\n1.Add book  2.Add member  3.Search  4.Issue  5.Return  0.Exit");
                String choice = ask("Choice: ");
                if (choice.equals("0")) break;
                try {
                    switch (choice) {
                        case "1":
                            library.addBook(ask("ISBN: "), ask("Title: "), ask("Author: "));
                            break;
                        case "2":
                            library.addMember(ask("Member ID: "), ask("Name: "),
                                    ask("Faculty? (y/n): ").equalsIgnoreCase("y"));
                            break;
                        case "3":
                            List<Book> found = library.search(ask("Keyword (blank = all): "));
                            if (found.isEmpty()) System.out.println("No books found.");
                            found.forEach(System.out::println);
                            continue;
                        case "4":
                            library.issue(ask("ISBN: "), ask("Member ID: "));
                            break;
                        case "5":
                            library.giveBack(ask("ISBN: "));
                            break;
                        default:
                            System.out.println("Invalid choice.");
                            continue;
                    }
                    library.save();
                    System.out.println("Done.");
                } catch (LibraryException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("\nInput closed.");
        }
    }
}
