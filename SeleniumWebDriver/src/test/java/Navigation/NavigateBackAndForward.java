package Navigation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateBackAndForward {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.myntra.com/");
		Thread.sleep(2000);
        driver.get("https://www.bigbasket.com/");
    	Thread.sleep(2000);

		driver.get("https://www.ajio.com/");
		Thread.sleep(2000);

		driver.navigate().back();
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		

		driver.navigate().back();
		System.out.println(driver.getTitle());

		Thread.sleep(2000);

		driver.navigate().forward();
		System.out.println(driver.getTitle());

		
	}

}
