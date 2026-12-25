package workshop;

public class q12 {

    public static void main(String[] args) {

        System.out.println("Returned value: " + test());

    }

    public static int test() {

        try {
            return 10;

        } catch (Exception e) {
            return 0;

        } finally {
            System.out.println("Finally block executed.");
        }
    }
}
