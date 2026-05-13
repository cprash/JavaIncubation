package HomeTasks.Factory;

public class ChromeDriver implements Driver{
    @Override
    public void initializeDriver() {
        System.out.println("Initializing Chrome Driver...");
    }
}
