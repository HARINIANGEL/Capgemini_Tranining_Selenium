package com.orangehrm.seleniumuiframework.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddEmployeePage {
	WebDriver driver;
	public  AddEmployeePage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		
	}

	@FindBy(name="firstName")
	private WebElement firstName;
	
	@FindBy(name="middleName")
	private WebElement middlename;
	
	@FindBy(name="lastName")
	private WebElement lastName;
	
	@FindBy(xpath="//label[.='Employee Id']//../..//input")
	private WebElement empId;
	
	@FindBy(css="[class='oxd-switch-input oxd-switch-input--active --label-right']")
	private WebElement createLogindetailsBtn;
	
	@FindBy(xpath = "//label[.='Username']/../..//input")
	private WebElement userName;
	
	@FindBy(xpath = "//label[.='Password']/../..//input")
	private WebElement password;
	
	@FindBy(xpath = "//label[.='Confirm Password']/../..//input")
	private WebElement confirmPassword;
	
	@FindBy(xpath="//button[.=' Save ']")
	private WebElement saveBtn;

	public WebElement getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstname) {
		getFirstName().sendKeys(firstname);
	}

	public WebElement getMiddlename() {
		return middlename;
	}

	public void setMiddlename(String middlename) {
		getMiddlename().sendKeys(middlename);
	}

	public WebElement getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
	    getLastName().sendKeys(lastName);
	}

	public WebElement getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) 
	{
		getEmpId().clear();
		getEmpId().sendKeys(empId);
	}

	public WebElement getCreateLogindetailsBtn() {
		return createLogindetailsBtn;
	}

	public void ClickCreateLogindetailsBtn() {
		getCreateLogindetailsBtn().click();
	}

	public WebElement getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		getUserName().sendKeys(userName);
	}

	public WebElement getPassword() {
		return password;
	}

	public void setPassword(String password) {
	    getPassword().sendKeys(password);
	}

	public WebElement getConfirmPassword() {
		return confirmPassword;
	}

	public void setConfirmPassword(String confirmPassword) {
	    getConfirmPassword().sendKeys(confirmPassword);
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public void ClickSaveBtn() {
		getSaveBtn().click();
	}
	
	//business logic to add employee
	public void addEmployee(String FirstName,String middleName, String LastName,String empId) {
		setFirstName(FirstName);
		setMiddlename(middleName);
		setLastName(LastName);
		setEmpId(empId);
		ClickCreateLogindetailsBtn();
		
	
	}
	//create crendentials
	public void createCredentials(String username,String password) {
		setUserName(username);
		setPassword(password);
		setConfirmPassword(password);
		ClickSaveBtn();
	}
}
