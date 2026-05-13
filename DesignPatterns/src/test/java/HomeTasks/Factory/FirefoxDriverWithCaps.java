package HomeTasks.Factory;

public class FirefoxDriverWithCaps implements Driver{
    @Override
    public void initializeDriver() {
        System.out.println("Initializing Firefox Driver with Capabilities...");
    }
}
