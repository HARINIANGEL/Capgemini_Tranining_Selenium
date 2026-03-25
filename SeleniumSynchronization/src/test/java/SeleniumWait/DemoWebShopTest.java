package SeleniumWait;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebShopTest {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");
		WebElement facebook = driver.findElement(By.xpath("//a[.='Facebook']"));
		facebook.click();
		driver.findElement(By.xpath("//a[.='Twitter']")).click();
		 WebElement youtube=driver.findElement(By.xpath("//a[.='YouTube']"));
		 youtube.click();
		 //driver.findElement(By.cssSelector("[name='search_query']")).sendKeys("o my kadavuley",Keys.ENTER);
		 Set<String> allwindow=driver.getWindowHandles();
		 //String toutubeId="";
		 for(String str:allwindow) {
			 driver.switchTo().window(str);
		     if(!(driver.getCurrentUrl().contains("you"))) {
		    	 driver.close();
			 }
//		     else {
//		    	 driver.switchTo().window(str);
//		    	 driver.findElement(By.cssSelector("[name='search_query']")).sendKeys("o my kadavuley",Keys.ENTER);
//		     }
		 
		 }

}

}
