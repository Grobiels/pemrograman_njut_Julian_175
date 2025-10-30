public class Transaction {
    private Member member;
    private Book book;

    public Transaction(Member member, Book book) {
        this.member = member;
        this.book = book;
    }

    public void printTransaction() {
        System.out.println(member.getName() + " borrowed " + book.getTitle());
    }
}
