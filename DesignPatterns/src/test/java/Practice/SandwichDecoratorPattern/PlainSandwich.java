package Practice.SandwichDecoratorPattern;

public class PlainSandwich implements Sandwich{
    @Override
    public String make() {
        return "Simple Sandwich - Bread ";
    }
}
