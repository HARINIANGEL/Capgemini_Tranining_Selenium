package relativelocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class LearningBelow {
	public static void main(String[] args) throws InterruptedException {
		//launching the broweser
		WebDriver driver=new ChromeDriver();
		//navigate to the demo web shop
		driver.get("https://demowebshop.tricentis.com/");
		
		Thread.sleep(3000);
		WebElement search=driver.findElement(By.id("small-searchterms"));
		search.sendKeys("Computers");
		 driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(search)).click();
		
	}

}
