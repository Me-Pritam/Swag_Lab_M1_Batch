package testNGPackage;

import baseclassPackage.AddItemToCartBaseClass;
import org.testng.annotations.Test;

public class AddingItemUsingBaseClass extends AddItemToCartBaseClass
{
    @Test
    public void addItemToCart()
    {
        au.clickInElement(inventory.getBackPackAddToCartButton());
        au.clickInElement(inventory.getCartIcon());

        au.clickInElement(cart.getCheckOutButton());

        au.writeInInputField(checkeOutOne.getFirstNameField(),fName);
        au.writeInInputField(checkeOutOne.getLastNameField(),lName);
        au.writeInInputField(checkeOutOne.getPostalCodeField(),pin);
        au.clickInElement(checkeOutOne.getContinueButton());


    }
}
