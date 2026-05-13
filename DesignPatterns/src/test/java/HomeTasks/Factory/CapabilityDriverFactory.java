package HomeTasks.Factory;

public class CapabilityDriverFactory implements BaseDriverFactory{
    String browser=null;

    public CapabilityDriverFactory(String browser) {
        this.browser = browser;
    }

    @Override
    public Driver getDriver() {
        Driver driver=null;
        if(browser.equalsIgnoreCase("chrome"))
            driver=new ChromeDriverWithCaps();
        else if (browser.equalsIgnoreCase("firefox"))
            driver=new FirefoxDriverWithCaps();
        else if (browser.equalsIgnoreCase("IE"))
            driver=new IEDriverWithCaps();

        return driver;
    }
}
