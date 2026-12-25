package workshop;

public class q14 {

    public static void main(String[] args) {

        try {
            int[] numbers = {10, 20, 30};
            int result = numbers[5] / 0;

            System.out.println(result);

        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception occurred: " + e);
        }
    }
}
