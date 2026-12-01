package tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import dataproviders.LoginData;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() throws InterruptedException {
        LoginPage loginPage = new LoginPage(getDriver());

        loginPage.login(ConfigReader.get("username"),
                        ConfigReader.get("password"));
        System.out.println("Current url: " + getDriver().getCurrentUrl());
       

        Assert.assertTrue(getDriver().getCurrentUrl().contains("bank"),
                "Still on the login page, so login failed");
    }
@Test(dataProvider="invalidLoginData",dataProviderClass=LoginData.class)
public void invalidLogintest(String user,String pass) {
	LoginPage loginPage = new LoginPage(getDriver());
	loginPage.login(user,pass);
	Assert.assertTrue(loginPage.isAlertDisplayed());
	}
@Test
public void closealert() {
	LoginPage loginPage = new LoginPage(getDriver());
	loginPage.login("Govardh", "Siwarya");
	loginPage.dismisserrors();
Assert.assertFalse(loginPage.isAlertClosed(),"Alerts is not dismissed");
	
}
@Test(dataProvider="excelLoginData",dataProviderClass=LoginData.class)
public void alertTextt(String user,String pass){
	LoginPage loginPage = new LoginPage(getDriver());
	loginPage.login("user", "pass");
	String actualMessage=loginPage.alerttext();
	Assert.assertTrue(actualMessage.contains("enter"),"Error message is not dispalyed");
	
}
}
