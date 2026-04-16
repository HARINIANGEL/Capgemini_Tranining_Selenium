package stepdefinition;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Pages.OneWayFlightPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class oneway {
	

	    private final OneWayFlightPage flightPage;
        public void OneWaySteps(Hook context) {
	        this.flightPage = new OneWayFlightPage(context.getDriver());
	    }
	    @Given("user is on the flight booking page")
	    public void user_is_on_the_flight_booking_page() {
	        flightPage.navigateTo("https://www.ixigo.com/");
	        System.out.println("Navigated to Ixigo flight booking page");
	    }
	    @When("user selects {string} trip type")
	    public void user_selects_trip_type(String tripType) {
	        flightPage.selectTripType();
	        System.out.println("Selected trip type: " + tripType);
	    }
	    @When("user enters source as {string}")
	    public void user_enters_source_as(String source) throws InterruptedException {
	        flightPage.enterSource(source);
	        System.out.println("Entered source: " + source);
	    }
	    @When("user enters destination as {string}")
	    public void user_enters_destination_as(String destination) throws InterruptedException {
	        flightPage.enterDestination(destination);
	        System.out.println("Entered destination: " + destination);
	    }
	    @When("user selects travel date {string}")
	    public void user_selects_travel_date(String date) throws InterruptedException {
	        flightPage.selectDate(date);
	        System.out.println("Selected travel date: " + date);
	    }
	    @When("user clicks on search button")
	    public void user_clicks_on_search_button() {
	        flightPage.clickSearch();
	        System.out.println("Clicked search button");
	    }
	    @Then("user should see available One-Way flights")
	    public void user_should_see_available_one_way_flights() {
	        Assert.assertTrue("Flight results not displayed!", flightPage.isFlightResultsDisplayed());
	        System.out.println("Flight results verified successfully");
	    }
	}

//	WebDriver driver;
//	WebDriverWait wait;
//	@Given("user is on the flight booking page")
//	public void user_is_on_the_flight_booking_page() {
//		driver.get("https://www.ixigo.com/");
//	   System.out.println("user is on flight booking page");
//	}
//	@When("user selects {string} trip type")
//	public void user_selects_trip_type(String string) {
//	   driver.findElement(By.xpath("//button[.='One Way']")).click();
//	}
//	@When("user enters source as {string}")
//	public void user_enters_source_as(String source) throws InterruptedException {
//		 // Step 1: Click the 'From' span to open the input
//	    WebElement from_field = driver.findElement(By.xpath("//span[text()='From']"));
//	    from_field.click();
//	    Thread.sleep(1000);
//
//	    // Step 2: Find the actual input field and type
//	    WebElement from_input = driver.findElement(
//	        By.xpath("//label[text()='From']/..//input")
//	    );
//	    from_input.clear();
//	    from_input.sendKeys(source);
//	    Thread.sleep(3000); // Wait for dropdown suggestions to fully load
//	    WebElement dropdown = driver.findElement(By.xpath("//span[contains(.,'" + source + "')]"));
//
//	 // Force click using JavaScript
//	 JavascriptExecutor js = (JavascriptExecutor) driver;
//	 js.executeScript("arguments[0].click();", dropdown);
//	    
//	}
//	@When("user enters destination as {string}")
//	public void user_enters_destination_as(String Destination) throws InterruptedException {
//		 // Step 1: Click the 'From' span to open the input
//	    WebElement from_field = driver.findElement(By.xpath("//span[text()='To']"));
//	    from_field.click();
//	    Thread.sleep(1000);
//
//	    // Step 2: Find the actual input field and type
//	    WebElement from_input = driver.findElement(
//	        By.xpath("//label[text()='To']/..//input")
//	    );
//	    from_input.clear();
//	    from_input.sendKeys(Destination);
//	    Thread.sleep(3000); // Wait for dropdown suggestions to fully load
//	    WebElement dropdown = driver.findElement(By.xpath("//span[contains(.,'" + Destination + "')]"));
//
//	 // Force click using JavaScript
//	 JavascriptExecutor js = (JavascriptExecutor) driver;
//	 js.executeScript("arguments[0].click();", dropdown);
//	    
//	   
//	}
//	@When("user selects travel date")
//	public void user_selects_travel_date() throws InterruptedException {
//		   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		    JavascriptExecutor js = (JavascriptExecutor) driver;
//
//		    // ===== STEP 1: Try to find and click the departure date field =====
//		    System.out.println("--- Searching for departure date field ---");
//
//		    // Try 1: p tag with data-testid
//		    List<WebElement> try1 = driver.findElements(By.xpath("//p[@data-testid='departureDate']"));
//		    System.out.println("Try1 (p[data-testid='departureDate']): " + try1.size());
//
//		    // Try 2: any tag with data-testid='departureDate'
//		    List<WebElement> try2 = driver.findElements(By.cssSelector("[data-testid='departureDate']"));
//		    System.out.println("Try2 (any[data-testid='departureDate']): " + try2.size());
//
//		    // Try 3: div containing "Departure" text
//		    List<WebElement> try3 = driver.findElements(By.xpath("//*[contains(text(),'Departure')]"));
//		    System.out.println("Try3 (text=Departure): " + try3.size());
//		    for (WebElement e : try3) {
//		        System.out.println("  -> Tag: " + e.getTagName() + " | Text: " + e.getText() + " | Class: " + e.getAttribute("class"));
//		    }
//
//		    // Try 4: input with placeholder date
//		    List<WebElement> try4 = driver.findElements(By.xpath("//input[contains(@placeholder,'date') or contains(@placeholder,'Date')]"));
//		    System.out.println("Try4 (input placeholder=date): " + try4.size());
//
//		    // Try 5: any element with 'date' in class name
//		    List<WebElement> try5 = driver.findElements(By.xpath("//*[contains(@class,'date') or contains(@class,'Date')]"));
//		    System.out.println("Try5 (class contains date): " + try5.size());
//		    for (WebElement e : try5) {
//		        System.out.println("  -> Tag: " + e.getTagName() + " | Class: " + e.getAttribute("class") + " | Text: " + e.getText().substring(0, Math.min(e.getText().length(), 30)));
//		    }
//
//		    // ===== STEP 2: Click whichever one was found =====
//		    WebElement dateField = null;
//
//		    if (!try2.isEmpty()) {
//		        dateField = try2.get(0);
//		        System.out.println("Using Try2 to click");
//		    } else if (!try1.isEmpty()) {
//		        dateField = try1.get(0);
//		        System.out.println("Using Try1 to click");
//		    } else if (!try3.isEmpty()) {
//		        dateField = try3.get(0);
//		        System.out.println("Using Try3 to click");
//		    }
//
//		    if (dateField != null) {
//		        System.out.println("Field tag: " + dateField.getTagName());
//		        System.out.println("Field text: " + dateField.getText());
//		        System.out.println("Field displayed: " + dateField.isDisplayed());
//
//		        // Try normal click
//		        try {
//		            dateField.click();
//		            System.out.println("Normal click worked!");
//		        } catch (Exception e) {
//		            System.out.println("Normal click failed, trying JS click...");
//		            js.executeScript("arguments[0].click();", dateField);
//		            System.out.println("JS click done");
//		        }
//		    } else {
//		        System.out.println("NO DATE FIELD FOUND - printing all data-testid on page:");
//		        List<WebElement> allTestIds = driver.findElements(By.xpath("//*[@data-testid]"));
//		        for (WebElement e : allTestIds) {
//		            System.out.println("  -> " + e.getTagName() + " | data-testid=" + e.getAttribute("data-testid") + " | text=" + e.getText());
//		        }
//		    }
//
//		    Thread.sleep(3000);
//
//		    // ===== STEP 3: Check if calendar opened =====
//		    System.out.println("--- Checking if calendar opened ---");
//
//		    // Check for month name text visible on screen
//		    List<WebElement> monthTexts = driver.findElements(
//		        By.xpath("//*[contains(text(),'April') or contains(text(),'Apr') or contains(text(),'2026')]")
//		    );
//		    System.out.println("Month/Year elements found: " + monthTexts.size());
//		    for (WebElement e : monthTexts) {
//		        System.out.println("  -> Tag: " + e.getTagName() + " | Class: " + e.getAttribute("class") + " | Text: " + e.getText());
//		    }
//
//		    // Check for any day number cells
//		    List<WebElement> dayCells = driver.findElements(
//		        By.xpath("//*[normalize-space(text())='17' or normalize-space(text())='16' or normalize-space(text())='18']")
//		    );
//		    System.out.println("Day number cells found: " + dayCells.size());
//		    for (WebElement e : dayCells) {
//		        System.out.println("  -> Tag: " + e.getTagName() + " | Class: " + e.getAttribute("class") + " | Role: " + e.getAttribute("role"));
//		    }
//
//		    // Check for any next/prev navigation buttons
//		    List<WebElement> navButtons = driver.findElements(
//		        By.xpath("//button[@aria-label] | //*[@role='button'][@aria-label]")
//		    );
//		    System.out.println("Buttons with aria-label found: " + navButtons.size());
//		    for (WebElement e : navButtons) {
//		        System.out.println("  -> Tag: " + e.getTagName() + " | aria-label: " + e.getAttribute("aria-label") + " | Class: " + e.getAttribute("class"));
//		    }
//		}
//	   
//	
//	@When("user clicks on search button")
//	public void user_clicks_on_search_button() {
//		driver.findElement(By.xpath("//button[.='Search']")).click();
//	}
//	@Then("user should see available One-Way flights")
//	public void user_should_see_available_one_way_flights() {
//		 System.out.println("completed");
//	}
//
//
//}
