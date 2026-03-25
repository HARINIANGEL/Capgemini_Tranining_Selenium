package relativelocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class QspiderDemoApp {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(4000);
		 WebElement nameField=driver.findElement(By.id("name"));
		 nameField.sendKeys("Harini");
		 Thread.sleep(3000);
		 WebElement email=driver.findElement(RelativeLocator.with(By.tagName("input")).below(nameField));
		 email.sendKeys("angelantony@2005gmail.com");
		 Thread.sleep(3000);
		 WebElement pass=driver.findElement(RelativeLocator.with(By.tagName("input")).below(email));
		 pass.sendKeys("password");
		 Thread.sleep(3000);
		 WebElement button=driver.findElement(RelativeLocator.with(By.tagName("button")).below(pass));
		 button.click();

		 

		 
		 
//		 driver.findElement(RelativeLocator.with(By.tagName("input")).below(nameField)).sendKeys("Test");
//	 	 WebElement emailField=driver.findElement(By.xpath("//label[.='Email Id']"));
//	 	 driver.findElement(RelativeLocator.with(By.tagName("input")).below(emailField)).sendKeys("Test@gmail.com");
//		 
		
		 
		

		 		
		 		

		 	}

		 
		
	}


