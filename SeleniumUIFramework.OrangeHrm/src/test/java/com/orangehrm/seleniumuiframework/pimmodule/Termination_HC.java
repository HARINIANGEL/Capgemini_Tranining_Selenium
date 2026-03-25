package com.orangehrm.seleniumuiframework.pimmodule;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;
import  org.testng.Assert;

public class Termination_HC {
	WebDriver driver=null;
	@Test(priority=0)
	public void launchingBrowser()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	}
	@Test(priority=1, dependsOnMethods = "launchingBrowser")
	public void logIn()
	{
		//Enter valid credentials
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.cssSelector("[type='submit']")).click();
		//Verification
		WebElement dashboard=driver.findElement(By.cssSelector("[class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']"));
		if(dashboard.isDisplayed())
		{
			Reporter.log("Login success",true);
		}
		else
		{
			Reporter.log("Login Fail",true);
		}
			
	}
	@Test(priority=2,dependsOnMethods = "logIn")
	public void clickingOnPIM()
	{
		//clicking on the pim link
		driver.findElement(By.cssSelector("[href='/web/index.php/pim/viewPimModule']")).click();
		//Verification
		WebElement pimModule=driver.findElement(By.xpath("//h6[@class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module' and text()='PIM']"));
		if(pimModule.isDisplayed())
		{
			Reporter.log("Navigated To PIM successfully",true);
		}
		else
		{
			Reporter.log("Navigation failed",true);
		}
	}
	@Test(priority=3)
	public void addTerminationReason()
	{
		driver.findElement(By.xpath("//span[contains(text(),'Config')]")).click();
		driver.findElement(By.linkText("Termination Reasons")).click();
		driver.findElement(By.cssSelector("[class=\"oxd-button oxd-button--medium oxd-button--secondary\"]")).click();
		String reason="Reason111";
		driver.findElement(By.xpath("//label[text()='Name']/../..//input")).sendKeys(reason);
		driver.findElement(By.cssSelector("[type=\"submit\"]")).click();
		List<WebElement> listOfReasons=driver.findElements(By.xpath("//div[@data-v-6c07a142]"));
		boolean isFound=false;
		for(WebElement rea: listOfReasons)
		{
			if(rea.getText().equals(reason))
			{
				isFound=true;
				break;
			}
		}
	    Assert.assertTrue(isFound);
	}
	
	@Test(priority=4, dependsOnMethods = "logIn")
	public void logOut() throws InterruptedException
	{
		Thread.sleep(3000);
		//click on the profile tab
		driver.findElement(By.cssSelector("[class='oxd-userdropdown-tab']")).click();
		//click on logout
		driver.findElement(By.linkText("Logout")).click();
	}
	

}
