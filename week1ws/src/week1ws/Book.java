package week1ws;

public class Book {
    String title;
    String author;
    int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return title + " by " + author + " (" + year + ")";
    }

    public static void main(String[] args) {
        Book book = new Book("The Hobbit", "J.R.R. Tolkien", 1937);
        System.out.println(book);
    }
}