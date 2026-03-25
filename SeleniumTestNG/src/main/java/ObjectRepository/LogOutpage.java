package ObjectRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LogOutpage {
	WebDriver driver;
	
	public LogOutpage(WebDriver driver) {
		this.driver=driver;
	}
	
	By tab=By.cssSelector("[id='react-burger-menu-btn']");
	By logout=By.cssSelector("[id='logout_sidebar_link']");
	
	public void clickLogOut() {
		driver.findElement(tab).click();
		driver.findElement(logout).click();
	}

}
