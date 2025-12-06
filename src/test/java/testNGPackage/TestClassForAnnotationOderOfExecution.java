package testNGPackage;

import baseclassPackage.DemoBaseClass;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestClassForAnnotationOderOfExecution extends DemoBaseClass
{
    @Test
    public void testMethod1()
    {
        Reporter.log("This is the Test Method 1",true);
    }

    @Test
    public void testMethod2()
    {
        Reporter.log("This is the Test Method 2",true);
    }
}
