package week1;
class Book {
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
        return "Book Title: " + title +
               ", Author: " + author +
               ", Year: " + year;
    }
}
public class q11 {

    public static void main(String[] args) {

        Book book = new Book("Java Programming", "Ryan Gosling", 2024);

        System.out.println(book);

    }

}
