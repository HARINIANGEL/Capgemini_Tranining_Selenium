package WebDriverIntegrationMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TitleVerification {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		//fetching the title
		String ExpectedTitle="Demo Web Shop";
		String title=driver.getTitle();
		if(title.equals(ExpectedTitle)) {
			System.out.println("Navigation is success");
		}
		else {
			System.out.println("failed");
		}
		driver.quit();
	}

}
