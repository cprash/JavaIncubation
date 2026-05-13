package Practice.DuckStrategyPattern;

public class ToyQuack implements QuackBehavior {

    @Override
    public void quack() {
        System.out.println("Toy Quack");
    }
}
