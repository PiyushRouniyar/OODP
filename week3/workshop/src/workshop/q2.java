package workshop;

final class Name {

    private final String firstName;
    private final String lastName;

    public Name(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}

public class q2 {

    public static void main(String[] args) {

        Name name = new Name("Piyush", "Rouniyar");

        System.out.println("First Name: " + name.getFirstName());
        System.out.println("Last Name: " + name.getLastName());
        System.out.println("Full Name: " + name.getFullName());
    }
}
