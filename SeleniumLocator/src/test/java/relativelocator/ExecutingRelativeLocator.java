package relativelocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class ExecutingRelativeLocator {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Register.html");
		Thread.sleep(4000);
		WebElement fname=driver.findElement(By.cssSelector("[placeholder=\'First Name\']"));
		fname.sendKeys("harini");
		WebElement lname=driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(fname));
		lname.sendKeys("Angel");
		WebElement add=driver.findElement(RelativeLocator.with(By.cssSelector(" [ng-model='Adress']")).below(lname));
		add.sendKeys("Address");
	}

}
