package HomeTasks.Factory;

public class ChromeDriverWithCaps implements Driver{
    @Override
    public void initializeDriver() {
        System.out.println("Initializing Chrome Driver with capabilities...");
    }
}
