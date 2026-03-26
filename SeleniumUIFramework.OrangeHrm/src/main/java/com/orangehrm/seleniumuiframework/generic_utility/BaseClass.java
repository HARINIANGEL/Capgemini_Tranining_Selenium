package com.orangehrm.seleniumuiframework.generic_utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

//import org.junit.runners.Parameterized.Parameters;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;

import com.orangehrm.seleniumuiframework.object_repository.DashBoardPage;
import com.orangehrm.seleniumuiframework.object_repository.LoginPage;

@Listeners(com.orangehrm.seleniumuiframework.generic_utility.ListenersImplementation.class)
public class BaseClass {
	public WebDriver driver;
	FileInputStream fis;
	Properties prop;
	FileUtility fiu=new FileUtility();
    public WebDriverUtility wdu;
	LoginPage lp;
	public DashBoardPage dsp ;
	private String Browser;

	@BeforeSuite
	public void configBeforeSuite() {
		Reporter.log("--Executing before suite method--", true);
	}

	@BeforeTest
	public void configBeforeTest() {
		Reporter.log("--Executing before Test method--", true);
	}

	@Parameters("BROWSER")

	@BeforeClass(groups = { "Regression", "smoke" })

	public void beforeClass() throws IOException {
		Reporter.log("--Launching the Browser--", true);
		Browser = fiu.getPropertyKeyvalue("browser");

		// String Browser =prop.getProperty("browser");
		if (Browser.contains("chrome")) {
			driver = new ChromeDriver();
		} else if (Browser.contains("firefox")) {
			driver = new FirefoxDriver();
		} else if (Browser.contains("edge")) {
			driver = new EdgeDriver();
		}
		wdu = new WebDriverUtility(driver);       ///initialize after launching the browser
		lp = new LoginPage(driver);
		dsp = new DashBoardPage(driver);
		wdu.configMaximizedBrowser();
		wdu.waitForElementsToLoad(30);

	}

	@BeforeMethod
	public void configBeforeMethod() throws IOException {
		Reporter.log("---Nqavigating to an Application ANd loggingIn --", true);
		String uRL = fiu.getPropertyKeyvalue("url");

		String validUserName = fiu.getPropertyKeyvalue("username");
		String validPassword = fiu.getPropertyKeyvalue("password");
		// login
		wdu.navigateToApplication(uRL);
		lp.login(validUserName, validPassword);

	}

	@AfterMethod
	public void configAftermethod() {
		Reporter.log("--Executing After Method--", true);
		dsp.logout();
	}

	@AfterClass
	public void configAfterClass() {
		Reporter.log("--Executing After Class Method--", true);
		wdu.closingBrowserWindow();

	}

	@AfterTest
	public void configAfterTest() {
		Reporter.log("--Executing After Test Method--", true);

	}

	@AfterSuite
	public void aftersuite() {
		Reporter.log("--executing after suite--", true);
	}

}
