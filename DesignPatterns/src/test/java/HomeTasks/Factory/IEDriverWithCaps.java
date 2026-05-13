package HomeTasks.Factory;

public class IEDriverWithCaps implements Driver{
    @Override
    public void initializeDriver() {
        System.out.println("Initializing IE Driver With Capabilities...");
    }
}
