package engine;

public class DieselEngine implements Engine {
    @Override
    public void start() {
        System.out.println("Diesel engine roars to life.");
    }

    @Override
    public void stop() {
        System.out.println("Diesel engine shuts down with a rumble.");
    }
}
