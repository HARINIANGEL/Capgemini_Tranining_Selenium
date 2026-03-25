package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IdPoki {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://poki.com/");
		Thread.sleep(3000);
		driver.findElement(By.className("rReA1JktpILd2Q36MPl6")).sendKeys("fear");
	}

}
