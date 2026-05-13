package Practice.SandwichDecoratorPattern;

public class TestDecoratorPattern {
    public static void main(String[] args) {
        Sandwich sandwich=new DressingDecorator(new ChickenDecorator(new PlainSandwich()));

        String make = sandwich.make();
        System.out.println(make);
    }
}
