package testNGPackage;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import pompackage.LogInPagePOM;
import utilityPackage.WebDriverUtility;

public class PerformingNegativeLogInUsingAssertions
{
    WebDriver driver;

    @Test
    public void openBrowser()
    {
        WebDriverUtility wdu = new WebDriverUtility();

        wdu.openBrowser("chrome");
        wdu.maximizeBrowser();
        wdu.openUrl("https://www.saucedemo.com/");
        wdu.waitForElementLoad(10);
        driver = wdu.getDriver();

        Assert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/","The LogIn Page is not opened");
        Reporter.log("The LogIn Page is opened",true);
    }

    @Test(dependsOnMethods = "openBrowser")
    public void performLogIn()
    {
        LogInPagePOM login = new LogInPagePOM(driver);

        login.performLogIn("locked_out_user","secret_sauce");
        Assert.assertNotEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/inventory.html","LogIn Is sucessful with Wrong User Data");
        Reporter.log("The LogIn Is Unsuccessful using Wrong UserData",true);
    }
}
