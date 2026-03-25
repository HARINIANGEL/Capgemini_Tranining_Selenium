package SwagLabs;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Objectrepository_PageFactory.loginapge;

public class LoginPageFactoryTest {
	@Test
	public void logIn()
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		loginapge lp=new loginapge(driver);
		lp.enterUrl("https://www.saucedemo.com");
		lp.setUserName("standard_user");
		//lp.enterCredentials("standard_user", "secret_sauce");
		lp.clickLogin();
	}
	
	

}
			


