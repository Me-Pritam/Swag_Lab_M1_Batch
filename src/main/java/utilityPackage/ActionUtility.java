package utilityPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionUtility
{
    public  Actions action;

    public ActionUtility(WebDriver driver)
    {
        action = new Actions(driver);
    }

    public void clickInElement(WebElement element)
    {
        action.click(element).perform();
    }

    public void writeInInputField(WebElement element, String data)
    {
        action.sendKeys(element,data).perform();
    }
}
