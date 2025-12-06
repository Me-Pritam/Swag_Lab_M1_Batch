package testNGPackage;

import baseclassPackage.ParallelLogInBaseClass;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class ExecutingParallelLogInMethods extends ParallelLogInBaseClass {
    @Test
    public void validLogIn() {
        SoftAssert softAssert = new SoftAssert();

        au.writeInInputField(login.getUserField(), "standard_user");
        au.writeInInputField(login.getPasswordFiled(), "secret_sauce");
        au.clickInElement(login.getLogInButton());

        softAssert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html", "The LogIn is unsuccessful");
        Reporter.log("The LogIn Is Succesful", true);

        softAssert.assertAll();
    }

    @Test
    public void lockedUserLogIn() {
        SoftAssert softAssert = new SoftAssert();

        au.writeInInputField(login.getUserField(), "locked_out_user");
        au.writeInInputField(login.getPasswordFiled(), "secret_sauce");
        au.clickInElement(login.getLogInButton());

        softAssert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html", "The LogIn is unsuccessful");
        Reporter.log("The LogIn Is Succesful", true);

        softAssert.assertAll();
    }

    @Test
    public void problemUserLogIn() {
        SoftAssert softAssert = new SoftAssert();

        au.writeInInputField(login.getUserField(), "problem_user");
        au.writeInInputField(login.getPasswordFiled(), "secret_sauce");
        au.clickInElement(login.getLogInButton());

        softAssert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html", "The LogIn is unsuccessful");
        Reporter.log("The LogIn Is Succesful", true);

        softAssert.assertAll();
    }

    @Test
    public void glitchUserLogIn() {
        SoftAssert softAssert = new SoftAssert();

        au.writeInInputField(login.getUserField(), "performance_glitch_user");
        au.writeInInputField(login.getPasswordFiled(), "secret_sauce");
        au.clickInElement(login.getLogInButton());

        softAssert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html", "The LogIn is unsuccessful");
        Reporter.log("The LogIn Is Succesful", true);

        softAssert.assertAll();
    }

    @Test
    public void errorUserLogIn() {
        SoftAssert softAssert = new SoftAssert();

        au.writeInInputField(login.getUserField(), "error_user");
        au.writeInInputField(login.getPasswordFiled(), "secret_sauce");
        au.clickInElement(login.getLogInButton());

        softAssert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html", "The LogIn is unsuccessful");
        Reporter.log("The LogIn Is Succesful", true);

        softAssert.assertAll();
    }

    @Test
    public void visualUserLogIn() {
        SoftAssert softAssert = new SoftAssert();

        au.writeInInputField(login.getUserField(), "visual_user");
        au.writeInInputField(login.getPasswordFiled(), "secret_sauce");
        au.clickInElement(login.getLogInButton());

        softAssert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html", "The LogIn is unsuccessful");
        Reporter.log("The LogIn Is Succesful", true);

        softAssert.assertAll();
    }




}
