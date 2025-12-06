package testNGPackage;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DemoTestClass2
{
    @Test(groups = "SystemGroup")
    public void method4()
    {
        Reporter.log("This is the Method 4 from Demo Class2",true);

    }

    @Test
    public void method5()
    {
        Reporter.log("This is the Method 5 from Demo Class2",true);
    }

    @Test(groups = "IntegrationGroup")
    public void method6()
    {
        Reporter.log("This is the Method 6 from Demo Class2",true);
    }
}
