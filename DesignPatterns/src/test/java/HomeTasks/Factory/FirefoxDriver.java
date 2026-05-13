package HomeTasks.Factory;

public class FirefoxDriver implements Driver{
    @Override
    public void initializeDriver() {
        System.out.println("Initializing Firefox Driver...");
    }
}
