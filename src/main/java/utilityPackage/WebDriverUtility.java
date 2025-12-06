package utilityPackage;

import org.openqa.selenium.InvalidArgumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class WebDriverUtility {

    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public  WebDriver getDriver() {
        return tlDriver.get();
    }

    public void openBrowser(String browser) {



        switch (browser.toLowerCase()) {

            case "chrome":
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--guest");
               // options.addArguments("--headless");
                tlDriver.set(new ChromeDriver(options));
                break;

            case "firefox":
                tlDriver.set(new FirefoxDriver());
                break;

            case "edge":
                System.setProperty("webdriver.edge.driver","./edgedriver/msedgedriver.exe");
                tlDriver.set(new EdgeDriver());
                break;

            default:
                throw new InvalidArgumentException("Invalid browser");
        }

    }

    public void openUrl(String url)
    {
        getDriver().get(url);
    }

    public void waitForElementToLoad(int num)
    {
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(num));
    }




    public void closeBrowser() {
        getDriver().quit();
        tlDriver.remove();
    }
}
