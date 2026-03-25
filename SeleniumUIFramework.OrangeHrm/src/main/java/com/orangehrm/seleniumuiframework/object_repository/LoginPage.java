package com.orangehrm.seleniumuiframework.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	public  LoginPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		
	}
	
	//user name text field
	@FindAll({@FindBy(name="username"),@FindBy(css="[placeholder='Username']")})
	 private WebElement userName;
	
	//password text field
	@FindAll({@FindBy(name="password"),@FindBy(css="[placeholder='password']")})
	private WebElement password;
	
	//login button
	@FindBy(css="[type='submit']")
	private WebElement loginBtn;
	
	//Forgot Password
	@FindBy(xpath="//p[.='Forgot your password? ']")
	private WebElement forgotpwd;
	
	//navigate to linkdin link
	@FindBy(xpath="[href='https://www.linkedin.com/company/orangehrm/mycompany/']")
	private WebElement linkdinLink;
	
	//navigate to FaceBook link
	@FindBy(xpath="[href='https://www.facebook.com/OrangeHRM/']")
	private WebElement facebookLink;
	
	//navigate to Twitter link
	@FindBy(xpath="href=\"https://twitter.com/orangehrm?lang=en\"")
	private WebElement TwitterLink;
	
	//navigate to YouTube Link
	@FindBy(xpath="href=\"https://www.youtube.com/c/OrangeHRMInc\"")
	private WebElement youtubeLink;

	public WebElement getUserName() {
		return userName;
	}

	public void setUserName(String validUserName) {
		getUserName().sendKeys(validUserName);
	}

	public WebElement getPassword() {
		return password;
	}

	public void setPassword(String validPassword) {
		getPassword().sendKeys(validPassword);
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}

	public void clickLoginBtn() {
		getLoginBtn().click();
	}

	public WebElement getForgotpwd() {
		return forgotpwd;
	}

	public void ClickForgotpwd() {
		getForgotpwd().click();
	}

	public WebElement getLinkdinLink() {
		return linkdinLink;
	}

	public void clickLinkdinLink() {
		getLinkdinLink().click();
	}

	public WebElement getFacebookLink() {
		return facebookLink;
	}

	public void ClickFacebookLink() {
		getFacebookLink().click();
	}

	public WebElement getTwitterLink() {
		return TwitterLink;
	}

	public void ClickTwitterLink() {
		getTwitterLink().click();
	}

	public WebElement getYoutubeLink() {
		return youtubeLink;
	}

	public void ClickYoutubeLink() {
		getYoutubeLink().click();
	}
	
	
	//business logic
	//login
	public void login(String validUserName,String ValidPassword) {
		setUserName(validUserName);
		setPassword(ValidPassword);
		clickLoginBtn();
	}
	
	

}
