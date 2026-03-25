package WebelementIntegrationMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetRectangle {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		WebElement RegisterLink = driver.findElement(By.linkText("Register"));
		
		System.out.println(RegisterLink.getRect());
		Rectangle rect = RegisterLink.getRect();
		
		System.out.println(rect.getDimension());
		System.out.println(rect.getHeight());
		System.out.println(rect.getPoint());
		System.out.println(rect.x);
		System.out.println(rect.y);
		System.out.println(rect.getX());
		System.out.println(rect.getY());
		System.out.println(rect.height);
		System.out.println(rect.width);
		System.out.println(rect.getHeight());
		System.out.println(rect.getWidth());
	}

}
