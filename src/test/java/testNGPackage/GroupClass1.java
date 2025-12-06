package testNGPackage;

import org.testng.Reporter;
import org.testng.annotations.Test;

@Test(groups = "smoke")
public class GroupClass1
{
    @Test
    public void m4()
    {
        Reporter.log("This is m4 from class1",true);
    }

    @Test(groups = "system")
    public void m5()
    {
        Reporter.log("This is m5 from class1",true);
    }

    @Test
    public void m6()
    {
        Reporter.log("This is m6 from class1",true);
    }
}
