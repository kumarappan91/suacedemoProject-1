package com.base_class;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.saucedemo_pom_classes.LoginPage;
import com.utilities.ExcelFileUtility;
import com.utilities.PropertyFileUtility;
import com.utilities.WebDriverUtility;

public class Baseclass_Saucedemo {
	public WebDriver driver=null;
	public WebDriverWait wait;
	public WebDriverUtility webdriver=new WebDriverUtility();
	public ExcelFileUtility Excel=new ExcelFileUtility();
	public PropertyFileUtility Property=new PropertyFileUtility();
    
	@BeforeSuite(groups="regression")
    public void configBS(){
    	Reporter.log("Database Connected", true);	
    }
	@Parameters("BROWSER")
    @BeforeClass(groups="regression")
	  public void configBC(@Optional("") String browser) throws IOException {
	   //Launch the Browser
	   String BROWSER = browser;
	   if(browser.equals("")) {
		   BROWSER = Property.getpropertyfile("browser");
	   }	   
		if (BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}
		if (BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}
		if (BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}
		//maximize the window
		webdriver.maximize(driver);
		//implicit wait
		webdriver.implicitwait(driver);
		//explicit wait
		wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	  }
    @BeforeMethod(groups="regression")
    public void configBM() throws IOException {
    	//navigate to the application
    	String Url = Property.getpropertyfile("url");
		String Username = Property.getpropertyfile("username");
		String Password = Property.getpropertyfile("password");
		driver.get(Url);
		LoginPage login=new LoginPage(driver);
		//locate the username textfield and perform the action
		login.getUserName().sendKeys(Username);
		//locate the Password textfield and perform the action
		login.getPassword().sendKeys(Password);
		//Locate login button
		login.getLoginButton().click();
		
    }
    @AfterMethod(groups="regression")
    public void configAM() {
    	Reporter.log("logout", true);
    }
    @AfterClass(groups="regression")
    	public void configAC() {
        webdriver.closeTheBrowser(driver);
    	}
    @AfterSuite(groups="regression")
        public void configAS() {
    	Reporter.log("Closed the Database", true);
    }
}
