package Navigation;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://www.google.com/");
		Thread.sleep(2000);
		driver.findElement(By.name("q")).sendKeys("Automation",Keys.ENTER);
		Thread.sleep(2000);

		driver.navigate().to("https://www.amazon.in/");
		Thread.sleep(2000);

		String title=driver.getTitle().toUpperCase();
		if(title.equals(driver.getCurrentUrl())) {
			System.out.println("exact title");
		}else {
			System.out.println("wrong");
		}
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("tools",Keys.ENTER);
		
		driver.navigate().refresh();
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(2000);
		String title1=driver.getTitle().toUpperCase();
		if(title1.equals(driver.getCurrentUrl())) {
			System.out.println("exact title");
		}else {
			System.out.println("wrong");
		}
		



	
		
	}

}
