package workshop;

class Person {
    void displayInfo() {
        System.out.println("I am a Person.");
    }
}

class Employee extends Person {
    void displayRole() {
        System.out.println("I am an Employee.");
    }
}

class Manager extends Employee {
    void displayDepartment() {
        System.out.println("Department: Management.");
    }
}

public class q2 {
    public static void main(String[] args) {

        Manager manager = new Manager();

        manager.displayInfo();
        manager.displayRole();
        manager.displayDepartment();
    }
}
