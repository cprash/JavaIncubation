package Practice.DuckStrategyPattern;

public class Quack implements QuackBehavior {
    @Override
    public void quack() {
        System.out.println("Real Quack");
    }
}
