public class Book {
    private String title;
    private String author;
    private int stock;

    public Book(String title, String author, int stock) {
        this.title = title;
        this.author = author;
        this.stock = stock;
    }

    public String getTitle() { return title; }
    public int getStock() { return stock; }
    public void addStock(int amount) { stock += amount; }

    public boolean borrowBook() {
        if (stock > 0) {
            stock--;
            return true;
        }
        return false;
    }

    // Rename Method: show() → displayInfo()
    public void displayInfo() {
        System.out.println("Title : " + title);
        System.out.println("Author : " + author);
        System.out.println("Stock : " + stock);
    }
}
