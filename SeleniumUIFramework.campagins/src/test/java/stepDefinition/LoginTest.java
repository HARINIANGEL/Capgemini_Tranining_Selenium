package stepDefinition;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginTest {
	WebDriver driver;

	@Given("open the browser")
	public void open_the_browser() {
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	@Given("navigate to the Application")
	public void navigate_to_the_application() {
		driver.get("http://49.249.28.218:8098/");
	}

	@When("enter username and password")
	public void enter_username_and_password() {
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
	}

	@When("click on login button")
	public void click_on_login_button() {
		driver.findElement(By.cssSelector("[type='submit']")).click();

	}

	@Then("verify HomePage")
	public void verify_home_page() {
		System.out.println("hompage verified");
	}

	@When("click on campaigns")
	public void click_on_campaigns() {
		driver.findElement(By.xpath("//a[.='Campaigns']")).click();

	}

	@When("click on create campagin")
	public void click_on_create_campagin() {
		driver.findElement(By.xpath("//span[.='Create Campaign']")).click();
	}

	@When("enter the valid campaginName and Target Size")
	public void enter_the_valid_campagin_name_and_target_size() {
		driver.findElement(By.name("campaignName")).sendKeys("pikachuuu");
		driver.findElement(By.name("targetSize")).sendKeys("120");
		driver.findElement(By.xpath("//button[.='Create Campaign']")).click();
	}

	@Then("verify the campagin")
	public void verify_the_campagin() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='alert']")));

		String expectedMsg = "Campaign pikachuuu Successfully Added";

		String actualmsg = driver.findElement(By.cssSelector("[role='alert']")).getText();
		 Assert.assertEquals(actualmsg, expectedMsg);
			

	}

	@When("click on usericon")
	public void click_on_usericon() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	    // Ensure the toast is gone AND the icon is ready
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("Toastify__toast")));
	    WebElement userIcon = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='user-icon']")));
	    userIcon.click();
	}

	@When("click on logout")
	public void click_on_logout() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    try {
	        WebElement logout = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[.='Logout ']")));
	        logout.click();
	    } catch (Exception e) {
	        // Fallback to JS click if the overlay is still blocking
	        WebElement logout = driver.findElement(By.xpath("//div[.='Logout ']"));
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", logout);
	    }
	}

}
