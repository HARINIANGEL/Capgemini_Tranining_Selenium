package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assesment {
	WebDriver driver = null;

	@Test(priority = 0)
	public void launchingBrowser() {
		// launching browser
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

	}

	@Test(dependsOnMethods = "launchingBrowser")
	public void logIn() {

		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.name("user-name")).sendKeys("standard_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		driver.findElement(By.name("login-button")).click();
		// sort products by price
		driver.findElement(By.cssSelector("[class='product_sort_container']")).click();
		driver.findElement(By.xpath("//option[.='Price (low to high)']")).click();

		// add product to the cart
		driver.findElement(By.name("add-to-cart-sauce-labs-onesie")).click();
		// verification
		driver.findElement(By.cssSelector("[class='shopping_cart_link']")).click();
		String product = driver.findElement(By.xpath("//div[.='Sauce Labs Onesie']")).getText();
		String Exp = "Sauce Labs Onesie";
		Assert.assertEquals(product, Exp);
		// checkout
		driver.findElement(By.name("checkout")).click();
		driver.findElement(By.name("firstName")).sendKeys("pikachu");
		driver.findElement(By.name("lastName")).sendKeys("A");
		driver.findElement(By.name("postalCode")).sendKeys("630411");
		driver.findElement(By.cssSelector("[type='submit']")).click();
		// verify order summary
		String products = driver.findElement(By.xpath("//div[.='Sauce Labs Onesie']")).getText();
		String productName = "Sauce Labs Onesie";
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(products, productName);
		if (products.contains(productName)) {
			System.out.println("order summary verified");
		} else {
			System.out.println("order summary not verified");
		}
		// order completion
		driver.findElement(By.xpath("//button[.='Finish']")).click();

	}
	@Test(dependsOnMethods = "logIn")
	public void logOut() {
		driver.findElement(By.xpath("//button[.='Open Menu']")).click();
		driver.findElement(By.xpath("//a[.='Logout']")).click();
	}
}
