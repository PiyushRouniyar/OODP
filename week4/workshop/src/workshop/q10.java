package workshop;

import java.io.FileReader;
import java.io.IOException;

public class q10 {

    public static void main(String[] args) {

        try {
            readFile();
        } catch (IOException e) {
            System.out.println("Exception handled: " + e.getMessage());
        }
    }

    public static void readFile() throws IOException {
        FileReader file = new FileReader("sample.txt");
        file.close();
    }
}
