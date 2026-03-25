package com.orangehrm.seleniumuiframework.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TerminationPage {
	WebDriver driver;

	public TerminationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// add button
	@FindBy(css = "[class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement addButton;
	
	// Name Text Field
	@FindBy(xpath = "//label[text()='Name']/../..//input")
	private WebElement nameTextField;
	
	// Submit Button
	@FindBy(css = "[type='submit']")
	private WebElement submitButton;

	public WebElement getAddButton() {
		return addButton;
	}

	public void clickAddButton() {
		addButton.click();
	}

	public WebElement getNameTextField() {
		return nameTextField;
	}

	public void setNameTextField(String reason) {
		getNameTextField().sendKeys(reason);
	}

	public WebElement getSubmitButton() {
		return submitButton;
	}

	public void clickSubmitButton() {
		getSubmitButton().click();
	}

	public void addReason(String reason) {
		setNameTextField(reason);
		clickSubmitButton();
	}

}
