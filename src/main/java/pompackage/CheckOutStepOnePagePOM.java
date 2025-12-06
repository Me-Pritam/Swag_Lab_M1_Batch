package pompackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutStepOnePagePOM
{
    @FindAll({@FindBy(name = "firstName"),@FindBy(css = "input[placeholder='First Name']")})
    private WebElement firstNameField;

    @FindAll({@FindBy(id = "last-name"),@FindBy(name = "lastName")})
    private WebElement lastNameField;

    @FindAll({@FindBy(xpath = "//input[@placeholder='Zip/Postal Code']"),@FindBy(xpath = "//input[@name='postalCode']")})
    private WebElement postalCodeField;

    @FindAll({@FindBy(name = "continue"),@FindBy(id = "continue")})
    private WebElement continueButton;

    public CheckOutStepOnePagePOM(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public WebElement getFirstNameField() {
        return firstNameField;
    }

    public WebElement getLastNameField() {
        return lastNameField;
    }

    public WebElement getPostalCodeField() {
        return postalCodeField;
    }

    public WebElement getContinueButton() {
        return continueButton;
    }
}
