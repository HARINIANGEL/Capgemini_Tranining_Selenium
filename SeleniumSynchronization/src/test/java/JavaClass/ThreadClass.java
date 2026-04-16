package JavaClass;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ThreadClass {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
		driver.navigate().to("https://www.ebay.com/");
		Thread.sleep(1500,100);
		driver.navigate().to("https://www.shoppersstack.com/");
		Thread.sleep(30);
		

	}

}
