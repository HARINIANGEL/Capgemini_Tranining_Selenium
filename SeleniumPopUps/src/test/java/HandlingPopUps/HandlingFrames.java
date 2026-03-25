package HandlingPopUps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFrames {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demo.automationtesting.in/Frames.html");
		// frame Switching by index
		//driver.switchTo().frame(0);
		
		//frame swithing by name or id
		//driver.switchTo().frame("singleframe");
		
		//frame Switching By Frame Element
		WebElement frame=driver.findElement(By.cssSelector("[src='SingleFrame.html']"));
		driver.switchTo().frame(frame);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("hello");
	}

}
