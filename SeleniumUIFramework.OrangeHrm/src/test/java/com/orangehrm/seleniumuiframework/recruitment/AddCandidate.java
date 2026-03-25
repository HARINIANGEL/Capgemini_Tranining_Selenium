package com.orangehrm.seleniumuiframework.recruitment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class AddCandidate {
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
	public void addCandidateDetails() {

		// clicking on the recruitment module
		driver.findElement(By.cssSelector("[href=\"/web/index.php/recruitment/viewRecruitmentModule\"]")).click();
		// clicking on the add button
		driver.findElement(By.cssSelector("[class=\"oxd-button oxd-button--medium oxd-button--secondary\"]")).click();
		// Enter the details
		driver.findElement(By.name("firstName")).sendKeys("Sherlock");
		driver.findElement(By.name("middleName")).sendKeys("Genius");
		driver.findElement(By.name("lastName")).sendKeys("Holmes");
		driver.findElement(By.cssSelector("[class=\"oxd-select-text oxd-select-text--focus\"]")).click();
		driver.findElement(By.xpath("//span[text()='Payroll Administrator']")).click();
		driver.findElement(By.xpath("//label[text()='Email']/../..//input")).sendKeys("sherlock@gmail.com");
		driver.findElement(By.xpath("//label[text()='Contact Number']/../..//input")).sendKeys("123456712345");
		driver.findElement(By.xpath("//label[text()='Resume']/../..//input"))
				.sendKeys("\"C:\\Users\\haris\\OneDrive\\Desktop\\Resume.pdf\"");
		driver.findElement(By.xpath("//label[text()='Date of Application']/../..//input")).sendKeys("2026-14-03");
		driver.findElement(By.cssSelector("[type='submit']")).click();

	}

	@Test(priority = 3)
	public void verifyCandidateRecord() {
		driver.findElement(By.linkText("Candidate")).click();
		driver.findElement(By.xpath("//label[text()='Job Title']/../..//div[@class=\"oxd-select-wrapper\"]")).click();
		driver.findElement(By.xpath("//div[@class=\"oxd-select-text-input\" and text()='Payroll Administrator']"))
				.click();
		driver.findElement(By.xpath("//label[text()='Vacancy']/../..//div[@class=\"oxd-select-wrapper\"]")).click();
		driver.findElement(By.xpath("//span[text()='Payroll Administrator']"));
		driver.findElement(By.xpath("//label[text()='Hiring Manager']/../..//div[@class=\"oxd-select-wrapper\"]"))
				.click();
		driver.findElement(By.xpath("//label[text()='Hiring Manager']/../..//div[@class=\"oxd-select-wrapper\"]"))
				.sendKeys(Keys.DOWN, Keys.ENTER);
		driver.findElement(By.xpath("//label[text()='Date of Application']/../..//input")).sendKeys("2026-14-03");
		driver.findElement(By.cssSelector("[type='submit']")).click();
	}

}
