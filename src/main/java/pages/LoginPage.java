package pages;
import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class LoginPage extends BasePage {
	@FindBy(id="login-username")
	private WebElement usernamefield;
	@FindBy(id="login-password")
	private WebElement passwordfield;
	@FindBy(xpath=("//button[@type='submit']"))
	private WebElement loginButton;
	@FindBy(xpath=("//div[@role='alert']"))
	private WebElement alert;
	@FindBy(xpath=("//button[@aria-label='Dismiss error']"))
	private WebElement dismisserror;
	
			
public LoginPage(WebDriver driver) {
		super(driver);
	}
public void enterusername(String username) {
	type(usernamefield,username);
}
public void enterpassword(String password) {
	type(passwordfield,password);
}
public void clicklogin() {
	click(loginButton);
}
public void login(String username,String password) {
	enterusername(username);
	enterpassword(password);
	clicklogin();
}
public boolean isAlertDisplayed() {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
	wait.until(ExpectedConditions.visibilityOf(alert));
		return alert.isDisplayed();
}
		
public void dismisserrors() {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
	wait.until(ExpectedConditions.visibilityOf(dismisserror)).click();
	
}
public boolean isAlertClosed() {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
	return wait.until(ExpectedConditions.invisibilityOf(alert));
		
}

public String alerttext() {
	return getText(alert);
}

}

