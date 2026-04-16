package com.orangehrm.seleniumuiframework.generic_utility;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionHelper {
	WebDriver driver;
	Actions act;

	public ActionHelper(WebDriver driver) {
		this.driver = driver;
		this.act = new Actions(driver);

	}

	// MoveToElement and Click
	public void clickOnElement(WebElement element) {
		act.moveToElement(element).click().perform();
	}

	public void navigateDropDown(WebElement element, int downArrowIndex, long timeInSec) {
		act.click(element).pause(Duration.ofSeconds(timeInSec));
		for (int i = 0; i < downArrowIndex; i++) {
			act.keyDown(Keys.DOWN).keyUp(Keys.DOWN).perform();
		}
		act.keyDown(Keys.ENTER).keyUp(Keys.DOWN).perform();
	}

	public void scrollDownAutoSuggestions(WebElement element, String text, long timeInSec, int downArrowIndex) {
		act.sendKeys(element, text).pause(Duration.ofSeconds(timeInSec)).perform();
		for (int i = 0; i < downArrowIndex; i++) {
			act.keyDown(Keys.DOWN).keyUp(Keys.DOWN).perform();
		}
		act.keyDown(Keys.ENTER).keyUp(Keys.DOWN).perform();

	}
}
