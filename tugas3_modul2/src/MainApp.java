public class MainApp {
    public static void main(String[] args) {
        Library lib = new Library();

        Book b1 = new Book();
        b1.title = "Refactoring";
        b1.author = "Martin Fowler";
        b1.stock = 2;

        Book b2 = new Book();
        b2.title = "Clean Code";
        b2.author = "Robert Martin";
        b2.stock = 1;

        lib.addBook(b1);
        lib.addBook(b2);

        Member m1 = new Member();
        m1.name = "Julian";
        m1.borrowedBooks = 0;

        lib.borrow("Refactoring", m1);
        lib.borrow("Clean Code", m1);

        m1.info();
    }
}
