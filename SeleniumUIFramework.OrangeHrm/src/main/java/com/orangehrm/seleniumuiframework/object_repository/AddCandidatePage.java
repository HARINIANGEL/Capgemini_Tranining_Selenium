package com.orangehrm.seleniumuiframework.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orangehrm.seleniumuiframework.generic_utility.ActionHelper;

public class AddCandidatePage {
	WebDriver driver;
	ActionHelper ah;
	public AddCandidatePage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
		ah=new ActionHelper(driver);
	}
	//Add Button
	@FindBy(css="[class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement addButton;
	
	//First Name
	@FindBy(name="firstName")
	private WebElement firstNameTF;
	
	//Middle Name
	@FindBy(name="middleName")
	private WebElement middleNameTF;
	
	//Last Name
	@FindBy(name="lastName")
	private WebElement lastNameTF;
	
	//Vacancy DropDown
	@FindBy(css="[class='oxd-select-text-input']")
	private WebElement vacancyDropDown;
	
	//Email input field
	@FindBy(xpath="//label[text()='Email']/..//..//input")
	private WebElement EmailTF;
	
	//Contact Number input field
	@FindBy(xpath="//label[text()='Contact Number']/..//..//input")
	private WebElement contactNumberTF;
	
	//Resume File Upload
	@FindBy(xpath="//input[@type='file']")
	private WebElement resumeFileUpload;
	
	//Date
	@FindBy(xpath="//label[text()='Date of Application']/../..//input")
	private WebElement dateOfApplicationField;
	
	//Notes
	@FindBy(tagName = "textarea")
	private WebElement notesTA;
	
	//Keywords
	@FindBy(xpath="//lable[text()='Keywords']/../..//input")
	private WebElement keywordsTF;
	
	//Consent Checkbox
	@FindBy(xpath="//input[@type='checkbox']")
	private WebElement consentCheckBox;
	
	//Save Button
	@FindBy(xpath="//button[@type='submit']")
	private WebElement saveButton;
	
	//Cancel Button
	@FindBy(xpath="//button[@type='button' and contains(.,'Cancel')]")
	private WebElement cancelButton;


	public WebElement getFirstNameTF() {
		return firstNameTF;
	}

	public void setFirstNameTF(String firstName) {
		getFirstNameTF().sendKeys(firstName);
	}

	public WebElement getMiddleNameTF() {
		return middleNameTF;
	}

	public void setMiddleNameTF(String middleName) {
		getMiddleNameTF().sendKeys(middleName);
	}

	public WebElement getLastNameTF() {
		return lastNameTF;
	}

	public void setLastNameTF(String lastName) {
		getLastNameTF().sendKeys(lastName);
	}

	public WebElement getVacancyDropDown() {
		return vacancyDropDown;
	}

	public void clickVacancyDropDown() {
		getVacancyDropDown().click();
	}

	public WebElement getEmailTF() {
		return EmailTF;
	}

	public void setEmailTF(String email) {
		getEmailTF().sendKeys(email);
	}

	public WebElement getContactNumberTF() {
		return contactNumberTF;
	}

	public void setContactNumberTF(String number) {
		getContactNumberTF().sendKeys(number);
	}

	public WebElement getResumeFileUpload() {
		return resumeFileUpload;
	}

	public void setResumeFileUpload(String filePath) {
		getResumeFileUpload().sendKeys(filePath);
	}

	public WebElement getDateOfApplicationField() {
		return dateOfApplicationField;
	}

	public void setDateOfApplicationField(String date) {
		getDateOfApplicationField().sendKeys(date);
	}
	
	public WebElement getKeywordsTF() {
		return keywordsTF;
	}

	public void setKeywordsTF(String keywords) {
		getKeywordsTF().sendKeys(keywords);
	}

	public WebElement getConsentCheckBox() {
		return consentCheckBox;
	}

	public void clickConsentCheckBox() {
		getConsentCheckBox().click();
	}

	public WebElement getSaveButton() {
		return saveButton;
	}

	public void clickSaveButton() {
		getSaveButton().click();
	}

	public WebElement getCancelButton() {
		return cancelButton;
	}

	public void clickCancelButton() {
		getCancelButton().click();
	}
	
	//Business Logic
	
	public void addCandidateDetails(String firstName, String middleName,String lastName, String email, String contact, String filePath, String dateOfApplication)
	{
		setFirstNameTF(firstName);
		setMiddleNameTF(middleName);
		setLastNameTF(lastName);
		ah.navigateDropDown(getVacancyDropDown(), 3, 3);
		setEmailTF(email);
		setContactNumberTF(contact);
		setResumeFileUpload(filePath);
		setDateOfApplicationField(dateOfApplication);
		clickSaveButton();
		
	}

}
