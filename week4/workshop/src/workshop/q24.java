package workshop;

public class q24 {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30};

        try {
            System.out.println("First number: " + numbers[0]);
            System.out.println("Invalid number: " + numbers[5]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array position!");

        }

        System.out.println("Program continues normally.");
    }
}
