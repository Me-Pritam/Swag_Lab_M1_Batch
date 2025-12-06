package pompackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LogInPagePOM
{
    By userFieldAddress = By.xpath("//input[@id='user-name']");
    By passwordFiledAddress = By.xpath("//input[@id='password']");
    By logInButtonAddress = By.xpath("//input[@id='login-button']");

    public WebDriver driver;

    public LogInPagePOM(WebDriver driver)
    {
        this.driver = driver;
    }

    public WebElement getPasswordFiled() {
        return driver.findElement(passwordFiledAddress);
    }

    public WebElement getUserField() {
        return driver.findElement(userFieldAddress);
    }

    public WebElement getLogInButton() {
        return driver.findElement(logInButtonAddress);
    }

    public WebDriver getDriver() {
        return driver;
    }

    public void performLogIn(String username, String password)
   {
       driver.findElement(userFieldAddress).sendKeys(username);
       driver.findElement(passwordFiledAddress).sendKeys(password);
       driver.findElement(logInButtonAddress).click();
   }

}
