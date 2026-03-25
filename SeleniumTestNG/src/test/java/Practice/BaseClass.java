package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class BaseClass {
	protected WebDriver driver;
	@BeforeSuite
	public void beforeSuite() {
		Reporter.log("---executing suite---",true);
	}
	@BeforeTest
	public void beforeTest() {
		Reporter.log("---executing Test---",true);
	}
	
	@BeforeClass
	public void beforeClass() {
		driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Reporter.log("-----Executing class---",true);
		driver.get("\"https://www.saucedemo.com/");
		driver.findElement(By.id("user-name")).sendKeys("problem_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
	}
	@BeforeMethod
	public void beforeMethod() {
		Reporter.log("---executing Method---",true);
	}
	
	@AfterMethod
	public void afterMathod() {
		Reporter.log("---executing After Method---",true);
	}
	
	@AfterClass
	public void afterClass() {
		driver.findElement(By.id("react-burger-menu-btn")).click();
		driver.findElement(By.id("logout_sidebar_link")).click();
		Reporter.log("---executing After Method---",true);
	}
	
	@AfterTest
	public void afterTest() {
		Reporter.log("---executing After Test---",true);
	}
	@AfterSuite
	public void afterSuite() {
		Reporter.log("---executing After Suite---",true);
	}
	

}
