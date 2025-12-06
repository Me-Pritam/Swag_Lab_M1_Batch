package baseclassPackage;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import pompackage.CartPagePOM;
import pompackage.CheckOutStepOnePagePOM;
import pompackage.CheckOutStepTwoPagePOM;
import pompackage.InventoryPagePOM;
import pompackage.LogInPagePOM;
import utilityPackage.ActionUtility;
import utilityPackage.PropertyFileUtility;
import utilityPackage.WebDriverUtility;

public class ParallelPurchaseItemBaseClass
{
    public static String browser;
    public static String password;
    public static String url;
    public static String user;
    public static String fName;
    public static String lName;
    public static String pin;



    public  LogInPagePOM login()
    {
        return new LogInPagePOM(wdu.getDriver());
    }
    public  InventoryPagePOM inventory()
    {
        return new InventoryPagePOM(wdu.getDriver());
    }
    public  CartPagePOM cart()
    {
        return new CartPagePOM(wdu.getDriver());
    }
    public  CheckOutStepOnePagePOM checkOut1()
    {
        return new CheckOutStepOnePagePOM(wdu.getDriver());
    }
    public  CheckOutStepTwoPagePOM checkOut2()
    {
        return new CheckOutStepTwoPagePOM(wdu.getDriver());
    }

    public WebDriverUtility wdu;
    public ActionUtility au;
    public PropertyFileUtility pfu;

    @BeforeSuite
    public void loadData() throws Exception
    {
        pfu = new PropertyFileUtility();

        browser = pfu.getData("browser");
        url = pfu.getData("url");
        user = pfu.getData("user");
        password = pfu.getData("password");
        fName = pfu.getData("fName");
        lName = pfu.getData("lName");
        pin = pfu.getData("pin");



    }

    @BeforeClass
    public void performLogIn()
    {
        wdu = new WebDriverUtility();
        wdu.openBrowser(browser);
        wdu.openUrl(url);
        wdu.waitForElementToLoad(10);



        au = new ActionUtility(wdu.getDriver());

        login().performLogIn(user,password);
    }

}
