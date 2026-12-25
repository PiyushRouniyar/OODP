package workshop;

class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}

class InvalidNameException extends Exception {
    public InvalidNameException(String message) {
        super(message);
    }
}

public class q23 {

    public static void main(String[] args) {

        try {
            checkName("");
            checkMarks(120);

        } catch (InvalidNameException | InvalidMarksException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void checkName(String name) throws InvalidNameException {
        if (name.isEmpty()) {
            throw new InvalidNameException("Name cannot be empty!");
        }
    }

    public static void checkMarks(int marks) throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks must be between 0 and 100!");
        }
    }
}
