package com.orangehrm.seleniumuiframework.pimmodule;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.orangehrm.seleniumuiframework.object_repository.AddEmployeePage;
import com.orangehrm.seleniumuiframework.object_repository.DashBoardPage;
import com.orangehrm.seleniumuiframework.object_repository.LoginPage;
import com.orangehrm.seleniumuiframework.object_repository.PimPage;

public class AddEmployeeTest {
	WebDriver driver;
	
	
	@Test
	public void addNewEmployee() {
	    driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		LoginPage lp=new LoginPage(driver);
		DashBoardPage dpb=new DashBoardPage(driver);
		PimPage pim=new PimPage(driver);
		AddEmployeePage aemp=new AddEmployeePage(driver);
	//	JavascriptExecutor js=(JavascriptExecutor) driver;
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		//login
		lp.login("Admin", "admin123");
		//PIM
		dpb.ClickPimLink();
		pim.ClickAddButton();
		//addemp
		wait.until(ExpectedConditions.elementToBeClickable(aemp.getCreateLogindetailsBtn()));
		aemp.addEmployee("pikachuu","doremon", "A", "12345");
	//	js.executeScript("arguments[0].click()",aemp.getCreateLogindetailsBtn());
	
		//after toggle
		wait.until(ExpectedConditions.visibilityOf(aemp.getUserName()));
		aemp.createCredentials("user1", "Pass@123");
		
//		driver.findElement(By.name("username")).sendKeys("Admin");
//		driver.findElement(By.name("password")).sendKeys("admin123");
//		driver.findElement(By.cssSelector("[type='submit']")).click();
//		
//		//PIM
//		driver.findElement(By.xpath("//span[.='PIM']")).click();
//		driver.findElement(By.cssSelector("[class='oxd-button oxd-button--medium oxd-button--secondary']")).click();
//		
//		//add Employeemodule
//		driver.findElement(By.name("firstName")).sendKeys("pokemon");
//		driver.findElement(By.name("middleName")).sendKeys("doremon");
//		driver.findElement(By.name("lastName")).sendKeys("pikachu");
//		driver.findElement(By.xpath("//label[.='Employee Id']/parent::div/following::div/child::input")).sendKeys("140");
//		
//		//enable the button
//		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
//		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.cssSelector("[class='oxd-switch-wrapper']")))).click();
//				
//		//enter the details
//		driver.findElement(By.xpath("//label[.='Username']/parent::div/following::div/child::input")).sendKeys("smile");
//		driver.findElement(By.xpath("//label[.='Password']/parent::div/following::div/child::input")).sendKeys("Angel@2005");
//		driver.findElement(By.xpath("//label[.='Confirm Password']/parent::div/following::div/child::input")).sendKeys("Angel@2005");
//				
//		//click the save button
//		driver.findElement(By.cssSelector("[type='submit']")).click();
	}

}
