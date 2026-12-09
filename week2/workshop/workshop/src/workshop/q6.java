package workshop;

class VehicleQ6 {
    void start() {
        System.out.println("Vehicle started.");
    }
}

class CarQ6 extends VehicleQ6 {

    @Override
    void start() {
        super.start();
        System.out.println("Car started.");
    }
}

public class q6 {
    public static void main(String[] args) {

        CarQ6 car = new CarQ6();

        car.start();
    }
}
