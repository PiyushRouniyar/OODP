package workshop;

import java.io.FileReader;
import java.io.IOException;

public class q5 {

    public static void main(String[] args) {

        try {
            FileReader file = new FileReader("sample.txt");
            file.close();
        } catch (IOException e) {
            System.out.println("Checked Exception: " + e);
        }

        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Unchecked Exception: " + e);
        }
    }
}
