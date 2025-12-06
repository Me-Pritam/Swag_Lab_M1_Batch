package testNGPackage;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class UsingInvoCationCount
{
    @Test(invocationCount = 10)
    public void performLogIn()
    {

            Reporter.log("LogIn Button is clicked",true);


    }
}
