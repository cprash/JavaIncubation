package Practice.DuckStrategyPattern;

public class FlyWithWings implements FlyBehavior {

    @Override
    public void fly() {
        System.out.println("Flies High");
    }
}
