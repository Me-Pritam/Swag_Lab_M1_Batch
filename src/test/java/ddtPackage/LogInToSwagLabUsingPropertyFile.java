package ddtPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.InvalidArgumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class LogInToSwagLabUsingPropertyFile
{
    public static String browser;
    public static String url;
    public static String user;
    public static String password;

    public static WebDriver driver ;

    public static void main(String[] args) {

        try
        {
            FileInputStream fis = new FileInputStream("./src/test/resources/CommonDataFolder/SwagLabsProperties.properties");

            Properties property = new Properties();

            property.load(fis);

            browser = property.getProperty("browser");
            url = property.getProperty("url");
            user = property.getProperty("user");
            password = property.getProperty("password");

            switch (browser.toLowerCase())
            {
                case "chrome":
                    driver = new ChromeDriver();
                    break;
                case "edge":
                    System.setProperty("webdriver.edge.driver","./edgedriver/msedgedriver.exe");
                    driver = new EdgeDriver();
                    break;
                case "firefox":
                    driver = new FirefoxDriver();
                    break;
                default: throw  new InvalidArgumentException("Invalid browsername");

            }

            driver.manage().window().maximize();

            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

            driver.get(url);

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            driver.findElement(By.xpath("//input[@id='user-name']"))
                    .sendKeys(user);

            driver.findElement(By.xpath("//input[@id='password']"))
                    .sendKeys(password);

            driver.findElement(By.xpath("//input[@id='login-button']"))
                    .click();


            String desiredProduct = driver.findElement(By.xpath("//a[@id='item_4_title_link']/child::div"))
                    .getText();

            property.setProperty("desiredProduct",desiredProduct);

            FileOutputStream fos = new FileOutputStream("./src/test/resources/CommonDataFolder/SwagLabsProperties.properties");

            property.store(fos,"Updated By Pritam");

            fos.close();



        }
        catch (FileNotFoundException e)
        {
            e.printStackTrace();
        }
        catch (IOException e) {
            e.printStackTrace();
        }

    }
}
