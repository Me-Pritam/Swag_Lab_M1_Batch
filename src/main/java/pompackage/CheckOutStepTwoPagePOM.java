package pompackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutStepTwoPagePOM
{
    @FindBy(id = "finish")
    private WebElement finishButton;

    public CheckOutStepTwoPagePOM(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public WebElement getFinishButton() {
        return finishButton;
    }
}
