package abstra;

public class demo {
    public static void main(String[] args) {

        Car car = new ElectricCar();
        car.start();
        car.accelerate();
        car.brake();

    }
}

abstract class Car {
    void start() {
        System.out.println("Car is starting");
    }

    abstract void accelerate();

    abstract void brake();
}

class FuelCar extends Car {

    @Override
    void accelerate() {
        System.out.println("Fuel car is accelerating at 20 km/h");
    }

    @Override
    void brake() {
        System.out.println("Fuel car is stopping");
    }
}

class ElectricCar extends Car {

    @Override
    void accelerate() {
        System.out.println("Electric car is accelerating at 30 km/h");
    }

    @Override
    void brake() {
        System.out.println("Electric car is stopping");
    }
}