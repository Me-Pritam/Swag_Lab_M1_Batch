package testNGPackage;

import org.testng.Reporter;
import org.testng.annotations.Test;


public class DemoTestClass1
{
    @Test
    public void method1()
    {
        Reporter.log("This is the Method 1 from Demo Class1",true);

    }

    @Test(groups = {"IntegrationGroup","SystemGroup"})
    public void method2()
    {
        Reporter.log("This is the Method 2 from Demo Class1",true);
    }

    @Test(groups = "SystemGroup")
    public void method3()
    {
        Reporter.log("This is the Method 3 from Demo Class1",true);
    }
}
