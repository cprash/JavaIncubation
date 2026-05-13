package HomeTasks.Factory;

public class IEDriver implements Driver{
    @Override
    public void initializeDriver() {
        System.out.println("Initializing IE Driver...");
    }
}
