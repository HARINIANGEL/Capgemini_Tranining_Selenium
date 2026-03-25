package com.orangehrm.seleniumuiframework.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddVacancypage {
	WebDriver driver;

	public AddVacancypage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath = "//label[.='Vacancy Name']/../..//input")
	private WebElement vacancyNameTextField;
	
	@FindBy(xpath = "//label[.='Job Title']/../..//i")
	private WebElement jobTitle;
	
	@FindBy(css = "[placeholder='Type description here']")
	private WebElement descriptionTextField;
	
	@FindBy(css = "[placeholder='Type for hints...']")
	private WebElement hiringManagerTextField;
	
	@FindBy(xpath = "//label[.='Number of Positions']/../..//input")
	private WebElement NoOfPositionsTextField;
	
	@FindBy(xpath = "//button[.=' Save ']")
	private WebElement saveBtn;

	

	public WebElement getVacancyNameTextField() {
		return vacancyNameTextField;
	}

	public void setVacancyNameTextField(String vacancyNameTextField) {
		getVacancyNameTextField().sendKeys(vacancyNameTextField);
	}

	public WebElement getJobTitle() {
		return jobTitle;
	}

	public void setJobTitle(String jobTitle) {
		getJobTitle().sendKeys(jobTitle);
	}

	public WebElement getDescriptionTextField() {
		return descriptionTextField;
	}

	public void setDescriptionTextField(String descriptionTextField) {
		getDescriptionTextField().sendKeys(descriptionTextField);
	}

	public WebElement getHiringManagerTextField() {
		return hiringManagerTextField;
	}

	public void setHiringManagerTextField(String hiringManagerTextField) {
		getHiringManagerTextField().sendKeys(hiringManagerTextField);
	}

	public WebElement getNoOfPositionsTextField() {
		return NoOfPositionsTextField;
	}

	public void setNoOfPositionsTextField(String noOfPositionsTextField) {
		getNoOfPositionsTextField().sendKeys(noOfPositionsTextField);
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public void setSaveBtn() {
		getSaveBtn().click();
	}
	
	
	

}
