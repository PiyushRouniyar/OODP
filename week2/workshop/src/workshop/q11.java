package workshop;

interface ReadableQ11 {
    void read();
}

interface WritableQ11 {
    void write();
}

class BookQ11 implements ReadableQ11, WritableQ11 {

    @Override
    public void read() {
        System.out.println("Reading the book.");
    }

    @Override
    public void write() {
        System.out.println("Writing in the book.");
    }
}

public class q11 {
    public static void main(String[] args) {

        BookQ11 book = new BookQ11();

        book.read();
        book.write();
    }
}
