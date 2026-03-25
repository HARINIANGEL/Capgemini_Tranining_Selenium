package GenericUtility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowser {
	 WebDriver driver;
	 @BeforeSuite
		public void beforeSuite() {
			System.out.println("---executing beforeSuite----" );
			
		}
		
	@BeforeTest
		public void beforeTest() {
			System.out.println("---executing beforeTest----");
			
		}
	
	@Parameters("browser")
	@BeforeClass
	public void beforeClass(String browser) {
		ChromeOptions copt=new ChromeOptions();
		copt.addArguments("--incognito");      //remove the popup
	//	copt.addArguments("--headless");       //without launching the browser
		
		EdgeOptions eopt=new EdgeOptions();
		eopt.addArguments("--inprivate");           //remove the popup
	//	eopt.addArguments("--headless");          //without launching the browser
		
		FirefoxOptions fopt=new FirefoxOptions(); 
		fopt.addArguments("--private");                //remove the popup
	//	fopt.addArguments("--headless=new");           //without launching the browser
		
		//launching opera
		ChromeOptions opt=new ChromeOptions();
		opt.setBinary("C:\\Users\\HARINI ANGEL A\\AppData\\Local\\Programs\\Opera");
		
		//laun
		ChromeOptions option=new ChromeOptions();
		option.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application");
		
		Reporter.log("---Executing add to cart test class true----",true);
		
		if(browser.equalsIgnoreCase("Chrome")) {                     //checking for all the browsers
			driver=new ChromeDriver(copt);
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver(fopt);
			
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver(eopt);
		}
		else if(browser.equalsIgnoreCase("opera")) {
			driver=new ChromeDriver(opt);
		}
		else if(browser.equalsIgnoreCase("brave")) {
			driver=new ChromeDriver(option);
		}
		else {
			Reporter.log("---Give  proper browser--");
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Reporter.log("-----Executing class---",true);
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.id("user-name")).sendKeys("problem_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
	}
	
	@BeforeMethod
	public void beforeMethod() {
		System.out.println("---executing beforeMthod---");
		
	}
	@Test
	public void TestMethod() {
		System.out.println("---executing TestMthod---");
		
	}
	
	
	
	
	@AfterMethod
	public void afterMethod() {
		System.out.println("---executing AfterMethod----");
		
	}
	
	@AfterClass
	public void afterClass() {
		System.out.println("---executing  AfterClass----");
		driver.quit();
		
	}
	@AfterTest
	public void afterTest() {
		System.out.println("---executing  AfterTest----");
		
	}
	
	@AfterSuite
	public void afterSuite() {
		System.out.println("---executing  AfterSuite----");
		
	}

}


