package baseclassPackage;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import pompackage.*;
import utilityPackage.ActionUtility;
import utilityPackage.PropertyFileUtility;
import utilityPackage.WebDriverUtility;

public class AddItemToCartBaseClass
{
    public String browser;
    public String url;
    public String user;
    public String password;
    public String fName;
    public String lName;
    public String pin;

    public PropertyFileUtility pfu ;
    public WebDriverUtility wdu;
    public  ActionUtility au;

    public WebDriver driver;

    public LogInPagePOM login;
    public InventoryPagePOM inventory;
    public CartPagePOM cart;
    public CheckOutStepOnePagePOM checkeOutOne;
    public CheckOutStepTwoPagePOM checkOutTwo;

    @BeforeSuite
    public void readData() throws Exception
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

    @BeforeTest
    public void openBrowser()
    {
        wdu = new WebDriverUtility();

        wdu.openBrowser(browser);
        //wdu.maximizeBrowser();
        wdu.openUrl(url);
        //wdu.waitForElementLoad(10);

        driver = wdu.getDriver();
    }

    @BeforeClass
    public void loadAllPages()
    {
        login = new LogInPagePOM(driver);
        inventory = new InventoryPagePOM(driver);
        cart = new CartPagePOM(driver);
        checkeOutOne = new CheckOutStepOnePagePOM(driver);
        checkOutTwo = new CheckOutStepTwoPagePOM(driver);

        au = new ActionUtility(driver);


    }




}
