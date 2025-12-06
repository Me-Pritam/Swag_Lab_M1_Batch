package baseclassPackage;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import pompackage.LogInPagePOM;
import utilityPackage.ActionUtility;
import utilityPackage.WebDriverUtility;

import java.time.Duration;

public class ParallelLogInBaseClass {

    public WebDriverUtility wdu;
    public ActionUtility au;
    public LogInPagePOM login;
    public WebDriver driver;

    @BeforeMethod
    public void loadBrowser() {

        wdu = new WebDriverUtility();
        wdu.openBrowser("chrome");
        wdu.openUrl("https://www.saucedemo.com/");
        wdu.waitForElementToLoad(10);

        driver = wdu.getDriver();

        au = new ActionUtility(driver);
        login = new LogInPagePOM(driver);
    }

    @AfterMethod
    public void stopBrowser() {
        wdu.closeBrowser();
    }
}

