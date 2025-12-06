package baseclassPackage;

import org.testng.Reporter;
import org.testng.annotations.*;

public class DemoBaseClass
{
    @BeforeSuite
    public void beforeSuite()
    {
        Reporter.log("This is the Before Suite Annotaion",true);
    }

    @BeforeTest
    public void beforeTest()
    {
        Reporter.log("This is the Before Test Annotaion",true);
    }
    @BeforeClass
    public void beforeClass()
    {
        Reporter.log("This is the Before Class Annotaion",true);
    }

    @BeforeMethod
    public void beforeMethod()
    {
        Reporter.log("This is the Before Method Annotaion",true);
    }

    @AfterMethod
    public void afterMethod()
    {
        Reporter.log("This is the After Method Annotaion",true);
    }

    @AfterClass
    public void afterClass()
    {
        Reporter.log("This is the After Class Annotaion",true);
    }

    @AfterTest
    public void afterTest()
    {
        Reporter.log("This is the After Test Annotaion",true);
    }

    @AfterSuite
    public void afterSuite()
    {
        Reporter.log("This is the After Suite Annotaion",true);
    }


}
