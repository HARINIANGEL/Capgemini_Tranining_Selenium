package WebelementIntegrationMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelected {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(10000);
		
		WebElement btn = driver.findElement(By.id("pollanswers-1"));
		
		System.out.println("Enabled or not:"+btn.isSelected());
		btn.click();
		System.out.println("Enabled or not:"+btn.isSelected());

	}

}
