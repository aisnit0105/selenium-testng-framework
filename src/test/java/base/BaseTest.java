package base;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import utils.ConfigReader;
import utils.ScreenshotUtil;

public class BaseTest {
     
     @BeforeMethod
     public void setUp() {
    	 WebDriver driver;
         String browser = ConfigReader.get("browser");

         if (browser.equalsIgnoreCase("chrome")) {
             driver = new ChromeDriver();
         } else if (browser.equalsIgnoreCase("firefox")) {
             driver = new FirefoxDriver();
         } else if (browser.equalsIgnoreCase("edge")) {
             driver = new EdgeDriver();
         } else {
             throw new IllegalArgumentException("Unsupported browser: " + browser);
         }

         DriverManager.setDriver(driver);
         driver.manage().window().maximize();
         driver.get(ConfigReader.get("url"));
     }

     @AfterMethod
     public void tearDown(ITestResult result) {
    	 if(result.getStatus()==ITestResult.FAILURE) {
    		 ScreenshotUtil.capture(getDriver(), result.getName());
    	 }
    		 
    	if(getDriver()!=null) {
    		getDriver().quit();
    		DriverManager.unload();
    	}
    	 }
  
    

     public WebDriver getDriver() {
         return DriverManager.getDriver();
     }
 }
