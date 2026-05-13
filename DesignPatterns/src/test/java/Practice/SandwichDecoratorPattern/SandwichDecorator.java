package Practice.SandwichDecoratorPattern;

public class SandwichDecorator implements Sandwich {

    Sandwich customSandwich;

    public SandwichDecorator(Sandwich sandwich) {
        this.customSandwich = sandwich;
    }

    @Override
    public String make() {
        return customSandwich.make();
    }
}
