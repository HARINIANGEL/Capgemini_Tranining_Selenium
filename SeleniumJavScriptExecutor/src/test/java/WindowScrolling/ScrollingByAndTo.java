package WindowScrolling;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingByAndTo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.amazon.in/");
		//scrolling By using Scroll By
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(1,1500)");
		Thread.sleep(3000);
		js.executeScript("window.scrollBy(1,2500)");
		
    	//scrolling By using Scroll To
        Thread.sleep(3000);
        js.executeScript("window.scrollTo(0,1500)");
        Thread.sleep(3000);
        js.executeScript("window.scrollTo(0,2500)");
		

	}

}
