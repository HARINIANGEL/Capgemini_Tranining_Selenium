package com.orangehrm.seleniumuiframework.my_info;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class MyInfoTest {
	WebDriver driver;
	@Test
	public void login() throws InterruptedException {
		
		//launching browser
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		//login
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[.=' Login ']")).click();
		//myInfo
		driver.findElement(By.xpath("//span[.='My Info']")).click();
		//Adding Info;
		Thread.sleep(4000);
		WebElement fn = driver.findElement(By.name("firstName"));
		//wait.until(null)
		fn.sendKeys(Keys.CONTROL+ "a",Keys.BACK_SPACE);
		fn.sendKeys("My name");
		
	}

}
