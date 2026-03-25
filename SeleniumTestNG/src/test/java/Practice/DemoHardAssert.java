package Practice;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DemoHardAssert {
	@Test
	public void testMethod() {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.google.com/");
		
		String expectedtitle="Google";
		String ActualTitle=driver.getTitle();
		//Hard Assertion
	 //  Assert.assertEquals(ActualTitle,expectedtitle);
	      
	  // assertTrue(expectedtitle.equals(ActualTitle),"comparing the titles");
		assertEquals(expectedtitle.equals(ActualTitle),true);
	}

}
