package HAndlingJavaScriptPopUps;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class task {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		Thread.sleep(3000);
		WebElement search = driver.findElement(By.cssSelector("[class='desktop-searchBar']"));
		search.sendKeys("dressess",Keys.ENTER);
		driver.findElement(By.xpath("(//picture[@draggable=\"false\" and  @class=\"img-responsive\"  ])[1]")).click();
		Thread.sleep(4000);
		String parent=driver.getWindowHandle();
		Set<String> all=driver.getWindowHandles();
		all.remove(parent);
		for(String str:all) {
			driver.switchTo().window(str);
		}
		driver.findElement(By.xpath("//span[@class='myntraweb-sprite pdp-notWishlistedIcon sprites-notWishlisted pdp-flex pdp-center ']")).click();
		Thread.sleep(2000);
		WebElement login = driver.findElement(By.className("welcome-header"));
		if(login.isDisplayed()) {
			System.out.println("test case:pass");
		}else {
			System.out.println("test case:break");
		}
		
	}
}
