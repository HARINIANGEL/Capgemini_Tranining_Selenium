package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class test {
	WebDriver driver;
	@Test(priority = 0)
	public void logIn() {
		driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.name("user-name")).sendKeys("standard_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		driver.findElement(By.name("login-button")).click();
		//validation for product page
		String actualValue=driver.findElement(By.xpath("//span[.='Products']")).getText();
		String ExpectedValue="Products";
		Assert.assertEquals(actualValue.equals(ExpectedValue), true);
		
	}
	
	@Test(dependsOnMethods = " logIn")
	public void addToCart() {
		driver.findElement(By.cssSelector("[id='add-to-cart-sauce-labs-backpack']")).click();
		driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
	}
	

}



