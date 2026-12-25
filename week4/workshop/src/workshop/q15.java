package workshop;

import java.io.IOException;

public class q15 {

    public static void main(String[] args) {

        try {
            method1();
        } catch (IOException e) {
            System.out.println("Exception handled in main: " + e.getMessage());
        }
    }

    public static void method1() throws IOException {
        method2();
    }

    public static void method2() throws IOException {
        throw new IOException("File operation failed!");
    }
}
