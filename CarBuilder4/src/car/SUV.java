package car;

import engine.Engine;

public class SUV extends Car {

    public SUV(Engine engine) {
        super(engine);
    }

    @Override
    public void drive() {
        System.out.println("SUV drives through rough terrain.");
        engine.start();
    }

    @Override
    public void refuel() {
        System.out.println("Refueling the SUV");
        engine.stop();
    }
}
