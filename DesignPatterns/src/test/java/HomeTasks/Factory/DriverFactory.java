package HomeTasks.Factory;

public class DriverFactory {
    String browser=null;

    public DriverFactory(String browser) {
        this.browser = browser;
    }

    public Driver getDriver(){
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
