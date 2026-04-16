package stepdefinition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class FlightsTest {
	WebDriver driver;
	@Given("load the webbrowser")
	public void user_launches_the_webbrowser() {
	   driver=new EdgeDriver();
	   driver.manage().window().maximize();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Given("load the url {string}")
	public void load_the_url(String string) {
	    driver.get(string);
	}
	
	@Given("user navigates to the Flight Page")
	public void user_navigates_to_the_flight_page() {
	    WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(4000));
	   // wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(""));
	    driver.findElement(By.xpath("//p[.='Flights']")).click();
	}
	@Given("user clicks the oneWay Trip")
	public void user_clicks_the_one_way_trip() {
	   driver.findElement(By.xpath("//button[.='One Way']")).click();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
	   driver.findElement(By.xpath("//span[.='×']")).click();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
	    

	}
	@Given("the user enter the Source  as a\"Delhi\" and Destination as a {string}")
	public void the_user_enter_the_source_as_a_delhi_and_destination_as_a(String Destination) {
	    driver.findElement(By.xpath("//p[.='From']")).sendKeys("Delhi",Keys.ENTER);
	    driver.findElement(By.xpath("//label[.='To']")).sendKeys(Destination,Keys.ENTER);
	}
	@Given("the user select a correct Depature Date")
	public void the_user_select_a_correct_depature_date() {


	}
	@Given("the user select the traveller details")
	public void the_user_select_the_traveller_details() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	@When("the user click on Search Flights")
	public void the_user_click_on_search_flights() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
	@Then("the user should see a list of the flights")
	public void the_user_should_see_a_list_of_the_flights() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	
	


}
