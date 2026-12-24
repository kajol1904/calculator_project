package driverSetup;

import config.ConfigReader;
import config.EnvironmentConfig;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;


import java.time.Duration;

public class DriverFactory {

    //can be private
    public static WebDriver driver;
    public static EnvironmentConfig environmentConfig;

    public static void setup(){
        environmentConfig = ConfigReader.getActiveEnvironment();

        if(environmentConfig.getBrowserName().equalsIgnoreCase("Chrome")){
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--password-store=basic");
            driver = new ChromeDriver(options);
        }

        if(environmentConfig.getBrowserName().equalsIgnoreCase("Firefox")){
            FirefoxOptions options = new FirefoxOptions();
            options.addArguments("--password-store=basic");
            driver = new FirefoxDriver(options);
        }

        if(environmentConfig.getBrowserName().equalsIgnoreCase("Edge")){
            driver = new EdgeDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000));

        System.out.println("Opening the URL : " + environmentConfig.getBaseUrl());
        driver.get(environmentConfig.getBaseUrl());
    }

    //if the driver is private then declared this getter method
    //if river is public then not required
    public static WebDriver getDriver()
    {
        return  driver;
    }
    public static void tearDown(){
        if(driver != null)
        {
            driver.quit();
            driver = null ; //optional not mandatory
        }
    }
}
