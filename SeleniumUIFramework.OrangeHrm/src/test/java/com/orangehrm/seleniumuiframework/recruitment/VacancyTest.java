package com.orangehrm.seleniumuiframework.recruitment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class VacancyTest {
	WebDriver driver = null;

	@Test(priority = 0)
	public void launchingBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

	}

	@Test(priority = 1, dependsOnMethods = "launchingBrowser")
	public void logIn() {
		// Enter valid credentials
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.cssSelector("[type='submit']")).click();
		// Verification
		WebElement dashboard = driver
				.findElement(By.cssSelector("[class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']"));
		if (dashboard.isDisplayed()) {
			Reporter.log("Login success", true);
		} else {
			Reporter.log("Login Fail", true);
		}

	}

	@Test(priority = 2, dependsOnMethods = "logIn")
	public void clickOnRecruitment() {

		// clicking on the recruitment module
		driver.findElement(By.cssSelector("[href=\"/web/index.php/recruitment/viewRecruitmentModule\"]")).click();
		// verifying

		// navigating to vacancy
		driver.findElement(By.linkText("Vacancies")).click();
	}

	@Test(priority = 3, dependsOnMethods = "clickOnRecruitment")
	public void addDetails() throws InterruptedException {

		// Clicking on add button
		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")).click();
		// Fill the vacancy name
		driver.findElement(By.xpath("//label[text()='Vacancy Name']/../..//input")).sendKeys("Testerr1");
		// fill the job title
		driver.findElement(
				By.xpath("//label[text()='Job Title']/../..//div[@class='oxd-select-text oxd-select-text--active']"))
				.click();
		driver.findElement(By.xpath("//span[text()='Automaton Tester']")).click();
		// fill the job description
		driver.findElement(By.tagName("textarea")).sendKeys("Job Vacant");
		// fill the hiring manager
		driver.findElement(By.xpath("//label[text()='Hiring Manager']/../..//input")).sendKeys("Rahul");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//label[text()='Hiring Manager']/../..//input")).sendKeys(Keys.DOWN, Keys.ENTER);
		// fill the number of positions
		driver.findElement(By.xpath("//label[text()='Number of Positions']/../..//input")).sendKeys("3");
		// click on save button
		driver.findElement(By.cssSelector("[type='submit']")).click();
	}

	@Test(priority = 4, dependsOnMethods = "logIn")
	public void logOut() throws InterruptedException {
		Thread.sleep(3000);
		// click on the profile tab
		driver.findElement(By.cssSelector("[class='oxd-userdropdown-tab']")).click();
		// click on logout
		driver.findElement(By.linkText("Logout")).click();
	}

}
