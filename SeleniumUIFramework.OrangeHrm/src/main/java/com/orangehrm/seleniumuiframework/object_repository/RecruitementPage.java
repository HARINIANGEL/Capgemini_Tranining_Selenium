package com.orangehrm.seleniumuiframework.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RecruitementPage {
	WebDriver driver;
	public RecruitementPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(linkText = "Vacancies")
	private WebElement vacancyField;
	
	public WebElement getVacancyLink() {
		return vacancyField;
	}
	
	public void clickVacancyLink() {
		getVacancyLink().click();
	}

}
