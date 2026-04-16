package com.campagins.seleniumUIframework.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaginPage {
	WebDriver driver;
	public CreateCampaginPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath = "//span[.='Create Campaign']")
	private WebElement createcampagin;
	
	@FindBy(name = "campaignName")
	private WebElement campaignName;
	
	@FindBy(name = "targetSize")
	private WebElement targetSize;
	
	@FindBy(xpath = "//button[.='Create Campaign']")
	private WebElement createBtn;
	
	@FindBy(css = "[role='alert']")
	private WebElement verification;
	
	public WebElement getCreatcampagin() {
		return createcampagin;
	}
	public void clickCreatcampagin() {
		getCreatcampagin().click();
	}
	
	public WebElement getCampaignName() {
		return campaignName;
	}
	public void setCampaignName(String campaignName) {
		getCampaignName().sendKeys(campaignName);;
	}
	
	public WebElement getTargetSize() {
		return targetSize;
	}
	public void setTargetSize(String targetSize) {
		getTargetSize().sendKeys(targetSize);;
	}
	public WebElement getCreateBtn() {
		return createBtn;
	}
	public void clickCreateBtn() {
		getCreateBtn().click();
	}
	public WebElement getVerification() {
		return verification;
	}
	public void setVerification(WebElement verification) {
		this.verification = verification;
	}
	

}
