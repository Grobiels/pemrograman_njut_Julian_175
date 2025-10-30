public class Member {
    private String name;
    private int borrowedBooks;
    private static final int MAX_BORROW_LIMIT = 3; // Introduce Constant

    public Member(String name) {
        this.name = name;
        this.borrowedBooks = 0;
    }

    public String getName() { return name; }
    public int getBorrowedBooks() { return borrowedBooks; }

    public boolean canBorrow() {
        return borrowedBooks < MAX_BORROW_LIMIT;
    }

    public void borrowOne() { borrowedBooks++; }
    public void returnOne() { if (borrowedBooks > 0) borrowedBooks--; }

    public void displayInfo() {
        System.out.println("Member : " + name);
        System.out.println("Borrowed Books : " + borrowedBooks);
    }
}
