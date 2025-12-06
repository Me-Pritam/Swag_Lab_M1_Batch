package testNGPackage;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pompackage.InventoryPagePOM;
import pompackage.LogInPagePOM;
import utilityPackage.ActionUtility;
import utilityPackage.WebDriverUtility;

public class CrossBrowserExecutionClass
{
    WebDriverUtility wdu ;

    @Parameters("browser")
    @Test
    public void openDesiredBrowserAndItemtoCart(String browser)
    {
        wdu = new WebDriverUtility();
        wdu.openBrowser(browser);
        wdu.openUrl("https://www.saucedemo.com/");
        wdu.waitForElementToLoad(10);

        LogInPagePOM login = new LogInPagePOM(wdu.getDriver());
        login.performLogIn("standard_user","secret_sauce");

        InventoryPagePOM inventory = new InventoryPagePOM(wdu.getDriver());
        ActionUtility au = new ActionUtility(wdu.getDriver());

        au.clickInElement(inventory.getBackPackAddToCartButton());
        au.clickInElement(inventory.getCartIcon());
    }


}
