package Pages;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OneWayFlightPage {

	    private final WebDriver driver;
	    private final WebDriverWait wait;

	    // --- Locators ---
	    private final By onewayBtn        = By.xpath("//button[normalize-space()='One Way']");
	    private final By fromSpan         = By.xpath("//span[text()='From']");
	    private final By fromInput        = By.xpath("//label[text()='From']/..//input");
	    private final By toSpan           = By.xpath("//span[text()='To']");
	    private final By toInput          = By.xpath("//label[text()='To']/..//input");
	    private final By searchBtn        = By.xpath("//button[normalize-space()='Search']");
	    private final By departureDateBtn = By.cssSelector("[data-testid='departureDate']");
	    private final By calendarNextBtn  = By.xpath("//button[@aria-label='Next Month' or @aria-label='next']");

	    public OneWayFlightPage(WebDriver driver) {
	        this.driver = driver;
	        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
	    }

	    public void navigateTo(String url) {
	        driver.get(url);
	    }

	    public void selectTripType() {
	        wait.until(ExpectedConditions.elementToBeClickable(onewayBtn)).click();
	    }

	    public void enterSource(String source) throws InterruptedException {
	        wait.until(ExpectedConditions.elementToBeClickable(fromSpan)).click();
	        Thread.sleep(800);
	        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(fromInput));
	        input.clear();
	        input.sendKeys(source);
	        selectDropdownOption(source);
	    }

	    public void enterDestination(String destination) throws InterruptedException {
	        wait.until(ExpectedConditions.elementToBeClickable(toSpan)).click();
	        Thread.sleep(800);
	        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(toInput));
	        input.clear();
	        input.sendKeys(destination);
	        selectDropdownOption(destination);
	    }

	    /**
	     * Selects a date from the calendar by navigating months dynamically.
	     * @param dateStr format: dd-MM-yyyy (e.g., "25-05-2026")
	     */
	    public void selectDate(String dateStr) throws InterruptedException {
	        LocalDate targetDate = LocalDate.parse(dateStr, DateTimeFormatter.ofPattern("dd-MM-yyyy"));
	        String targetMonth   = targetDate.format(DateTimeFormatter.ofPattern("MMMM"));
	        String targetYear    = String.valueOf(targetDate.getYear());
	        String targetDay     = String.valueOf(targetDate.getDayOfMonth());

	        // Open calendar
	        WebElement dateField = wait.until(ExpectedConditions.elementToBeClickable(departureDateBtn));
	        jsClick(dateField);
	        Thread.sleep(1000);

	        // Navigate to the correct month/year
	        for (int i = 0; i < 24; i++) { // max 24 months forward
	            List<WebElement> monthYearLabels = driver.findElements(
	                By.xpath("//*[contains(text(),'" + targetMonth + "') and contains(text(),'" + targetYear + "')]")
	            );
	            if (!monthYearLabels.isEmpty()) break;

	            List<WebElement> nextBtns = driver.findElements(calendarNextBtn);
	            if (!nextBtns.isEmpty()) {
	                jsClick(nextBtns.get(0));
	                Thread.sleep(500);
	            } else {
	                break;
	            }
	        }

	        // Click the correct day
	        WebElement dayCell = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//td[@role='button' and normalize-space(text())='" + targetDay + "'] | " +
	                     "//*[@role='button' and normalize-space(text())='" + targetDay + "' and not(@disabled)]")
	        ));
	        jsClick(dayCell);
	        Thread.sleep(500);
	    }

	    public void clickSearch() {
	        wait.until(ExpectedConditions.elementToBeClickable(searchBtn)).click();
	    }

	    public boolean isFlightResultsDisplayed() {
	        try {
	            return wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//*[contains(@class,'flight') or contains(@class,'result')]")
	            )).isDisplayed();
	        } catch (Exception e) {
	            return false;
	        }
	    }

	    // --- Helpers ---

	    private void selectDropdownOption(String text) throws InterruptedException {
	        Thread.sleep(2500);
	        WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//span[contains(.,'" + text + "')]")
	        ));
	        jsClick(option);
	    }

	    private void jsClick(WebElement element) {
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	    }
	}
	


