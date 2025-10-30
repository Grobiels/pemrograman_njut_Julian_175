import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book b) {
        books.add(b);
    }

    public void showBooks() {
        System.out.println("=== Book List ===");
        for (Book b : books) {
            b.displayInfo();
            System.out.println();
        }
    }

    // Extract Method: separate borrowing logic
    public void borrowBook(String title, Member member) {
        Book book = findBook(title);
        if (book != null && member.canBorrow() && book.borrowBook()) {
            member.borrowOne();
            Transaction t = new Transaction(member, book);
            t.printTransaction();
        } else {
            System.out.println("Borrow failed!");
        }
    }

    private Book findBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }
}
