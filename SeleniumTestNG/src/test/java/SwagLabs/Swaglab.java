package SwagLabs;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Swaglab {
	
	WebDriver driver=null;
	@Test(priority = 0)
	public void launchingBrowser() {
		//launching browser
	    driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	}
	@Test(dependsOnMethods = "launchingBrowser")
	public void logIn() {

		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.name("user-name")).sendKeys("standard_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		driver.findElement(By.name("login-button")).click();
		//validation for product page
		String actualValue=driver.findElement(By.xpath("//span[.='Products']")).getText();
		String ExpectedValue="Products";
		Assert.assertEquals(actualValue.equals(ExpectedValue), true);
		
	}
	@Test(dependsOnMethods = "logIn")
	public void addToCart() {
		driver.findElement(By.cssSelector("[id='add-to-cart-sauce-labs-backpack']")).click();
		driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
		//verification for cart items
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
		//checkout
		driver.findElement(By.xpath("//button[.='Checkout']")).click();
		driver.findElement(By.name("firstName")).sendKeys("pikachu");
		driver.findElement(By.name("lastName")).sendKeys("A");
		driver.findElement(By.name("postalCode")).sendKeys("630411");
		driver.findElement(By.cssSelector("[type='submit']")).click();
		
		//validate price
		String totalPrice=driver.findElement(By.xpath("//div[text()='43.18']")).getText();
		String ExpectedPrice="43.18";
		
		//SoftAssert validation
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(totalPrice, ExpectedPrice);
		if(totalPrice.contains(ExpectedPrice)) {
			System.out.println("status: passed");
		}else {
			System.out.println("status:failed");
		}
		
		
		
	}
	@Test(dependsOnMethods  = "logIn")
	public void logOut() {
		driver.findElement(By.xpath("//button[.='Open Menu']")).click();
		driver.findElement(By.xpath("//a[.='Logout']")).click();
		
	}
	
	

}
