package engine;

public class ElectricEngine implements Engine {
    @Override
    public void start() {
        System.out.println("Electric engine starts silently.");
    }

    @Override
    public void stop() {
        System.out.println("Electric engine stops and regenerates power.");
    }
}
