package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class MakeMyTrip {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new FirefoxDriver();
		driver.get("https://www.makemytrip.com/");
		Thread.sleep(4000);
		driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
		Thread.sleep(3000);
	    driver.findElement(By.xpath("//img[@src='https://jsak.mmtcdn.com/pwa/platform-myra-ui/static/sub_icons/close-icon.png']")).click();
	    Thread.sleep(4000);
	    driver.findElement(By.xpath("//div[@class='minContainer']")).click();
	    Thread.sleep(4000);
		driver.findElement(By.xpath("//p[.='For Your Dream Europe Trip: Get Up to 40%OFF*']/parent::div/parent::div/parent::div/child::div[@class=\"sliderFoot\"]/child::div/child::a")).click();
	}
}
