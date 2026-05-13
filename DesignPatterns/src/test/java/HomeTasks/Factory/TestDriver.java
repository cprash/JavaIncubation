package HomeTasks.Factory;

public class TestDriver {
    public static void main(String[] args) {
        DriverFactory driverFactory = new DriverFactory("firefox");
        Driver driver = driverFactory.getDriver();
        driver.initializeDriver();

        BaseDriverFactory bdFactory1 = new NormalDriverFactory("chrome");
        Driver driver1 = bdFactory1.getDriver();
        driver1.initializeDriver();

        BaseDriverFactory bdFactory2 = new CapabilityDriverFactory("chrome");
        Driver driver2 = bdFactory2.getDriver();
        driver2.initializeDriver();

        BaseDriverFactory bdFactory3 = new NormalDriverFactory("firefox");
        Driver driver3 = bdFactory3.getDriver();
        driver3.initializeDriver();

        BaseDriverFactory bdFactory4 = new CapabilityDriverFactory("firefox");
        Driver driver4 = bdFactory4.getDriver();
        driver4.initializeDriver();

        BaseDriverFactory bdFactory5 = new NormalDriverFactory("ie");
        Driver driver5 = bdFactory5.getDriver();
        driver5.initializeDriver();

        BaseDriverFactory bdFactory6 = new CapabilityDriverFactory("ie");
        Driver driver6 = bdFactory6.getDriver();
        driver6.initializeDriver();
    }
}
