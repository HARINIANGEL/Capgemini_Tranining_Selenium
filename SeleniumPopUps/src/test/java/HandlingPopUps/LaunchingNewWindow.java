package HandlingPopUps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchingNewWindow {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.wikipedia.org/");
		Thread.sleep(3000);
		
		//triggering a new window in the  browser window and parallelly switching the tool control
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.wikipedia.org/");
		System.out.println(driver.getTitle());

	}

}
