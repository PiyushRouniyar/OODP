package workshop;

public class q1 {

    public static void main(String[] args) {

        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Exception occurred: " + e);
        }

        try {
            recursiveMethod();
        } catch (StackOverflowError e) {
            System.out.println("Error occurred: StackOverflowError");
        }
    }

    public static void recursiveMethod() {
        recursiveMethod();
    }
}
