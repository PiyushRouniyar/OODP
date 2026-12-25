package workshop;

public class q16 {

    public static void main(String[] args) {

        try {
            divide();
        } catch (ArithmeticException e) {
            System.out.println("Exception handled in main: " + e.getMessage());
        }
    }

    public static void divide() {

        try {
            int result = 10 / 0;

        } catch (ArithmeticException e) {
            System.out.println("Exception caught in divide method.");
            throw e;
        }
    }
}
