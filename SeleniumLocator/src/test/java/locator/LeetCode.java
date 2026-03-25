package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LeetCode {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/gp/yourstore/home/");
		driver.findElement(By.name("field-keywords")).sendKeys("tank top",Keys.ENTER);
		
	}

}
