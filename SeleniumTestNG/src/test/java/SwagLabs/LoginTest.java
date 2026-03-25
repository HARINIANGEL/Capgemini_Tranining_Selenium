package SwagLabs;


import org.testng.annotations.Test;

import ObjectRepository.BaseClassLogin;
import ObjectRepository.LogOutpage;
import ObjectRepository.LoginPage;

public class LoginTest extends BaseClassLogin {
   
	@Test(priority = 0)
	public void logIn() {
		//navigate to the application
		LoginPage lp=new LoginPage(driver);
		LogOutpage lo=new LogOutpage(driver);
		//login action;
		driver.get("https://www.saucedemo.com/");
		lp.entercredentials("standard_user","secret_sauce");
	    lp.clickLogin();
	    lo.clickLogOut();
	    driver.quit();
	}

}
