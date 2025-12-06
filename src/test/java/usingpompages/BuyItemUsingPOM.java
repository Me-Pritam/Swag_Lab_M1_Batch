package usingpompages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import pompackage.*;

import java.time.Duration;

public class BuyItemUsingPOM
{
    public static void main(String[] args) {

        try
        {
            WebDriver driver = new FirefoxDriver();

            driver.manage().window().maximize();

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            driver.get("https://www.saucedemo.com/");

            LogInPagePOM login = new LogInPagePOM(driver);

            login.performLogIn("standard_user","secret_sauce");

            InventoryPagePOM inventory = new InventoryPagePOM(driver);

            inventory.getBackPackAddToCartButton().click();

            inventory.getCartIcon().click();

            CartPagePOM cart = new CartPagePOM(driver);

            cart.getCheckOutButton().click();

            CheckOutStepOnePagePOM checkoutOne = new CheckOutStepOnePagePOM(driver);

            checkoutOne.getFirstNameField().sendKeys("FirstName");

            checkoutOne.getLastNameField().sendKeys("SecondName");

            checkoutOne.getPostalCodeField().sendKeys("500006");

            checkoutOne.getContinueButton().click();

            CheckOutStepTwoPagePOM checkoutTwo = new CheckOutStepTwoPagePOM(driver);

            checkoutTwo.getFinishButton().click();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
