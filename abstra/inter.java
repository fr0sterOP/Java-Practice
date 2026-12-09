package abstra;

public class inter {
    public static void main(String[] args) {
        Car1 car = new ElectricCar1();
        car.start();
        car.accelerate();
        car.brake();
    }
}

interface Car1 {
    void start();

    void accelerate();

    void brake();
}

class FuelCar1 implements Car1 {

    // public access modifier is required here because the method in the interface
    // is public
    @Override
    public void start() {
        System.out.println("Fuel car is starting");
    }

    @Override
    public void accelerate() {
        System.out.println("Fuel car is accelerating at 20 km/h");
    }

    @Override
    public void brake() {
        System.out.println("Fuel car is stopping");
    }
}

class ElectricCar1 implements Car1 {

    @Override
    public void start() {
        System.out.println("Electric car is starting");
    }

    @Override
    public void accelerate() {
        System.out.println("Electric car is accelerating at 30 km/h");
    }

    @Override
    public void brake() {
        System.out.println("Electric car is stopping");
    }
}