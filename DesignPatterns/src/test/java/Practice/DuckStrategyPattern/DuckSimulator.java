package Practice.DuckStrategyPattern;

public class DuckSimulator {
    public static void main(String[] args) {
        Duck customDuck = new IndianDuck();

        customDuck.performFly();
        customDuck.performQuack();

    }
}
