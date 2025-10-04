package bridgepattern.car;

import bridgepattern.engine.Engine;

public class Sedan extends Car {

    public Sedan(Engine engine) {
        super(engine);
    }

    @Override
    public void drive() {
        System.out.println("Driving a Sedan...");
        engine.start();
    }
}
