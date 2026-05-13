package Practice.DuckStrategyPattern;

public class IndianDuck extends Duck{

    public IndianDuck() {
        flyBehavior=new FlyWithWings();
        quackBehavior=new Quack();
    }

    @Override
    public void display() {
        System.out.println("Display Indian Duck");
    }
}
