package workshop;

import java.util.Scanner;

class NegativeNumberException extends Exception {

    public NegativeNumberException(String message) {
        super(message);
    }
}

public class q6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        try {
            if (number < 0) {
                throw new NegativeNumberException("Negative numbers are not allowed!");
            }

            System.out.println("Number: " + number);

        } catch (NegativeNumberException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
