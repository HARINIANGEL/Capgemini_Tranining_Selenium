package HAndlingHidddenDivisionPopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HiddenPopUpICRTC {

	public static void main(String[] args) throws InterruptedException {
		//handling notification popup
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("--disable-notifications");
		
        //launch the browser
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.irctc.co.in/nget/train-search");
		Thread.sleep(2000);
		//handling the popup
		driver.findElement(By.xpath("//button[.='OK']")).click();
		Thread.sleep(2000);
        
		driver.findElement(By.xpath("//input[@type='text' and @autocomplete='off' and @class='ng-tns-c69-9 ui-inputtext ui-widget ui-state-default ui-corner-all ng-star-inserted']")).click();
		Thread.sleep(2000);

	//	driver.findElement(By.xpath("//a[.='11']")).click();
		//dynamic
		driver.findElement(By.xpath("//span[@class='ui-datepicker-month ng-tns-c69-9 ng-star-inserted']/following::a[.='11']")).click();
		

	}

}
