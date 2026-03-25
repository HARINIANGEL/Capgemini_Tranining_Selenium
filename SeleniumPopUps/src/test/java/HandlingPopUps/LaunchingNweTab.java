package HandlingPopUps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchingNweTab {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.wikipedia.org/");
		Thread.sleep(3000);
		//triggering a new tab in the same browser window and parallel switching the tool control
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.youtube.com/");
		
	
	}

}
