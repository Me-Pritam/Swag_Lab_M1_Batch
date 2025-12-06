package testNGPackage;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class OderOfExecutionUsingPriority
{

    @Test
    public void login()
    {
        Assert.fail();

        Reporter.log("The LogIn is successful",true);
    }

    @Test(dependsOnMethods = "login")
    public void friendRequest()
    {
        Reporter.log("The FriendRequest is sent successfully",true);
    }

    @Test(dependsOnMethods = {"login","friendRequest"},priority = -5)
    public void notification()
    {
        Reporter.log("The Notification is received",true);
    }

}
