package Practice.SandwichDecoratorPattern;

public class ChickenDecorator extends SandwichDecorator{
    public ChickenDecorator(Sandwich sandwich) {
        super(sandwich);
    }

    public String make(){
        return customSandwich.make() + addDressing();

    }

    private String addDressing() {
        return " Chicken";
    }
}
