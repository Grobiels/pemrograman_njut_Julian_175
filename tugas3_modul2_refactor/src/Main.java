public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        Book b1 = new Book("Refactoring", "Martin Fowler", 2);
        Book b2 = new Book("Clean Code", "Robert Martin", 1);

        library.addBook(b1);
        library.addBook(b2);

        Member m1 = new Member("Julian");

        library.showBooks();
        library.borrowBook("Refactoring", m1);
        library.borrowBook("Clean Code", m1);

        m1.displayInfo();
    }
}
