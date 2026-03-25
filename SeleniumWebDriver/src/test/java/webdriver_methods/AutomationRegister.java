package webdriver_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomationRegister {
	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver=new ChromeDriver();
		 driver.get("https://demo.automationtesting.in/Register.html");
		 Thread.sleep(2000);
		 driver.findElement(By.name("First Name")).sendKeys("Harini Angel ");
	}

}
