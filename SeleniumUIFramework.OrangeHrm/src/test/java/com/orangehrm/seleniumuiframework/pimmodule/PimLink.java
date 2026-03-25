package com.orangehrm.seleniumuiframework.pimmodule;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class PimLink {
	WebDriver driver;

	@Test(priority = 0)
	public void logIn() {
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[.=' Login ']")).click();

	}
	@Test(dependsOnMethods = "logIn")
	public void pim() {
		driver.findElement(By.xpath("//span[.='PIM' and @class='oxd-text oxd-text--span oxd-main-menu-item--name']")).click();
		driver.findElement(By.xpath("//button[text()=' Add ']")).click();
		driver.findElement(By.name("firstName")).sendKeys("pokemon");
		driver.findElement(By.name("middleName")).sendKeys("doremon");
		driver.findElement(By.name("lastName")).sendKeys("pikachu");
		driver.findElement(By.xpath("//label[.='Employee Id']/parent::div/following::div/child::input")).sendKeys("140");
		
		//enable the button
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.cssSelector("[class='oxd-switch-wrapper']")))).click();
		
		//enter the details
		driver.findElement(By.xpath("//label[.='Username']/parent::div/following::div/child::input")).sendKeys("smile");
		driver.findElement(By.xpath("//label[.='Password']/parent::div/following::div/child::input")).sendKeys("Angel@2005");
		driver.findElement(By.xpath("//label[.='Confirm Password']/parent::div/following::div/child::input")).sendKeys("Angel@2005");
		
		//click the save button
		driver.findElement(By.cssSelector("[type='submit']")).click();
		
		
	}
	@Test(dependsOnMethods = "pim")
	public void adminTest() throws InterruptedException {
	driver.findElement(By.xpath("//span[.='Admin']")).click();
	
	driver.findElement(By.xpath("//label[.='Username']/../..//input")).sendKeys("msd07");
	
	driver.findElement(By.xpath("//label[.='User Role']/../../div[.='-- Select --']")).click();
	driver.findElement(By.xpath("//div[@role='listbox']//span[text()='Admin']")).click();
	
	driver.findElement(By.cssSelector("[placeholder=\'Type for hints...\']")).sendKeys("Mahe");
	Thread.sleep(2000);
	driver.findElement(By.xpath("(//div[@role='listbox']//div)[1]")).click();
	
	driver.findElement(By.xpath("//label[.='Status']/../../div[.='-- Select --']")).click();
	driver.findElement(By.xpath("//div[@role='listbox']//span[text()='Enabled']")).click();
	
	//logout
	driver.findElement(By.className("oxd-userdropdown-name")).click();
	driver.findElement(By.xpath("//a[.='Logout']")).click();
	}
}