package testNGPackage;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class FirstTestNGScript
{
    @Test
    public void demo1()
    {
        Reporter.log("This is a demo TestCase",true);
    }
}
