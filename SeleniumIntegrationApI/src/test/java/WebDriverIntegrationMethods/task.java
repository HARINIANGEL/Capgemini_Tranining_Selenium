package WebDriverIntegrationMethods;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class task {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		driver.getWindowHandle();
		driver.findElement(By.xpath("//a[.='Facebook']")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[.='Twitter']")).click();
		Set<String> AllWindow=driver.getWindowHandles();
		
		for(String str:AllWindow) {
			driver.switchTo().window(str);
			System.out.println(driver.getTitle());
			System.out.println(str);
			Thread.sleep(3000);;
		}
		
//		String fb=null;
//		String twitter=null;
//		driver.manage().window().maximize();
//		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(3000);
//		String WebShop=driver.getWindowHandle();
//		System.out.println("WebShop:"+WebShop);
//		
//		driver.findElement(By.xpath("//a[.='Facebook']")).click();
//		Set<String> AllWindow=driver.getWindowHandles();
//		AllWindow.remove(WebShop);
//		for(String w:AllWindow) {
//			fb=w;
//			System.out.println("facebook:"+w);
//		}
//		Thread.sleep(3000);
//		
//		driver.findElement(By.xpath("//a[.='Twitter']")).click();
//		AllWindow=driver.getWindowHandles();
//		AllWindow.remove(WebShop);
//		AllWindow.remove(fb);
//		for(String w:AllWindow) {
//			twitter=w;
//			System.out.println("Twitter:"+w);
//		}
//		Thread.sleep(3000);
//		
		
		

		

	}

}
