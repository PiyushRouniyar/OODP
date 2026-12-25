package workshop;

class InvalidNumberException extends Exception {

    public InvalidNumberException(String message) {
        super(message);
    }
}

public class q17 {

    public static void main(String[] args) {

        try {
            checkNumber(-5);
        } catch (InvalidNumberException e) {
            System.out.println("Checked Exception: " + e.getMessage());
        }

        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Unchecked Exception: " + e.getMessage());
        }
    }

    public static void checkNumber(int number) throws InvalidNumberException {

        if (number < 0) {
            throw new InvalidNumberException("Number cannot be negative!");
        }

        System.out.println("Valid number: " + number);
    }
}
