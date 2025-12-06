package pompackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InventoryPagePOM
{
    @FindBy(xpath = "//button[@id='add-to-cart-sauce-labs-backpack']")
    private WebElement backPackAddToCartButton;

    @FindBy(xpath = "//button[@id='add-to-cart-sauce-labs-bolt-t-shirt']")
    private WebElement boltTShirtAddToCartButton;

    @FindBy(xpath = "//a[@data-test='shopping-cart-link']")
    private WebElement cartIcon;

    @FindBy(xpath = "//button[@id='react-burger-menu-btn']")
    private WebElement hamburgerMenuIcon;

    @FindBy(xpath = "//a[text()='All Items']")
    private WebElement allItemLink;

    @FindBy(xpath = "//a[text()='About']")
    private WebElement aboutLink;

    @FindBy(xpath = "//a[text()='Logout']")
    private WebElement logOutLink;

    @FindBy(xpath = "//a[text()='Reset App State']")
    private WebElement resetAppLink;

    public InventoryPagePOM(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }


    public WebElement getCartIcon() {
        return cartIcon;
    }

    public WebElement getBackPackAddToCartButton() {
        return backPackAddToCartButton;
    }

    public WebElement getHamburgerMenuIcon() {
        return hamburgerMenuIcon;
    }

    public WebElement getAllItemLink() {
        return allItemLink;
    }

    public WebElement getAboutLink() {
        return aboutLink;
    }

    public WebElement getLogOutLink() {
        return logOutLink;
    }

    public WebElement getResetAppLink() {
        return resetAppLink;
    }

    public WebElement getBoltTShirtAddToCartButton()
    {
        return boltTShirtAddToCartButton;
    }
}
