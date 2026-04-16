package stepdefinition;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import Utility.AllFunctionUtility;
import Utility.BaseClass;
import Utility.Pages;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hook  extends AllFunctionUtility{

	
	    private WebDriver driver;

	    @Before
	    public void setUp() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	    }

	    @After
	    public void tearDown() {
	        if (driver != null) driver.quit();
	    }

	    // ADD THIS METHOD ✅
	    public WebDriver getDriver() {
	        return driver;
	    }
	}
//	//call the driver Base using dependency injection -D1
//		private BaseClass b;
//		public Hook(BaseClass b) {
//			this.b=b;
//		}
//		//this is DI
//		
//		//setup precondition
//		@Before
//		public void setUp() throws IOException {
//			//read data from property file
//			String URL=getPropertyKeyvalue("url");
//			
//			//launch the browser
//			b.driver=new EdgeDriver();
//			configMaximizedBrowser(b.driver);
//			implicit(b.driver);
//			b.driver.get(URL);
//			
//			//initialize the pages
//			Pages.loadAllPages(b.driver);
//			
//			
//		}
//		
//		@After
//		public void tearDown() {
//			//Logout of Application
//		//	Pages.IP.logoutApp();
//			b.driver.quit();
//		}
 

