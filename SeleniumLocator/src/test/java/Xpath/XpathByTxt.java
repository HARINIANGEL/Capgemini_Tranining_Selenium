package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByTxt {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		Thread.sleep(2000);
//		driver.get("https://demoapps.qspiders.com/ui/login3.0?sublist=0&scenario=1");
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//section[.='X Path']")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//section[.='Login 3.0']")).click();
		
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//span[contains(.,'Shop')]")).click();
	}

}
