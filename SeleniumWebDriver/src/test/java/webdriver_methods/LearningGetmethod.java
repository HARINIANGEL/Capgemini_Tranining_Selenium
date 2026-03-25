package webdriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearningGetmethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		//navigate to youtube
		driver.get("https://www.amazon.in"); 
		Thread.sleep(2000);
		
		//fetching the title of the webpage
		String title=driver.getTitle();
		System.out.println(title);
	
	}

}
