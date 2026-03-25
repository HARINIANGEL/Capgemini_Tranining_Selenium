package WebDriverIntegrationMethods;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getWindowHandles {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		//parent Window
		driver.get("https://demoapps.qspiders.com/ui/browser?sublist=0");
		Thread.sleep(3000);
		String parentID = driver.getWindowHandle();
		System.out.println(parentID);
		//child WindowN
		driver.findElement(By.xpath("//h2[.='Watches']/../button[.='view more']")).click();
		Thread.sleep(3000);
		Set<String> allwindows=driver.getWindowHandles();
		System.out.println(allwindows);
		allwindows.remove(parentID);
		for(String window:allwindows) {
			System.out.println(window);
		}
		
	

	}

}
