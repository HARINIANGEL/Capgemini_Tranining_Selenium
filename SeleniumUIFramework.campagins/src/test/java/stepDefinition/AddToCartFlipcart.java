package stepDefinition;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class AddToCartFlipcart {
     WebDriver driver;
	@Given("load the webbrowser")
	public void load_the_webbrowser() {
		driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	@Given("enter the url {string}")
	public void enter_the_url(String URL) {
	    driver.get(URL);
	    driver.findElement(By.xpath("//span[.='✕']")).click();
	}
	@When("Homepage is displayed Search for {string}")
	public void homepage_is_displayed_search_for(String PRODUCTNAME) {
	    driver.findElement(By.xpath("//button[@type='submit']//..//input[@placeholder='Search for Products, Brands and More']")).sendKeys(PRODUCTNAME,Keys.ENTER);
	}
	@When("click on the product {string}")
	public void click_on_the_product(String SPRODUCTNAME) {
	    driver.findElement(By.xpath("//div[.='"+SPRODUCTNAME+"']")).click();
	}
	@When("inventry page is displayed click on add to cart")
	public void inventry_page_is_displayed_click_on_add_to_cart() {
		String parentId=driver.getWindowHandle();
		   Set<String> allIds=driver.getWindowHandles();
		   allIds.remove(parentId);
		   String childId="";
		   for(String id: allIds)
		   {
			   childId=id;
		   }
		   driver.switchTo().window(childId);
		
	    driver.findElement(By.cssSelector("div[style='align-items: center; justify-content: center; z-index: 2; border-color: rgb(214, 214, 214); height: 44px; width: 44px; border-radius: 12px; border-width: 1px;']")).click();
	    driver.findElement(By.xpath("//span[.='Cart']")).click();
	}
	@When("inventry page is displayed print the price")
	public void inventry_page_is_displayed_print_the_price() {
		System.out.println("Completed");
//    String value = driver.findElement(By.xpath("//div[.='₹69,900 ' and @class='css-146c3p1 r-op4f77 r-1rsjblm r-9iso6']")).getText();
//    System.out.println(value);
	}
}
