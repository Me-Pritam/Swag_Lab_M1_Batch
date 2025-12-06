package usinggenericutilites;

import pompackage.*;
import utilityPackage.ActionUtility;
import utilityPackage.PropertyFileUtility;
import utilityPackage.WebDriverUtility;

public class LogIn_Using_Utility_POM
{
    public static PropertyFileUtility pfu;
    public static WebDriverUtility wdu;
    public static ActionUtility au;

    public static LogInPagePOM login;
    public static InventoryPagePOM inventory;
    public static CartPagePOM cart;
    public static CheckOutStepOnePagePOM checkOutOne;
    public static CheckOutStepTwoPagePOM checkOutTwo;

    public static String browser;
    public static String url;
    public static String user;
    public static String password;

    public static void main(String[] args)  {
        try
        {
            pfu = new PropertyFileUtility();
            browser = pfu.getData("browser");
            url = pfu.getData("url");
            user = pfu.getData("user");
            password = pfu.getData("password");

            wdu = new WebDriverUtility();
            wdu.openBrowser(browser);
            wdu.maximizeBrowser();
            wdu.openUrl(url);
            wdu.waitForElementLoad(10);

            au = new ActionUtility(wdu.getDriver());

            login = new LogInPagePOM(wdu.getDriver());
            login.performLogIn(user,password);

            inventory = new InventoryPagePOM(wdu.getDriver());
            au.clickInElement(inventory.getBackPackAddToCartButton());
            au.clickInElement(inventory.getCartIcon());

            cart = new CartPagePOM(wdu.getDriver());
            au.clickInElement(cart.getCheckOutButton());

            checkOutOne = new CheckOutStepOnePagePOM(wdu.getDriver());
            au.writeInInputField(checkOutOne.getFirstNameField(),"FName");
            au.writeInInputField(checkOutOne.getLastNameField(),"LName");
            au.writeInInputField(checkOutOne.getPostalCodeField(),"500006");
            au.clickInElement(checkOutOne.getContinueButton());

            checkOutTwo = new CheckOutStepTwoPagePOM(wdu.getDriver());

            au.clickInElement(checkOutTwo.getFinishButton());
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
