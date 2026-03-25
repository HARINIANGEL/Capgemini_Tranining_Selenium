package Naviation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class navigateTC1 {


public static void main(String[] args) throws InterruptedException {
	

	// TODO Auto-generated method stub
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	//navigate to google
	driver.get("https://www.google.com");
	//type in automation is search field
	driver.findElement(By.id("APjFqb")).sendKeys("automation");
	Thread.sleep(2000);
	//navigate to amazon and verify the title
	driver.navigate().to("https://www.amazon.in");
	Thread.sleep(2000);
	System.out.println(driver.getTitle());
	Thread.sleep(2000);
	//write tools in the search text field
	driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Tool");
	Thread.sleep(2000);
	//Refresh the page
	driver.navigate().refresh();
	Thread.sleep(2000);
	//go back and verify title
	
	driver.navigate().back();
	System.out.println(driver.getTitle());
	Thread.sleep(2000);
	

}
}