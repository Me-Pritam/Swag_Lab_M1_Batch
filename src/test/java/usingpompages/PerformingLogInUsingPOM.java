package usingpompages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pompackage.LogInPagePOM;

import java.time.Duration;

public class PerformingLogInUsingPOM
{


    public static void main(String[] args) {

        try
        {
          WebDriver driver = new ChromeDriver();

          driver.manage().window().maximize();

          driver.get("https://www.saucedemo.com/");

          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            LogInPagePOM login = new LogInPagePOM(driver);

            login.performLogIn("standard_user","secret_sauce");
        }
        catch (Exception e) {
            e.printStackTrace();
        }

    }

}
