import car.*;
import engine.*;

public class Main {
    public static void main(String[] args) {
        Engine electric = new ElectricEngine();
        Engine diesel = new DieselEngine();

        Car tesla = new SportsCar(electric);
        Car toyota = new SUV(diesel);

        tesla.drive();
        tesla.refuel();

        System.out.println();

        toyota.drive();
        toyota.refuel();
    }
}
