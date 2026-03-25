package Naviation;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class navigationBackForward {
	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		//Navigate to Flipkart 
		URL url1=new URL("https://www.filpkart.com/");
		driver.navigate().to(url1);
		Thread.sleep(2000);
		driver.navigate().to(new URL("https://ubereats.com"));
		
	}

}
