package Practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class AddToCart extends BaseClass {
	WebDriver driver=null;
	
	@Test(priority = 0)
	public void launchingBrowser() {
	    driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	}
	
	@Test(priority = 1,dependsOnMethods = "launchingBrowser")
	public void logIn() {
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.name("user-name")).sendKeys("problem_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		//verification
		WebElement swaglabs = driver.findElement(By.xpath("//div[text()='Swag Labs']"));
		if(swaglabs.getText().contains("Swag Labs")) {
			Reporter.log("login sucessfully", true);
			//System.out.println("login sucessfully");
		}else {
			System.out.println("login failed");
		}
	}
	
	@Test(priority = 5,dependsOnMethods = "logIn")
	public void AddToCarts() {
		
		WebElement product1 = driver.findElement(By.cssSelector("[name='add-to-cart-sauce-labs-backpack']"));
		product1.click();
		WebElement product2=driver.findElement(By.id("add-to-cart-sauce-labs-bike-light"));
		product2.click();
		//verification
		driver.findElement(By.id("shopping_cart_container")).click();
		List<WebElement> ProductsInTheCart = driver.findElements(By.cssSelector("[class=\'cart_item\']"));
		String result="";
		for(WebElement cartproducts:ProductsInTheCart) {
			result+=cartproducts.getText();
		}
		if(result.contains("Sauce Labs Backpack") && result.contains("Sauce Labs Bike Light")) {
			System.out.println("The products has been added to the cart sucessfully");
		}else {
			System.out.println("The products has been not addedd to the cart sucessfully");
		}
		
	}
	@Test(priority = 10,dependsOnMethods = "logIn")
	public void logout() {
		driver.findElement(By.xpath("//button[.='Open Menu']")).click();
		driver.findElement(By.xpath("//a[.='Logout']")).click();
	}
	

}
