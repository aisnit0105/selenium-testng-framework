package pages;
import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class LoginPage extends BasePage {
	
	private By usernamefield=By.id("login-username");
	private By passwordfield=By.id("login-password");
	private By loginButton=By.xpath("//button[@type='submit']");
	private By alert=By.xpath("//div[@role='alert']");
	private By dismisserror=By.xpath("//button[@aria-label='Dismiss error']");
			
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
	wait.until(ExpectedConditions.visibilityOfElementLocated(alert));
		return driver.findElement(alert).isDisplayed();
}
		
public void dismisserrors() {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
	wait.until(ExpectedConditions.visibilityOfElementLocated(dismisserror)).click();
	
}
public boolean isAlertClosed() {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
	return wait.until(ExpectedConditions.invisibilityOfElementLocated(alert));
		
}

public String alerttext() {
	return getText(alert);
}

}

