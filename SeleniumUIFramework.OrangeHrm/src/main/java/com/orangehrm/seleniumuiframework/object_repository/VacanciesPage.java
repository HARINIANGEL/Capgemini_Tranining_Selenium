package com.orangehrm.seleniumuiframework.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VacanciesPage {
   WebDriver driver;
	
	public  VacanciesPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(css = "[class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement addbutton;

	public WebElement getAddbutton() {
		return addbutton;
	}
	public void clickAddbutton() {
		getAddbutton().click();
	}
	
	

}
