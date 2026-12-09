package workshop;

interface RunnableQ9 {
    void run();
}

class CarQ9 implements RunnableQ9 {

    @Override
    public void run() {
        System.out.println("Car is running.");
    }
}

public class q9 {
    public static void main(String[] args) {

        CarQ9 car = new CarQ9();

        car.run();
    }
}
