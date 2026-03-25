package com.orangehrm.seleniumuiframework.generic_utility;

import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	WebDriver driver;
	WebDriverWait wait;
	
	public WebDriverUtility(WebDriver driver) {
		this.driver=driver;
	}

	// Manage
	// Maximize
	public void configMaximizedBrowser() {
		driver.manage().window().maximize();
	}

	// Minimize
	public void configMinimizedBrowser() {
		driver.manage().window().minimize();
	}

	// fullScreen
	public void configFullScreenBrowser() {
		driver.manage().window().fullscreen();
	}

	// get size
	public Dimension fetchBrowserSize() {
		Dimension dimension = driver.manage().window().getSize();
		return dimension;
	}

	// set Size
	public void configBrowserSize(int width, int height) {
		driver.manage().window().setSize(new Dimension(width, height));
	}

	// getPosition
	public Point fetchBrowserCoordinates() {
		Point point = driver.manage().window().getPosition();
		return point;

	}

	// setPosition
	public void configBrowserPosition(int x, int y) {
		driver.manage().window().setPosition(new Point(x, y));
	}

	// Navigate
	// Navigate to
	public void navigateToApplication(String fullUrl) {
		driver.navigate().to(fullUrl);
	}

	// forward
	public void navigateForward() {
		driver.navigate().forward();
	}

	// back
	public void navigateBack() {
		driver.navigate().back();
	}

	// Refresh
	public void refreshCurrentPage() {
		driver.navigate().refresh();
	}

	// Get
	public void enterUrl(String Url) {
		driver.get(Url);
	}

	// Get Title
	public String fetchApplicationTitle() {
		String title = driver.getTitle();
		return title;
	}

	// Get Current Url
	public String fetchApplicationUrl() {
		String url = driver.getCurrentUrl();
		return url;
	}

	// close
	public void closingBrowserTab() {
		driver.close();
	}

	// quit
	public void closingBrowserWindow() {
		driver.quit();
	}

	// timeouts
	// implicitWait
	public void waitForElementsToLoad(long timeInSeconds) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeInSeconds));
	}

	// ExplicitWait
	// visibility Of element
	public void waitTillTheElementsToBeVisible(WebElement element, long MaximumTimeToWait) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(MaximumTimeToWait));
		wait.until(ExpectedConditions.visibilityOf(element));

	}

	// Elements To Be Clickable
	public void waitTillTheElementsToBeClickable(WebElement element, long MaximumTimeToWait) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(MaximumTimeToWait));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	// PopUps
	// Alert
	public void clickOnAccept() {
		driver.switchTo().alert().accept();
	}

	// Confirmation
	public void clickOnDismiss() {
		driver.switchTo().alert().dismiss();
	}

	// prompt
	public void typeMessageInJavaScriptPopUp(String text) {
		driver.switchTo().alert().sendKeys(text);
	}

	public void printJavaScriptPopUpMessage() {
		System.out.println(driver.switchTo().alert().getText());
	}
	// child Window Switching
//	public void ChildWindowHandling(String childWindowUrl) {
//		String parentID=driver.getWindowHandle();
//		driver.switchTo().window(childWindowUrl);
//		if(parentID.equals(childWindowUrl)) {
//			System.out.println("validated");
//		}
//		else {
//			System.out.println("not validated");
//		}

	public void windowSwitchingByTitle(String childApplicationTitle) {
		String ParentId = driver.getWindowHandle();
		Set<String> childIds = driver.getWindowHandles();
		childIds.remove(ParentId);
		for (String child : childIds) {
			driver.switchTo().window(child);
			String title = driver.getTitle();
			if (title.contains(childApplicationTitle)) {
				break;
			}

		}
	}
	
	public void windowSwitchingByUrl(String childApplicationUrl) {
		String ParentId = driver.getWindowHandle();
		Set<String> childIds = driver.getWindowHandles();
		childIds.remove(ParentId);
		for (String child : childIds) {
			driver.switchTo().window(child);
			String title = driver.getCurrentUrl();
			if (title.contains(childApplicationUrl)) {
				break;
			}

		}
	}

	// Frames
	public void switchToFrameByIndex(int indexNo) {
		driver.switchTo().frame(indexNo);
	}
	public void switchToFrameByIdOrName(String NameOrId) {
		driver.switchTo().frame(NameOrId);
	}
	public void switchToFrameByFrameElement(WebElement frameElement) {
		driver.switchTo().frame(frameElement);
	}
    public void switchBackTheControlToPreviousFrame() {
    	driver.switchTo().parentFrame();
    }
    public void switchBackTheControlToMainFrame() {
    	driver.switchTo().defaultContent();
    }


}
