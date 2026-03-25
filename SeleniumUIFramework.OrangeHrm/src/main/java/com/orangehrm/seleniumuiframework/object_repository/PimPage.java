package com.orangehrm.seleniumuiframework.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PimPage {
	WebDriver driver;

	public PimPage(WebDriver driver) {

		PageFactory.initElements(driver, this);

	}

	@FindBy(css = "[class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement addButton;

	// Configuration DropDown
	@FindBy(xpath = "//span[text()='Configuration ']")
	private WebElement configurationDropDown;
	
	//Optional Fields
		@FindBy(linkText = "Optional Fields")
		private WebElement optionalFields;
		
		//Custom Fields
		@FindBy(linkText = "Custom Fields")
		private WebElement customFields;
		
		//Termination Reasons
		@FindBy(linkText = "Termination Reasons")
		private WebElement terminationReasonsLink;

	public WebElement getAddButton() {
		return addButton;
	}

	public void ClickAddButton() {
		getAddButton().click();

	}
	public WebElement getOptionalFields() {
		return optionalFields;
	}

	public void clickOptionalFields() {
		 getOptionalFields().click();
	}

	public WebElement getCustomFields() {
		return customFields;
	}

	public void clickCustomFields() {
		getCustomFields().click();
	}

	public WebElement getTerminationReasonsLink() {
		return terminationReasonsLink;
	}

	public void clickTerminationReasonsLink() {
		getTerminationReasonsLink().click();
	}
	public WebElement getConfigurationDropDown() {
		return configurationDropDown;
	}

	public void clickConfigurationDropDown() {
		getConfigurationDropDown().click();
	}

}
