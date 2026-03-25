package Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextField {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Register.html");
		Thread.sleep(3000);
		WebElement fname = driver.findElement(By.cssSelector("[placeholder='First Name']"));
		fname.sendKeys("Harini Angel");
		WebElement lname=driver.findElement(By.cssSelector("[placeholder='Last Name']"));
		lname.sendKeys("A");
		Thread.sleep(2000);
		fname.clear();
		Thread.sleep(2000);
		fname.sendKeys("Alson joy");
	}

}
