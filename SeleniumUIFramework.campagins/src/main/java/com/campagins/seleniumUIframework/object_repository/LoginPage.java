package com.campagins.seleniumUIframework.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	public LoginPage(WebDriver driver){
		PageFactory.initElements(driver,this);
	}
	@FindBy(name = "username")
	private WebElement username;
	
	@FindBy(name="password")
	private WebElement password;
	
	@FindBy(css = "[type='submit']")
	private WebElement signinbtn;
	
	public WebElement getUsername() {
		return username;
	}

	public void setUsername(String validUsername) {
		getUsername().sendKeys(validUsername);
	}

	public WebElement getPassword() {
		return password;
	}

	public void setPassword(String  validPassword) {
		getPassword().sendKeys(validPassword);
	}

	public WebElement getSigninbtn() {
		return signinbtn;
	}

	public void clickSigninbtn() {
		getSigninbtn().click();
	}
	
	public void login(String userName,String Password) {
		setUsername(userName);
		setPassword(Password);
		clickSigninbtn();
	}

}
