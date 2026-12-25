package workshop;

public class q7 {

    public static void main(String[] args) {

        try {
            int[] numbers = {10, 20, 30};

            int result = numbers[5] / 0;

            System.out.println(result);

        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception occurred!");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out Of Bounds Exception occurred!");

        } catch (Exception e) {
            System.out.println("Some other exception occurred!");
        }
    }
}
