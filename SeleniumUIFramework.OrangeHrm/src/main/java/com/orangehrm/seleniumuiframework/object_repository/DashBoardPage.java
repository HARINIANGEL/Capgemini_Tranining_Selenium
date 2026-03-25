package com.orangehrm.seleniumuiframework.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashBoardPage {
	WebDriver driver;
	public  DashBoardPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		
	}
	//PIM Module
	@FindBy(linkText="PIM")
	private WebElement pimLink;
	
	@FindBy(linkText="Recruitment")
	private WebElement recruitmentLink;
	
	@FindBy(css="[class='oxd-userdropdown-tab']")
	private WebElement logoutDropDown;
	
	@FindBy(linkText = "Logout")
	private WebElement logoutBtn;
	
	@FindBy(linkText="Admin")
	private WebElement adminLink;
	
	@FindBy(linkText="Leave")
	private WebElement leaveLink;
	
	@FindBy(linkText = "Time")
	private WebElement timeLink;
	
	@FindBy(linkText="Directory")
	private WebElement directoryLink;
	
	@FindBy(linkText = "Maintenance")
	private WebElement maintenanceLink;
	
	@FindBy(linkText = "Claim")
	private WebElement claimLink;
	
	@FindBy(linkText = "Buzz")
	private WebElement buzzLink;
	
	
	public WebElement getLogoutBtn() {
		return logoutBtn;
	}

	public void clickLogoutBtn() {
		getLogoutBtn().click();
	}

	public WebElement getRecruitmentLink() {
		return recruitmentLink;
	}

	public void clickRecruitmentLink() {
		getRecruitmentLink().click();
	}
	

	public WebElement getPimLink() {
		return pimLink;
	}

	public void ClickPimLink() {
		getPimLink().click();
	}

	public WebElement getLogoutDropDown() {
		return logoutDropDown;
	}

	public void clickLogoutDropDown() {
		getLogoutDropDown().click();
	}
	
	public WebElement getAdminLink() {
		return adminLink;
	}

	public void clickAdminLink() {
		getAdminLink().click();
	}

	public WebElement getLeaveLink() {
		return leaveLink;
	}

	public void clickLeaveLink() {
		getLeaveLink().click();
	}

	public WebElement getTimeLink() {
		return timeLink;
	}

	public void clickTimeLink(WebElement timeLink) {
		getTimeLink().click();
	}

	public WebElement getDirectoryLink() {
		return directoryLink;
	}

	public void setDirectoryLink(WebElement directoryLink) {
		this.directoryLink = directoryLink;
	}

	public WebElement getMaintenanceLink() {
		return maintenanceLink;
	}

	public void setMaintenanceLink(WebElement maintenanceLink) {
		this.maintenanceLink = maintenanceLink;
	}

	public WebElement getClaimLink() {
		return claimLink;
	}

	public void setClaimLink(WebElement claimLink) {
		this.claimLink = claimLink;
	}

	public WebElement getBuzzLink() {
		return buzzLink;
	}

	public void setBuzzLink(WebElement buzzLink) {
		this.buzzLink = buzzLink;
	}
	public void logout() {
		clickLogoutDropDown();
		clickLogoutBtn();
	}

}
