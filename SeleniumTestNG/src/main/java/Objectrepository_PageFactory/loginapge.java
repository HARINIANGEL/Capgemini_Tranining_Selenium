package Objectrepository_PageFactory;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginapge {
WebDriver driver=null;
	
	@FindBy(id="user-name")
	private WebElement userName;
	
	@FindBy(id="password")
	private  WebElement password;
	
	@FindBy(id="login-button")
	private  WebElement loginBtn;
	
	public WebElement getUserName() {
		return userName;
	}

	public void setUserName(String un) {
		userName.sendKeys(un);
	}

	public WebElement getPassword() {
		return password;
	}

	public void setPassword(String pwd) {
		userName.sendKeys(pwd);
	}
	
	public loginapge(WebDriver driver) {
		this.driver=driver;
		//it automatically locates the webelement on calling
		PageFactory.initElements(driver, this);
	
	}
	
	//Business logic to login
	public void enterUrl(String url)
	{
		driver.get(url);
	}
	
	
//	public void enterCredentials(String un, String pass)
//	{
//		userName.sendKeys(un);
//		password.sendKeys(pass);
//	}
	
	public void clickLogin()
	{
		loginBtn.click();
	}

	
	
	

}