package bridgepattern.engine;

public class ElectricEngine implements Engine {

    @Override
    public void start() {
        System.out.println("Electric engine started. Silent and smooth!");
    }
}
