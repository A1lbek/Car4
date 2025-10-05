package car;

import engine.Engine;

public class SportsCar extends Car {

    public SportsCar(Engine engine) {
        super(engine);
    }

    @Override
    public void drive() {
        System.out.println("SportsCar zooms on the road!");
        engine.start();
    }

    @Override
    public void refuel() {
        System.out.println("Refueling the sports car");
        engine.stop();
    }
}
