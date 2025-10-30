import java.util.ArrayList;

public class Library {
    public ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book b) {
        books.add(b);
    }

    public void borrow(String bookTitle, Member m) {
        for (Book b : books) {
            if (b.title.equals(bookTitle)) {
                if (b.stock > 0 && m.borrowedBooks < 3) {
                    b.stock--;
                    m.borrowedBooks++;
                    System.out.println(m.name + " borrowed " + b.title);
                } else {
                    System.out.println("Borrow failed!");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }
}
