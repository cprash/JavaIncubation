package HomeTasks.Factory;

public class NormalDriverFactory implements BaseDriverFactory{
    String browser=null;

    public NormalDriverFactory(String browser) {
        this.browser = browser;
    }

    @Override
    public Driver getDriver() {
        Driver driver=null;
        if(browser.equalsIgnoreCase("chrome"))
            driver=new ChromeDriver();
        else if (browser.equalsIgnoreCase("firefox"))
            driver=new FirefoxDriver();
        else if (browser.equalsIgnoreCase("IE"))
            driver=new IEDriver();

        return driver;
    }
}
