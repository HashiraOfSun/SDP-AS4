package bridgepattern;

import bridgepattern.engine.*;
import bridgepattern.car.*;

public class Main {
    public static void main(String[] args) {
        Engine petrol = new PetrolEngine();
        Engine electric = new ElectricEngine();

        Car sedan = new Sedan(petrol);
        Car suv = new SUV(electric);

        sedan.drive();
        System.out.println();
        suv.drive();
    }
}
