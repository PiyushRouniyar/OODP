package workshop;

interface SwimmableQ10 {
    void swim();
}

interface FlyableQ10 {
    void fly();
}

class DuckQ10 implements SwimmableQ10, FlyableQ10 {

    @Override
    public void swim() {
        System.out.println("Duck is swimming.");
    }

    @Override
    public void fly() {
        System.out.println("Duck is flying.");
    }
}

public class q10 {
    public static void main(String[] args) {

        DuckQ10 duck = new DuckQ10();

        duck.swim();
        duck.fly();
    }
}
