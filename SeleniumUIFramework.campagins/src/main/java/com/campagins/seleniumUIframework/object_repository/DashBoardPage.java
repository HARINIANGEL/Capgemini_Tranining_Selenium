package com.campagins.seleniumUIframework.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashBoardPage {
	WebDriver driver;
	public  DashBoardPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath = "//a[text()='Campaigns']")
	private WebElement campaignLink;
	
	@FindBy(css = "[class='user-icon']")
	private WebElement userIcon;
	
	@FindBy(linkText = "Logout")
	private WebElement logoutBtn;
	
	
	public WebElement getCampaignLink() {
		return campaignLink;
	}
	public void clickCampaignLink() {
		getCampaignLink().click();
	}
	public WebElement getUserIcon() {
		return userIcon;
	}

	public void clickUserIcon() {
		getUserIcon().click();
	}

	public WebElement getLogoutBtn() {
		return logoutBtn;
	}

	public void clickLogoutBtn() {
		getLogoutBtn().click();
	}
	 public void logoutCampagin() {
		 clickUserIcon();
		 clickLogoutBtn();
	 }

}
