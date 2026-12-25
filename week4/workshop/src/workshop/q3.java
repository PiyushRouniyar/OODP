package workshop;

import java.io.IOException;

public class q3 {

    public static void main(String[] args) {

        try {
            throw new IOException("File error");
        } catch (IOException e) {
            System.out.println("Checked Exception: " + e);
        }

        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Unchecked Exception: " + e);
        }

        try {
            recursiveMethod();
        } catch (StackOverflowError e) {
            System.out.println("Error: " + e);
        }
    }

    public static void recursiveMethod() {
        recursiveMethod();
    }
}
