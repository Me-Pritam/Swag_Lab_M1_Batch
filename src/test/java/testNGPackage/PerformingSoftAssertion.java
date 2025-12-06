package testNGPackage;

import baseclassPackage.AddItemToCartBaseClass;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class PerformingSoftAssertion extends AddItemToCartBaseClass
{
    WebDriver driver;

    @Test
    public void checkLogInPage()
    {
        SoftAssert sAssert = new SoftAssert();

        driver = wdu.getDriver();

        sAssert.assertTrue(login.getUserField().isDisplayed(),"The UserNameField is not displayed");
        Reporter.log("The UserNAmeField is displayed",true);
        au.writeInInputField(login.getUserField(), user);

        sAssert.assertTrue(login.getPasswordFiled().isDisplayed(),"The PasswordField is not displayed");
        Reporter.log("The PasswordField is displayed",true);
        au.writeInInputField(login.getPasswordFiled(),password);

        sAssert.assertTrue(login.getLogInButton().isEnabled(),"The LogIn Button is not enabled");
        Reporter.log("The LogIn Button is Enabled",true);
        au.clickInElement(login.getLogInButton());

        sAssert.assertAll();

    }

    @Test(dependsOnMethods = "checkLogInPage")
    public void checkItemInSideMenuBar()
    {
        SoftAssert sAssert = new SoftAssert();

        sAssert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/inventory.html","The Inventory Page Url is not matching");
        Reporter.log("The Inventory Page is loaded",true);

        sAssert.assertTrue(inventory.getHamburgerMenuIcon().isDisplayed(),"The Menu Icon is not displayed");
        Reporter.log("the Menu Icon is displayed",true);
        au.clickInElement(inventory.getHamburgerMenuIcon());

        sAssert.assertEquals(inventory.getAboutLink().isDisplayed(),true,"The About link is not displayed");
        Reporter.log("The About Link is displayed",true);

        sAssert.assertEquals(inventory.getLogOutLink().isDisplayed(),true,"The LogOut link is not displayed");
        Reporter.log("The LogOut Link is displayed",true);

        sAssert.assertEquals(inventory.getResetAppLink().isDisplayed(),true,"The ResetApp link is not displayed");
        Reporter.log("The ResetApp Link is displayed",true);


        sAssert.assertAll();
    }

}
