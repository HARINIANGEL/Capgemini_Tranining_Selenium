package WebelementIntegrationMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Task {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/");
		Thread.sleep(3000);
		WebElement username = driver.findElement(By.xpath("//input[starts-with(@name,'user')]"));
		username.sendKeys("Admin");
		driver.findElement(RelativeLocator.with(By.tagName("input")).below(username)).sendKeys("admin123");
		
	      

	}

}
