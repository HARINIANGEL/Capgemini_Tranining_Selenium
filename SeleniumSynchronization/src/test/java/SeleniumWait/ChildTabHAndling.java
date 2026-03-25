package SeleniumWait;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildTabHAndling {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/pageLoad?sublist=0");
		driver.findElement(By.partialLinkText("Open In New Tab")).click();
		Set<String> allwindow=driver.getWindowHandles();
		allwindow.remove(driver.getWindowHandle());
		for(String str:allwindow) {
			driver.switchTo().window(str);
			driver.findElement(By.id("email")).sendKeys("abc@gmail.com");
		}

	}

}
