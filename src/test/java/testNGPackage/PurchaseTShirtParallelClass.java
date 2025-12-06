package testNGPackage;

import baseclassPackage.ParallelPurchaseItemBaseClass;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class PurchaseTShirtParallelClass extends ParallelPurchaseItemBaseClass
{
    @Test
    public void checkLogInDone()
    {
        Assert.assertEquals(wdu.getDriver().getCurrentUrl(),"https://www.saucedemo.com/inventory.html","LogIn is unsuccessful");
        Reporter.log("LogIn is successful",true);
    }

    @Test
    public void addTShirtToCart()
    {
        au.clickInElement(inventory().getBoltTShirtAddToCartButton());
        au.clickInElement(inventory().getCartIcon());
    }

    @Test
    public void checkInCart()
    {
        String actualProductName = wdu.getDriver().findElement(By.xpath("//div[@data-test='inventory-item-name']")).getText();
        Assert.assertEquals(actualProductName,"Sauce Labs Bolt T-Shirt","Product is different it is not the TShirt");
        Reporter.log("The Product is same and it is TShirt",true);

        au.clickInElement(cart().getCheckOutButton());
    }

    @Test
    public void fillDetails()
    {
        au.writeInInputField(checkOut1().getFirstNameField(),fName);
        au.writeInInputField(checkOut1().getLastNameField(),lName);
        au.writeInInputField(checkOut1().getPostalCodeField(),pin);

        au.clickInElement(checkOut1().getContinueButton());
    }

    @Test
    public void finishPurchase()
    {
        Assert.assertTrue(checkOut2().getFinishButton().isDisplayed(),"The Finish Button is not visible");
        Reporter.log("The Finish Button is visible",true);
        au.clickInElement(checkOut2().getFinishButton());
    }
}
