package testNGPackage;

import org.testng.Reporter;
import org.testng.annotations.Test;

@Test(groups = "smoke")
public class GroupClass2
{
    @Test
    public void m1()
    {
        Reporter.log("This is m1 from class2",true);
    }

    @Test(groups = "system")
    public void m2()
    {
        Reporter.log("This is m2 from class2",true);
    }

    @Test
    public void m3()
    {
        Reporter.log("This is m3 from class2",true);
    }
}
