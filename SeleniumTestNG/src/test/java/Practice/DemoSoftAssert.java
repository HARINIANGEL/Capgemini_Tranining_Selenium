package Practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class DemoSoftAssert {
	
	@Test
	public void demoTest() {
		
		
		String actualValue="PEC";
		String expectedValue="PEC";
		//soft Assertion
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(actualValue,expectedValue);
		if(actualValue.contains(expectedValue)) {
			System.out.println("Status PAssed");
		}else {
			System.out.println("failed");
		}
		sa.assertAll();
	}

}
