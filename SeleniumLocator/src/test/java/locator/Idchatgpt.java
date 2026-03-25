package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Idchatgpt {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://chatgpt.com/");
		Thread.sleep(3000);
		driver.findElement(By.id("prompt-textarea")).sendKeys(" Describe About Me",Keys.ENTER);
	}

}
