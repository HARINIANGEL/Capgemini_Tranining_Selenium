package ObjectRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage  {
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	//username
	By username=By.name("user-name");
	//password
	By password=By.name("password");
	//login button
	By loginbtn=By.name("login-button");
	
	//business logic(Login action)
	
	
	public void entercredentials(String un,String pwd) {
		driver.findElement(username).sendKeys(un);
		driver.findElement(password).sendKeys(pwd);
	}
	
	public void clickLogin() {
		driver.findElement(loginbtn).click();;
	}

}
