package workshop;

abstract class ApplianceQ8 {

    void turnOn() {
        System.out.println("Appliance is turned on.");
    }

    abstract void operate();
}

class WashingMachineQ8 extends ApplianceQ8 {

    @Override
    void operate() {
        System.out.println("Washing machine is washing clothes.");
    }
}

public class q8 {
    public static void main(String[] args) {

        WashingMachineQ8 wm = new WashingMachineQ8();

        wm.turnOn();
        wm.operate();
    }
}
