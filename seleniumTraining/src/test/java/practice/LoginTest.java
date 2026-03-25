package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(3000);
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123",Keys.ENTER);
		driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name' and text()='Admin']")).click();
		driver.findElement(By.xpath("//button[.=' Add ']")).click();
		driver.findElement(By.xpath("(//div[@class=\"oxd-select-text-input\"])[1]")).click();
		
		
//		//verification
//		WebElement hp=driver.findElement(By.xpath("//h6"));
//		if(hp.isDisplayed()) {
//			System.out.println("home page is displayed");
//		}else {
//			System.out.println("not displayed");
//		}
	}

}
