package car;

import engine.Engine;

public abstract class Car {
    protected Engine engine;

    protected Car(Engine engine) {
        this.engine = engine;
    }

    public abstract void drive();
    public abstract void refuel();
}
