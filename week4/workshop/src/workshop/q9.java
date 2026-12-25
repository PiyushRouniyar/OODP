package workshop;

public class q9 {

    public static void main(String[] args) {

        int age = 15;

        try {
            if (age < 18) {
                throw new IllegalArgumentException("Invalid age! Must be 18 or above.");
            }

            System.out.println("Valid age.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
