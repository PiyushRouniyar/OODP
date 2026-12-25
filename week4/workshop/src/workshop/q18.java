package workshop;

public class q18 {

    public static void main(String[] args) {

        int age = 16;

        try {
            if (age < 18) {
                throw new InvalidAgeException("Age must be 18 or above!");
            }

            System.out.println("Valid age.");

            System.out.println(e.getMessage());
        }
    }
}
