package stepdefinition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

import Utility.BaseClass;
import Utility.Pages;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddToCartTest {

	private BaseClass b;

	public AddToCartTest(BaseClass b) {
		this.b = b;
	}

	@When("inventory is displayed click on product {string}")
	public void inventory_is_displayed_click_on_product(String PRODUCTNAME) {
		// driver.findElement(By.xpath("//div[.='"+PRODUCTNAME+"']")).click();
		Pages.IP.ClickOnProduct(b.driver, PRODUCTNAME);
	}

	@When("click on add-to-cart button")
	public void click_on_add_to_cart_button() {
		Pages.ITP.getAddtocart().click();
		Pages.IP.getCartIcon().click();

//	    driver.findElement(By.xpath("//button[.='Add to cart']")).click();
//	    driver.findElement(By.id("shopping_cart_container")).click();
	}

	@Then("validate the product name {string} in cart")
	public void validate_the_product_name_in_cart(String PRODUCTNAME) {
		
		WebElement productName = Pages.Cp.getItemInfo();
		System.out.println("Completed"+productName);

//		System.out.println("Completed");
//	   String text = driver.findElement(By.xpath("//div[.='Sauce Labs Backpack']")).getText();
//	   Assert.assertEquals(PRODUCTNAME,text );
	}

}
